package com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider;

import O.O;
import X.AbstractC722690SGi;
import X.C01BB;
import X.C0GHI;
import X.C0RJO;
import X.C0RLA;
import X.C0SFV;
import X.C0T36;
import X.C0T4G;
import X.C0T54;
import X.C0T70;
import X.C0TDB;
import X.C0TEQ;
import X.C0TG1;
import X.C0TGC;
import X.C0TH7;
import X.C0TIK;
import X.C0TJP;
import X.C0TKI;
import X.C0TKL;
import X.C0TKQ;
import X.C0TL7;
import X.C0TLA;
import X.C0TLB;
import X.C0TLC;
import X.C0TLE;
import X.C0TLH;
import X.C0TM2;
import X.C0TMK;
import X.C0TMS;
import X.C0TQV;
import X.C0TRM;
import X.C0TSO;
import X.C0TWZ;
import X.C0TXK;
import X.C1301950jsM;
import X.C1371380lgL;
import X.C1G59;
import X.C20832416Xf;
import X.C20844016ah;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2325508x8;
import X.C2401111IsM;
import X.C410370FwG;
import X.C418520GMl;
import X.C424650GeC;
import X.C432840GrP;
import X.C500380Jd3;
import X.C517501tC;
import X.C532680Ko3;
import X.C535220Ks9;
import X.C711530Roq;
import X.C719710S4w;
import X.C738900Srt;
import X.C740490SuS;
import X.C744890T3s;
import X.C745360T5n;
import X.C745370T5o;
import X.C748290TGu;
import X.C748930TJg;
import X.C749430TLe;
import X.C749550TLq;
import X.C749600TLv;
import X.C749610TLw;
import X.C755990TeM;
import X.C759160TjT;
import X.C761940Tnx;
import X.C765500Tth;
import X.InterfaceC497690JWy;
import X.InterfaceC545250LJw;
import X.InterfaceC699710RPy;
import X.InterfaceC701430RWo;
import X.InterfaceC744920T3v;
import X.InterfaceC744940T3x;
import Y.AObjectS112S0000000_18;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.Gson;
import com.google.gson.JsonIOException;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.album.settings.AlbumLivePhotoDurationLimit;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.extension.PublishExtensionManager;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaResult;
import com.ss.android.ugc.aweme.port.in.IPoiService;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.LivePhotoStatisticFix;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfigHelper;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineMob;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.YuandanBizData;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorAutoAnchor;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.AVPublishExtensionUtils;
import com.ss.android.ugc.aweme.services.publish.GoodsPublishModel;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.setting.PublishSlidesNewPreviewStyleExperiment;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.AppletXiguaPublishSaveInfo;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ClientCherEffectParam;
import com.ss.android.ugc.aweme.shortvideo.ImportVideoInfo;
import com.ss.android.ugc.aweme.shortvideo.PublishExternalModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.beauty.EditBeautifySegmentInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.android.ugc.aweme.shortvideo.edit.model.SimpleTextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostThemeCCGModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.GeneralPostThemeData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniECModel;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPassThroughDataForMob;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
import com.ss.android.ugc.aweme.shortvideo.infini.MusicInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.SingleCreationModel;
import com.ss.android.ugc.aweme.shortvideo.infini.ThirdMetaData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitleData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniMusicBeatModel;
import com.ss.android.ugc.aweme.shortvideo.infini.recommend.RecommendFrameResult;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniTextSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.TextStickerParams;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.model.CommentUtils;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.model.UploadNewMomentInfo;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishConfigModel;
import com.ss.android.ugc.aweme.shortvideo.publish.XiguaVideoSyncHelper;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.mediaexifprocess.UploadSourceLatlngs;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.DescriptionData;
import com.ss.android.ugc.aweme.shortvideo.util.DescriptionDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.util.MomentInfo;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.staticimage.StaticImageVideoContext;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.external.ToolsExternalBusinessServiceImpl;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverMobKt;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterExtKt;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.wavepublish.infini.experiments.TmpPublishBugfixCoverTspErrorSwitch;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.vesdk.VEUtils;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.ScanInteractionStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.AudioAlgorithmModel;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.ChapterDetail;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.EditInsertPropParam;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.RecordStickerModel;
import com.ss.ugc.aweme.creative.SaveLocalModel;
import com.ss.ugc.aweme.creative.ShareContentType;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public class InfiniCreationDataProvider implements InterfaceC744940T3x {
    public final CreationData LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final ArrayList<String> LJ;
    public final ArrayList<String> LJFF;
    public final ArrayList<String> LJI;
    public final ArrayList<String> LJII;

    @Override // X.InterfaceC744940T3x
    public final boolean Ai() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final AIGCStickerModel Aq() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final void Bk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public final void Br() {
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Co() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean El() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Er() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fl() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fn() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Fr() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Gj() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String Gl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Gp() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Hp() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final EffectPointModel Ij() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Io() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Iq() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kk() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Km() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final KtvRecordParam LJI() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIIJ() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final CanvasVideoData LJIILIIL() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String LJIILL() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIJJ() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIJJLI() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJJI() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJJIJIIJI() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Pj() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qp() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Rk() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ro() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final LowQualityModel Sj() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Sm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public boolean Sq() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Tn() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final void To(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public String Uo() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final void Ur(JSONArray stickerTextArray) {
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
    }

    @Override // X.InterfaceC744940T3x
    public final void Wi(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public final int Wp() {
        return 3;
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<MediaModel> Yj() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean an() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ap() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final void bj(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public final ClientCherEffectParam bl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public boolean bm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String dr() {
        return "0";
    }

    @Override // X.InterfaceC744940T3x
    public final void ep(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean eq() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<EffectPointModel> fk() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String getConversationId() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public String getNleData() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final PoiIndirect getPoiIndirect() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final ReactionParams gp() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gs() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ip() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String jk() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final Integer kn() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final void mn() {
    }

    @Override // X.InterfaceC744940T3x
    public final void om() {
    }

    @Override // X.InterfaceC744940T3x
    public void op(EventMapBuilder uploadParam) {
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
    }

    @Override // X.InterfaceC744940T3x
    public void setNleData(String str) {
    }

    @Override // X.InterfaceC744940T3x
    public final boolean sk() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final ImageTemplateModel sl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String so() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tk() {
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final void tn() {
    }

    @Override // X.InterfaceC744940T3x
    public final void uk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public final String vm() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final AppletXiguaPublishSaveInfo vo() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String wn() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final void xl(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean xn() {
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public void ym(EventMapBuilder uploadParam) {
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yq() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final void zp() {
    }

    public final CreationData LJJIJIIJIL() {
        return this.LIZ;
    }

    @Override // X.InterfaceC744940T3x
    public final BaseShortVideoContext Ri() {
        return this.LIZ;
    }

    @Override // X.InterfaceC744940T3x
    public final Object getData() {
        return this.LIZ;
    }

    @Override // X.InterfaceC744940T3x
    public final int Ak() {
        return this.LIZ.getOriginType();
    }

    @Override // X.InterfaceC744940T3x
    public final String Al() {
        return CreationReviewerExtKt.W(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final ShareToStoryModel An() {
        return this.LIZ.getShareToStoryModel();
    }

    @Override // X.InterfaceC744940T3x
    public final LiveModel Ao() {
        return this.LIZ.getLiveModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String Cp() {
        return CreationReviewerExtKt.LJJIIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Cq() {
        return CreationReviewerExtKt.LLFII(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Cr() {
        return CreationReviewerExtKt.LJJJJZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final List<String> Ei() {
        return CreationReviewerExtKt.LJJJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int Ej() {
        return VideoPublishEditModelExtKt.LJIJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Em() {
        return CreationReviewerExtKt.LLILLJJLI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> En() {
        return this.LIZ.arTextList;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fj() {
        return CreationReviewerExtKt.LLLLLZL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Hr() {
        return CreationReviewerExtKt.LLLFZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final PixelPlasticModel Il() {
        return this.LIZ.getPixelPlasticModel();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Im() {
        return CreationReviewerExtKt.LLIIIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean In() {
        return CreationReviewerExtKt.LLILII(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Jj() {
        return Qj();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Jm() {
        return CreationReviewerExtKt.LLILIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final PublishExternalModel Jo() {
        return this.LIZ.publishExternalModel;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Jq() {
        return CreationReviewerExtKt.LLFF(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ke() {
        return CreationReviewerExtKt.LLIILZL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LIZLLL() {
        return CreationReviewerExtKt.j(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJFF() {
        return CreationReviewerExtKt.LLZZZIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String LJII() {
        return CreationReviewerExtKt.LJLJLLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIIIIZZ() {
        return CreationReviewerExtKt.LLLIIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String LJIIJJI() {
        return CreationReviewerExtKt.LJJIJIIJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIILLIIL() {
        return CreationReviewerExtKt.Z(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIJ() {
        return this.LIZ.fromDraft();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIL() {
        return CreationReviewerExtKt.LLLII(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJJIIJ() {
        return CreationReviewerExtKt.LLLFF(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Lm() {
        return CreationReviewerExtKt.LJLJL(this.LIZ, false);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ln() {
        return CreationReviewerExtKt.k0(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Mi() {
        return CreationReviewerExtKt.j0(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Mp() {
        return CreationReviewerExtKt.LJJZZIII(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Mq() {
        return this.LIZ.getMusicOrigin();
    }

    @Override // X.InterfaceC744940T3x
    public final List<SlideGenericTemplateModel> Nj() {
        return CreationReviewerExtKt.LJJIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Nn() {
        return CreationReviewerExtKt.LJJZZI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int Oo() {
        return PublishMob.LJIILIIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Or() {
        return C749600TLv.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Pb() {
        return CreationReviewerExtKt.LJLLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final EditOriginTextModel Pn() {
        return this.LIZ.getOriginTextModel();
    }

    @Override // X.InterfaceC744940T3x
    public final LivePhotoDraftModel Po() {
        return this.LIZ.getLivePhotoModel();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qi() {
        return CreationReviewerExtKt.LJZL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qr() {
        return CreationReviewerExtKt.LLLFFI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Rl() {
        return CreationReviewerExtKt.LJJJJZI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ti() {
        return CreationReviewerExtKt.LLFII(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Tj() {
        return CreationReviewerExtKt.LJJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final InfiniShootModel Tl() {
        return this.LIZ.getShootModel();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Um() {
        return CreationReviewerExtKt.LLLZIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Vi() {
        return CoverMobKt.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final CutSameEditData Vj() {
        return this.LIZ.getCutSameEditData();
    }

    @Override // X.InterfaceC744940T3x
    public final String Wn() {
        return CreationReviewerExtKt.LJJJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Xo() {
        return CreationReviewerExtKt.V(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final List<TextStickerTextWrap> Zj() {
        return CreationReviewerExtKt.LJLJJLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zk() {
        return CreationReviewerExtKt.o0(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zm() {
        return CreationReviewerExtKt.I(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zp() {
        return CreationReviewerExtKt.LLZIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean dj() {
        return CreationReviewerExtKt.LLJJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String dl() {
        return CreationReviewerExtKt.T(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String ds() {
        return CreationReviewerExtKt.LJJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void ej() {
        PrivacyPermissionService.LIZIZ.checkPublishPermission(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String ek() {
        return VideoPublishEditModelExtKt.LJJJJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean em() {
        return CoverMobKt.LIZJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int en() {
        return this.LIZ.getCoordinateCount();
    }

    @Override // X.InterfaceC744940T3x
    public final String fj() {
        return CreationReviewerExtKt.LJJJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int fr() {
        return CreationReviewerExtKt.LJJLIIIJILLIZJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int getAwemeType() {
        return CreationReviewerExtKt.LJJIJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getCity() {
        return this.LIZ.city;
    }

    @Override // X.InterfaceC744940T3x
    public final CommentVideoModel getCommentVideoModel() {
        return this.LIZ.getCommentVideoModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String getContentSource() {
        return CreationReviewerExtKt.LJJIJLIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getContentType() {
        return CreationReviewerExtKt.LJJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final EditChallengeModel getEditChallengeModel() {
        return this.LIZ.getEditChallengeModel();
    }

    @Override // X.InterfaceC744940T3x
    public final FeatureConfig getFeatureConfig() {
        return this.LIZ.getFeatureConfig();
    }

    @Override // X.InterfaceC744940T3x
    public final String getInfoStickerList() {
        return CreationReviewerExtKt.LJJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getLatitude() {
        return this.LIZ.latitude;
    }

    @Override // X.InterfaceC744940T3x
    public final String getLongitude() {
        return this.LIZ.longitude;
    }

    @Override // X.InterfaceC744940T3x
    public String getOriginalResolution() {
        return CreationReviewerExtKt.LJJLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final POIModel getPoiModel() {
        return this.LIZ.getPOIModel();
    }

    @Override // X.InterfaceC744940T3x
    public final HashMap<String, String> getPoiServerMobParam() {
        return this.LIZ.poiServerMobParam;
    }

    @Override // X.InterfaceC744940T3x
    public final String getPropIds() {
        return LJIIJJI();
    }

    @Override // X.InterfaceC744940T3x
    public final QuickStoryModel getQuickStoryModel() {
        return this.LIZ.getQuickStoryModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String getShareFromKey() {
        return CreationReviewerExtKt.LJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getShareFromType() {
        return CreationReviewerExtKt.LJLI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final EditShareModel getShareModel() {
        return this.LIZ.getShareModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String getTabName() {
        return CreationReviewerExtKt.LJLJJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getTagId() {
        return this.LIZ.tagId;
    }

    @Override // X.InterfaceC744940T3x
    public final int getVideoLength() {
        return CreationReviewerExtKt.K0(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gk() {
        return CreationReviewerExtKt.z0(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final AnchorNoteModel gl() {
        return this.LIZ.getAnchorNoteModel();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gm() {
        return CreationReviewerExtKt.LLILLIZIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String gr() {
        return UploadInfoHelper.LJIILL(this.LIZ, false);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hk() {
        return CreationReviewerExtKt.LLIILZL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ho() {
        return CreationReviewerExtKt.d(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hs() {
        return CreationReviewerExtKt.LLIIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    /* renamed from: if */
    public final MainBusinessContext mo15if() {
        return this.LIZ.getMainBusinessContext();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ik() {
        return CreationReviewerExtKt.LLLLII(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean in() {
        return CreationReviewerExtKt.LLLJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isFromCrash() {
        return this.LIZ.isFromCrash();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isFromNotesWithoutSkip() {
        return CreationReviewerExtKt.LLLZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isImageEditMode() {
        return CreationReviewerExtKt.LLLLLLZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isMvThemeVideoType() {
        return CreationReviewerExtKt.LLLLLLLLLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int isPrivate() {
        return LJJIJIL();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isSelfTone() {
        return CreationReviewerExtKt.LLIIJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isSlidesBigCover() {
        return CreationReviewerExtKt.H0(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean jo() {
        return CreationReviewerExtKt.LLZZZZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean jq() {
        return this.LIZ.fromImageEditingActivity();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<TimeSpeedModelExtension> kq() {
        return CreationReviewerExtKt.LJJIJIIJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int ks() {
        return SynthesisSettingsResolverKt.LJFF(this);
    }

    @Override // X.InterfaceC744940T3x
    public final String lk() {
        return CreationReviewerExtKt.LJJLIIIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String lp() {
        return FilterExtKt.LIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String lr() {
        return this.LIZ.getDynamicRecorderPoiId();
    }

    @Override // X.InterfaceC744940T3x
    public final String mj() {
        return CreationReviewerExtKt.LJLJJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nn() {
        return CreationReviewerExtKt.J(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nq() {
        return CreationReviewerExtKt.LLIIIILZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean of() {
        return CreationReviewerExtKt.LLLZLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final QuestionInfoModel pk() {
        return this.LIZ.questionInfoModel;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean pn() {
        return CreationReviewerExtKt.LLZLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String qf() {
        return this.LIZ.getMainBusinessData();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qj() {
        return CreationReviewerExtKt.LJLZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qn() {
        return CreationReviewerExtKt.LL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String qp() {
        return C0TMK.LIZLLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qs() {
        return Sr();
    }

    @Override // X.InterfaceC744940T3x
    public final void rj() {
        PrivacyPermissionService.LIZIZ.initAdvanceSettingsIfNeed(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int rn() {
        return CreationReviewerExtKt.LJJLIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String ro() {
        return CreationReviewerExtKt.LJJJLZIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final Creation sr() {
        return this.LIZ.getCreation();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tf() {
        return CreationReviewerExtKt.LLZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String tj() {
        return this.LIZ.getDynamicRecorderLastItemId();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tm() {
        return CreationReviewerExtKt.LLILZIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tp() {
        return CoverMobKt.LJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tq() {
        return CreationReviewerExtKt.LLLIZZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> uj() {
        return this.LIZ.messageBubbleTexts;
    }

    @Override // X.InterfaceC744940T3x
    public final int ul() {
        return CreationReviewerExtKt.LJJLJLI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final EditGameModel un() {
        return this.LIZ.getEditGameModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String up() {
        return CreationReviewerExtKt.U(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String vj() {
        return CreationReviewerExtKt.LJJJJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String vk() {
        return CreationReviewerExtKt.X(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean vq() {
        return CoverExtKt.LIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final RecordInspireModel wo() {
        return this.LIZ.getRecordInspireModel();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean wq() {
        return CreationReviewerExtKt.i(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final Map<String, String> xo() {
        return CreationReviewerExtKt.LJLIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final NearbyModel yr() {
        return this.LIZ.nearbyModel;
    }

    @Override // X.InterfaceC744940T3x
    public final StickerInfo zi() {
        return this.LIZ.getStickerInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final String zk() {
        return FilterExtKt.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String zr() {
        return CreationReviewerExtKt.LJJJJJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final HashMap<String, String> Aj() {
        return this.LIZ.getScanModel().getScanParams();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> Bj() {
        return this.LIZ.getTtsAndVCRefIDsModel().getVcVoiceRefIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Bm() {
        return this.LIZ.getPublishMobData().isUpgradeFromLegacy();
    }

    @Override // X.InterfaceC744940T3x
    public final RedPacketInfo Bn() {
        return this.LIZ.getRedPacketModel().getRedPacketInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final String Bp() {
        return this.LIZ.getShootModel().getShootPreviousPage();
    }

    @Override // X.InterfaceC744940T3x
    public final String Cl() {
        return this.LIZ.getEditorData().getAudioData().getMusicFilePath();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Cm() {
        return this.LIZ.getScanModel().getSmartScanModel().isSmartScan();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Di() {
        if (!isMvThemeVideoType() && !kf()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final int Dl() {
        return this.LIZ.getRecordPropModel().getPropCardPosition();
    }

    @Override // X.InterfaceC744940T3x
    public final String Dn() {
        return this.LIZ.getShootModel().getDraftShootModel().getCameraIds();
    }

    @Override // X.InterfaceC744940T3x
    public final String Do() {
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        CreationData creationData = this.LIZ;
        xiguaVideoSyncHelper.getClass();
        return XiguaVideoSyncHelper.LJII(creationData);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Dp() {
        return this.LIZ.getEditorData().getAutoEnhanceInfo().isOn();
    }

    @Override // X.InterfaceC744940T3x
    public final BeautifySegmentInfo Dr() {
        return this.LIZ.getRecordBeautyModel().getBeautySegmentInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Eo() {
        return getPublishModel().getChapterRecommendSource();
    }

    @Override // X.InterfaceC744940T3x
    public final int Eq() {
        return this.LIZ.getEditorData().getAutoEnhanceInfo().getType();
    }

    @Override // X.InterfaceC744940T3x
    public final String Fq() {
        return this.LIZ.getPassThroughData().getCcVid();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Gi() {
        return this.LIZ.getPublishMobData().isOpenForegroundPublish();
    }

    @Override // X.InterfaceC744940T3x
    public final int Go() {
        return this.LIZ.getPublishMobData().getPublishStage();
    }

    @Override // X.InterfaceC744940T3x
    public final String Gr() {
        return this.LIZ.getEditReportModel().getRestoreCrashSource();
    }

    @Override // X.InterfaceC744940T3x
    public final String Hi() {
        String strGV = C0TH7.GV(this.LIZ);
        if (strGV == null) {
            return "";
        }
        return strGV;
    }

    @Override // X.InterfaceC744940T3x
    public final RecordModel Hq() {
        RecordModel recordModel = this.LIZ.getRecordModel();
        Intrinsics.checkNotNullExpressionValue(recordModel, "getRecordModel(...)");
        return recordModel;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ir() {
        C749610TLw c749610TLwLIZ = C749600TLv.LIZ(this.LIZ);
        if (c749610TLwLIZ != null) {
            return c749610TLwLIZ.LIZJ();
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final MultiEditVideoStatusRecordData Jn() {
        return this.LIZ.getShootModel().getMultiEditVideoRecordData();
    }

    @Override // X.InterfaceC744940T3x
    public final int Jp() {
        return this.LIZ.getPublishMobData().getScreenBrightness();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ki() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        return creationData.getEditorData().originDataHasAlbumSearchRecommend();
    }

    @Override // X.InterfaceC744940T3x
    public final String Kl() {
        return this.LIZ.getRecordPropModel().getFromPropEffectId();
    }

    @Override // X.InterfaceC744940T3x
    public final void Kn() {
        PrivacyPermissionService.LIZIZ.logPrivacyPermission("Publishing", this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kq() {
        return this.LIZ.getPublishMobData().isEditAwemeAfterPublish();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kr() {
        return this.LIZ.getPublishMobData().isForegroundSuccess();
    }

    @Override // X.InterfaceC744940T3x
    public final MvCreateVideoData LJIILJJIL() {
        MvThemeCreationData mvThemeCreationData = this.LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null) {
            return mvThemeCreationData.getMvCreateVideoData();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final AspectRatioData LJIJI() {
        return this.LIZ.getShootModel().getAspectRatioContext();
    }

    @Override // X.InterfaceC744940T3x
    public final EditMusicModel LJJIFFI() {
        return this.LIZ.getEditorData().getAudioData().getMusicModel();
    }

    @Override // X.InterfaceC744940T3x
    public final ChallengeCenter LJJIIZ() {
        EditChallengeModel editChallengeModel = this.LIZ.getEditChallengeModel();
        if (editChallengeModel != null) {
            return editChallengeModel.getChallengeCenter();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Le() {
        return this.LIZ.getPassThroughData().getPlusIconType();
    }

    @Override // X.InterfaceC744940T3x
    public final List<AIEffectCaptionModel> Lj() {
        return this.LIZ.getRecordPropModel().getAiEffectCaptionModelList();
    }

    @Override // X.InterfaceC744940T3x
    public final int Lq() {
        AudioAlgorithmModel audioAlgorithmModel = this.LIZ.getAudioAlgorithmModel();
        if (audioAlgorithmModel != null) {
            return audioAlgorithmModel.getRecordBgmDelay();
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final String Lr() {
        return this.LIZ.getShootModel().getDraftShootModel().getCurFilterIds();
    }

    @Override // X.InterfaceC744940T3x
    public final String Mk() {
        MvThemeCreationData mvThemeCreationData = this.LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null) {
            return mvThemeCreationData.getAiUploadEntrance();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int Mr() {
        return this.LIZ.getShootModel().getTakeHDPhotoSuccess();
    }

    @Override // X.InterfaceC744940T3x
    public final int No() {
        return this.LIZ.getShootModel().getHardEncode();
    }

    @Override // X.InterfaceC744940T3x
    public final ExtractFramesModel Oj() {
        return this.LIZ.getSafeData().getExtractFramesModel();
    }

    @Override // X.InterfaceC744940T3x
    public final EditImportModel Om() {
        return (EditImportModel) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC744940T3x
    public final EditDuetModel Pq() {
        return (EditDuetModel) this.LIZJ.getValue();
    }

    @Override // X.InterfaceC744940T3x
    public final float Pr() {
        return this.LIZ.getPublishModel().getCoverTsp();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qn() {
        return this.LIZ.getMiddleVideoModel().isFromAppletPublish();
    }

    @Override // X.InterfaceC744940T3x
    public final List<TextExtraStruct> Qq() {
        return this.LIZ.getPublishModel().getTextExtra();
    }

    @Override // X.InterfaceC744940T3x
    public final Map<String, String> Rm() {
        return this.LIZ.getPublishMobData().getPublishTrackJson();
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Rp() {
        return getPublishModel().getRecommendChapterApplyStatus();
    }

    @Override // X.InterfaceC744940T3x
    public final String Tk() {
        String recordFilterEnterMethod = this.LIZ.getPassThroughData().getRecordFilterEnterMethod();
        if (recordFilterEnterMethod == null) {
            return "";
        }
        return recordFilterEnterMethod;
    }

    @Override // X.InterfaceC744940T3x
    public final float Tq() {
        return this.LIZ.getShootModel().getRecordVideoSelectedFilterIntensity();
    }

    @Override // X.InterfaceC744940T3x
    public final String Uk() {
        String str = this.LIZ.nationalTaskId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Un() {
        return this.LIZ.getEditorData().getAutoEnhanceInfo().isOn();
    }

    @Override // X.InterfaceC744940T3x
    public final int Uq() {
        return this.LIZ.getShootModel().getRecordVideoSelectedFilterIndex();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<ImportVideoInfo> Vk() {
        return (ArrayList) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC744940T3x
    public FilterModel Vm() {
        return new FilterModel(null, null, null, null, 0, null, null, null, null);
    }

    @Override // X.InterfaceC744940T3x
    public final int Vn() {
        return this.LIZ.getEditPermissionModel().getCommentSetting();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Vr() {
        if (LJIJ() && !isFromCrash()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final Boolean Wj() {
        return Boolean.valueOf(this.LIZ.isMomentVideo());
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Wm() {
        return this.LIZ.getShootModel().isOriginUsedMusic();
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Wo() {
        return this.LIZ.getPassThroughData().getFriendLabel();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> Xq() {
        return this.LIZ.getTtsAndVCRefIDsModel().getVcVoiceIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final EditBeautifySegmentInfo Xr() {
        return this.LIZ.getEditBeautyModel().getEditBeautySegmentInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Yi() {
        return C0TQV.LIZLLL(vj());
    }

    @Override // X.InterfaceC744940T3x
    public final String Yn() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return C0RLA.LIZ(CreationReviewerExtKt.LJJIJIIJIL(creationData));
    }

    @Override // X.InterfaceC744940T3x
    public final String Yq() {
        return this.LIZ.getRecordPropModel().isDefaultProp();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zi() {
        return this.LIZ.getShootModel().isPhotoMvMusic();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zn() {
        return this.LIZ.getShootModel().getMDurationMode();
    }

    @Override // X.InterfaceC744940T3x
    public final String Zo() {
        return this.LIZ.getEditReportModel().getMvDetailType();
    }

    @Override // X.InterfaceC744940T3x
    public final String al() {
        ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            return shareToStoryModel.getRemoteVideoScene();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String bn() {
        return this.LIZ.getRecordPropModel().getPropSearchParams();
    }

    @Override // X.InterfaceC744940T3x
    public final PublishPitayaResult bs() {
        return this.LIZ.getPublishMobData().getPublishPitayaResult();
    }

    @Override // X.InterfaceC744940T3x
    public final CaptionModel ck() {
        CaptionModel captionModel = this.LIZ.getCaptionModel();
        Intrinsics.checkNotNullExpressionValue(captionModel, "getCaptionModel(...)");
        return captionModel;
    }

    @Override // X.InterfaceC744940T3x
    public String cn() {
        return this.LIZ.getShootModel().getDraftShootModel().getCurFilerLabels();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean cq() {
        return this.LIZ.getTodoData().isSyncToDaily();
    }

    @Override // X.InterfaceC744940T3x
    public final MvMobData dm() {
        MvThemeCreationData mvThemeCreationData = this.LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null) {
            return mvThemeCreationData.getMvMobData();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String el() {
        return this.LIZ.getPassThroughData().getReshapeLabels();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean er() {
        Pattern pattern = C0TJP.LIZ;
        return C0TJP.LIZLLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final MultiEditVideoRecordData fo() {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn = Jn();
        if (multiEditVideoStatusRecordDataJn != null) {
            return multiEditVideoStatusRecordDataJn.curMultiEditVideoRecordData;
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String fq() {
        return this.LIZ.getPassThroughData().getEyesLabels();
    }

    @Override // X.InterfaceC744940T3x
    public final UrlModel getAudioTrack() {
        return this.LIZ.getShootModel().getAudioTrack();
    }

    @Override // X.InterfaceC744940T3x
    public final String getAwemeId() {
        return this.LIZ.getPublishMobData().getAwemeId();
    }

    @Override // X.InterfaceC744940T3x
    public final int getCamera() {
        return this.LIZ.getShootModel().getDraftShootModel().getLastCameraPosition();
    }

    @Override // X.InterfaceC744940T3x
    public final String getCameraType() {
        return this.LIZ.getPassThroughData().getCameraType();
    }

    @Override // X.InterfaceC744940T3x
    public final CommerceModel getCommerceModel() {
        CommerceModel commerceModel = this.LIZ.getCommerceModel();
        Intrinsics.checkNotNullExpressionValue(commerceModel, "getCommerceModel(...)");
        return commerceModel;
    }

    @Override // X.InterfaceC744940T3x
    public final int getContentCount() {
        return this.LIZ.getEditorData().getPackData().size();
    }

    @Override // X.InterfaceC744940T3x
    public final String getContributionHotSpot() {
        return this.LIZ.getHotSpotModel().getContributionHotSpot();
    }

    @Override // X.InterfaceC744940T3x
    public final EditContextModel getEditContextModel() {
        EditContextModel editContextModel = this.LIZ.getEditContextModel();
        Intrinsics.checkNotNullExpressionValue(editContextModel, "getEditContextModel(...)");
        return editContextModel;
    }

    @Override // X.InterfaceC744940T3x
    public final EditPermissionModel getEditPermissionModel() {
        EditPermissionModel editPermissionModel = this.LIZ.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        return editPermissionModel;
    }

    @Override // X.InterfaceC744940T3x
    public final EditReportModel getEditReportModel() {
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        return editReportModel;
    }

    @Override // X.InterfaceC744940T3x
    public final String getHotSpotSentence() {
        return this.LIZ.getHotSpotModel().getHotSpotSentence();
    }

    @Override // X.InterfaceC744940T3x
    public final String getHotSpotTag() {
        return this.LIZ.getHotSpotModel().getHotSpotTag();
    }

    @Override // X.InterfaceC744940T3x
    public final MicroAppModel getMicroAppModel() {
        return this.LIZ.getMiniAppModel().getMicroAppModel();
    }

    @Override // X.InterfaceC744940T3x
    public final AVMusic getMusic() {
        return this.LIZ.getEditorData().getAudioData().getMusic();
    }

    @Override // X.InterfaceC744940T3x
    public final String getMusicId() {
        return this.LIZ.getEditorData().getAudioData().getMusicId();
    }

    @Override // X.InterfaceC744940T3x
    public final NleCoverEditDraftModel getNleCoverEditDraftModel() {
        return this.LIZ.getPublishModel().getNleCoverEditDraftModel();
    }

    @Override // X.InterfaceC744940T3x
    public final PublishModel getPublishModel() {
        PublishModel publishModel = this.LIZ.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // X.InterfaceC744940T3x
    public final AVChallenge getRecordChallenge() {
        return this.LIZ.getEditChallengeModel().getChallengeFromChallengePage();
    }

    @Override // X.InterfaceC744940T3x
    public final String getSentenceId() {
        return this.LIZ.getCommerceModel().getSentenceId();
    }

    @Override // X.InterfaceC744940T3x
    public final Integer getSmartVideoType() {
        return Integer.valueOf(CreationReviewerExtKt.LJLILLLLZI(this.LIZ).getSmartVideoType());
    }

    @Override // X.InterfaceC744940T3x
    public final SocialData getSocialData() {
        SocialData socialData = this.LIZ.getSocialData();
        Intrinsics.checkNotNullExpressionValue(socialData, "getSocialData(...)");
        return socialData;
    }

    @Override // X.InterfaceC744940T3x
    public final String getSpeed() {
        return this.LIZ.getShootModel().getDraftShootModel().getVideoSpeed();
    }

    @Override // X.InterfaceC744940T3x
    public final float getVideoCoverStartTimeInMilliseconds() {
        return this.LIZ.getPublishModel().getCoverTsp() * 1000;
    }

    @Override // X.InterfaceC744940T3x
    public final float getVideoCoverStartTimeInSeconds() {
        return this.LIZ.getPublishModel().getCoverTsp();
    }

    @Override // X.InterfaceC744940T3x
    public final VideoSyncStruct getVideoSyncStruct() {
        return this.LIZ.getMiddleVideoModel().getVideoSyncStruct();
    }

    @Override // X.InterfaceC744940T3x
    public final String getZipUri() {
        return this.LIZ.getEditorData().getRecommendFrameZipUri();
    }

    @Override // X.InterfaceC744940T3x
    public final String gq() {
        String strIsDefaultContent = this.LIZ.getRecordPropModel().isDefaultContent();
        if (strIsDefaultContent == null) {
            return "0";
        }
        return strIsDefaultContent;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hasLegalChapter() {
        if (getDraftChapter() == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String hp() {
        ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            return shareToStoryModel.getPreCreationId();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final EditScanModel is() {
        return this.LIZ.getScanModel().getEditScanModel();
    }

    @Override // X.InterfaceC744940T3x
    public final Boolean isMuted() {
        return this.LIZ.getPassThroughData().isMuted();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isSingleCreation() {
        SingleCreationModel singleCreationModel = this.LIZ.getSingleCreationModel();
        if (singleCreationModel != null) {
            return singleCreationModel.getInSingleCreation();
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String jr() {
        return this.LIZ.getRecordPropModel().getAllCustomPropIds();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean kf() {
        if (Vj() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String ko() {
        return this.LIZ.getShootModel().getDraftShootModel().getVideoSegmentsdesc();
    }

    @Override // X.InterfaceC744940T3x
    public int kp() {
        if (CreationReviewerExtKt.LLLLLLZ(this.LIZ)) {
            return 12;
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> kr() {
        return this.LIZ.getTtsAndVCRefIDsModel().getTtsVoiceIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final HashMap<String, String> ln() {
        InfiniECModel ecModel = this.LIZ.getEcModel();
        if (ecModel != null) {
            return ecModel.getEcVideoArgs();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public int ls() {
        return this.LIZ.getEditorData().getPackData().size();
    }

    @Override // X.InterfaceC744940T3x
    public final List<AVChallenge> nf() {
        EditChallengeModel editChallengeModel = this.LIZ.getEditChallengeModel();
        if (editChallengeModel != null) {
            return editChallengeModel.getChallengeList();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final AVUploadMiscInfoStruct ol() {
        return this.LIZ.getPassThroughData().getUploadMiscInfoStruct();
    }

    @Override // X.InterfaceC744940T3x
    public final int or() {
        return this.LIZ.getEditReportModel().getDraftSaveFrom();
    }

    @Override // X.InterfaceC744940T3x
    public final Integer os() {
        return Integer.valueOf(getVideoLength());
    }

    @Override // X.InterfaceC744940T3x
    public final String pf() {
        if (Lists.isEmpty(null)) {
            return "";
        }
        Intrinsics.checkNotNull(null);
        throw null;
    }

    @Override // X.InterfaceC744940T3x
    public final int pm() {
        return PublishMob.LJIJ(LJIIJJI());
    }

    @Override // X.InterfaceC744940T3x
    public final boolean pp() {
        return this.LIZ.getEditorData().isSingleImage();
    }

    @Override // X.InterfaceC744940T3x
    public final String rf() {
        return MobUtilsKt.LJJJZ(this.LIZ, "enter_video_edit_page");
    }

    @Override // X.InterfaceC744940T3x
    public final List<AVMusic> rq() {
        return this.LIZ.getTodoData().getMusicSyncMusicList();
    }

    @Override // X.InterfaceC744940T3x
    public final String rr() {
        RecordInspireModel recordInspireModel = this.LIZ.getRecordInspireModel();
        if (recordInspireModel != null) {
            return recordInspireModel.getMaterialReqId();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final MultiSegmentPropExtra sq() {
        return this.LIZ.getRecordPropModel().getMultiSegmentPropClipsInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final String tr() {
        return this.LIZ.getRecordPropModel().getFromCustomizedPropId();
    }

    @Override // X.InterfaceC744940T3x
    public final String uo() {
        return this.LIZ.getRecordPropModel().getAllDiyPropIds();
    }

    @Override // X.InterfaceC744940T3x
    public final VideoQualityParams vl() {
        return this.LIZ.getEditReportModel().getVideoQualityParams();
    }

    @Override // X.InterfaceC744940T3x
    public final String vp() {
        return this.LIZ.getPassThroughData().getVideoRemoteVid();
    }

    @Override // X.InterfaceC744940T3x
    public final UploadSpeedInfo wr() {
        return this.LIZ.getPublishMobData().getUploadSpeedInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final int xj() {
        return this.LIZ.getPublishMobData().getMentionEditTextLength();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> xk() {
        return this.LIZ.getTtsAndVCRefIDsModel().getTtsVoiceRefIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final String xp() {
        MvThemeCreationData mvThemeCreationData = this.LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null) {
            return mvThemeCreationData.getMvEntrance();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean xq() {
        return this.LIZ.getPublishMobData().isRetryPublish();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yo() {
        return this.LIZ.getPublishMobData().isBackgroundPublish();
    }

    @Override // X.InterfaceC744940T3x
    public final String zm() {
        String strIsFromDiyProp = this.LIZ.getRecordPropModel().isFromDiyProp();
        if (strIsFromDiyProp == null) {
            return "0";
        }
        return strIsFromDiyProp;
    }

    @Override // X.InterfaceC744940T3x
    public final String zn() {
        return this.LIZ.getPassThroughData().getMSmoothSkinLabels();
    }

    @Override // X.InterfaceC744940T3x
    public final void zq() {
        C2268221DjV.LIZ().LJIIZILJ().LJIILL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final UnModifyPublishParams Ar() {
        UnModifyPublishParams unModifyPublishParams = this.LIZ.getPassThroughData().getUnModifyPublishParams();
        if (unModifyPublishParams == null) {
            return this.LIZ.getPublishModel().getUnmodifiablePublishParams();
        }
        return unModifyPublishParams;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Bl() {
        return StringExtKt.isNotNullOrEmpty(this.LIZ.getShootModel().getDraftShootModel().getCurFilterIds());
    }

    @Override // X.InterfaceC744940T3x
    public final String Bo() {
        UploadSaveModel saveModel = this.LIZ.getPublishModel().getSaveModel();
        if (saveModel != null) {
            return saveModel.getLocalFinalPath();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Dk() {
        LiveModel liveModel = this.LIZ.getLiveModel();
        if (liveModel == null || !C748290TGu.LJ(liveModel)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String Dq() {
        if (this.LIZ.getEditorData().getAudioData().getMusicModel().getMusicVolume() > 0.0d) {
            return "on";
        }
        return "off";
    }

    @Override // X.InterfaceC744940T3x
    public final String Fo() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add("color");
        return CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<Integer> Hl() {
        return new ArrayList<>(this.LIZ.getShootModel().getDraftShootModel().getCountDownModes());
    }

    @Override // X.InterfaceC744940T3x
    public final int Ho() {
        String mobShootBeautifyName;
        BeautifySegmentInfo beautifySegmentInfoDr = Dr();
        if (beautifySegmentInfoDr == null || (mobShootBeautifyName = beautifySegmentInfoDr.getMobShootBeautifyName()) == null || mobShootBeautifyName.length() == 0) {
            return 0;
        }
        if (beautifySegmentInfoDr.getMobBeautyManualChanged()) {
            return 1;
        }
        return 2;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ii() {
        String cutSameLokiId;
        CutSameEditData cutSameEditDataVj = Vj();
        if (cutSameEditDataVj != null && (cutSameLokiId = cutSameEditDataVj.getCutSameLokiId()) != null && cutSameLokiId.length() > 0) {
            return cutSameLokiId;
        }
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ji() {
        ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            return Intrinsics.areEqual(shareToStoryModel.isOwnVideo(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int Jl() {
        if (CreationReviewerExtKt.LLLLLLZ(this.LIZ)) {
            return this.LIZ.getEditorData().getPackData().size();
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final C0TLA Ko() {
        DynamicLayout dynamicLayoutLJJJJIZL = CreationReviewerExtKt.LJJJJIZL(this.LIZ);
        if (dynamicLayoutLJJJJIZL != null) {
            C0TLA c0tla = new C0TLA();
            c0tla.LIZJ(dynamicLayoutLJJJJIZL.getPageID());
            c0tla.LIZLLL(dynamicLayoutLJJJJIZL.getUiVersion());
            return c0tla;
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int LIZ() {
        Triple<Integer, Integer, Integer> tripleLJJIIJZLJL = LJJIIJZLJL();
        if (tripleLJJIIJZLJL.getFirst().intValue() + tripleLJJIIJZLJL.getSecond().intValue() > 1) {
            return 1;
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer LJIIIZ() {
        return Integer.valueOf(this.LIZ.getEditorData().getPackData().get(0).getSyntheticData().getWatermarkVideoHeight());
    }

    @Override // X.InterfaceC744940T3x
    public final int LJIIL() {
        InfiniAudioModel audioData = this.LIZ.getEditorData().getAudioData();
        return audioData.getMusicStartTime() + audioData.getMusicDuration();
    }

    @Override // X.InterfaceC744940T3x
    public final CompileProbeResult LJJII() {
        return this.LIZ.getEditorData().getPackData().get(0).getSyntheticData().getCompileProbeResult();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Mm() {
        Boolean boolIsFromFragmentRecordPage = this.LIZ.getRecordModel().isFromFragmentRecordPage();
        if (boolIsFromFragmentRecordPage != null) {
            return boolIsFromFragmentRecordPage.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Mn() {
        ThirdMetaData metadata = this.LIZ.getThirdPartyShare().getMetadata();
        if (metadata != null) {
            return metadata.getLvPrevious();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Mo() {
        if (this.LIZ.getEditContextModel().getShootMode() == 13) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Nm() {
        ThirdMetaData metadata = this.LIZ.getThirdPartyShare().getMetadata();
        if (metadata != null) {
            return metadata.getLvFunction();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Nq() {
        JSONObject jSONObjectLIZJ;
        String strVj = vj();
        if (strVj == null || (jSONObjectLIZJ = C0TQV.LIZJ(strVj)) == null) {
            return "";
        }
        return jSONObjectLIZJ.optString("product");
    }

    @Override // X.InterfaceC744940T3x
    public final RecordSegmentStickerModel Nr() {
        List<RecordSegmentStickerModel> segmentStickerModels;
        RecordStickerModel recordStickerModel = this.LIZ.getRecordPropModel().getRecordStickerModel();
        if (recordStickerModel != null && (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) != null) {
            return (RecordSegmentStickerModel) CollectionsKt___CollectionsKt.lastOrNull((List) segmentStickerModels);
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String On() {
        AVMusic music = this.LIZ.getEditorData().getAudioData().getMusic();
        if (music != null) {
            return music.getSinger();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int Pm() {
        if (this.LIZ.getEditReportModel().getFlashMobStruct() == null) {
            return 0;
        }
        InteractStickerStruct interactStickerStructLJ = LJ();
        if (interactStickerStructLJ == null || !FlashMobMobHelper.LIZ(interactStickerStructLJ)) {
            return 1;
        }
        return 2;
    }

    @Override // X.InterfaceC744940T3x
    public final String Qo() {
        AVMusic music = this.LIZ.getEditorData().getAudioData().getMusic();
        if (music != null) {
            return music.album;
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Sk() {
        String taskId;
        CommerceModel commerceModel = this.LIZ.getCommerceModel();
        if (commerceModel == null || (taskId = commerceModel.getTaskId()) == null) {
            return "";
        }
        return taskId;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ui() {
        return C517501tC.LIZ(this.LIZ.getShootModel().getDraftShootModel().getCameraLensInfo());
    }

    @Override // X.InterfaceC744940T3x
    public Map<String, Object> Vp() {
        InfiniPackSyntheticData syntheticData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            return syntheticData.getMetadataMap();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Xj() {
        return Intrinsics.areEqual(this.LIZ.getEditReportModel().getContentSource(), "upload");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ym() {
        ShareContentType shareContentType;
        ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            shareContentType = shareToStoryModel.getShareContentType();
        } else {
            shareContentType = null;
        }
        if (shareContentType == ShareContentType.VIDEO) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Zr() {
        String curFilterIds = this.LIZ.getShootModel().getDraftShootModel().getCurFilterIds();
        if (curFilterIds == null) {
            return "";
        }
        return curFilterIds;
    }

    @Override // X.InterfaceC744940T3x
    public final String aq() {
        AVMusic music = this.LIZ.getEditorData().getAudioData().getMusic();
        if (music != null) {
            return music.getName();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final C0SFV bk() {
        return C2268221DjV.LIZ().LJJIIJ().LJJIIZI((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData()));
    }

    @Override // X.InterfaceC744940T3x
    public final String br() {
        String pic2videoSource = this.LIZ.getShootModel().getDraftShootModel().getPic2videoSource();
        if (pic2videoSource == null) {
            return "";
        }
        return pic2videoSource;
    }

    @Override // X.InterfaceC744940T3x
    public SlideGenericTemplateModel cj() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getSlideGenericTemplateModel();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public SlideImageTemplateModel cr() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getSlideImageTemplateModel();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String cs() {
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        Map<String, String> coreTrackParams = editReportModel.getCoreTrackParams();
        if (!coreTrackParams.containsKey("trends_id")) {
            coreTrackParams = editReportModel.getPassthoughMobParams();
        }
        return coreTrackParams.get("trends_id");
    }

    @Override // X.InterfaceC744940T3x
    public SlideEffectMusicModel es() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getSlideEffectMusicModel();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean fp() {
        InfiniMusicBeatModel musicBeatModel = this.LIZ.getEditorData().getAudioData().getMusicBeatModel();
        if (musicBeatModel != null) {
            return musicBeatModel.isUseMusicBeat();
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean fs() {
        Boolean boolValueOf;
        InfiniMusicBeatModel musicBeatModel = this.LIZ.getEditorData().getAudioData().getMusicBeatModel();
        if (musicBeatModel != null) {
            boolValueOf = Boolean.valueOf(musicBeatModel.isMusicBeatOpen());
        } else {
            boolValueOf = null;
        }
        return C759160TjT.LIZLLL(boolValueOf);
    }

    @Override // X.InterfaceC744940T3x
    public final AigcInfoModel getAigcInfoModel() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getAigcInfoModel();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String getMicroAppId() {
        MicroAppModel microAppModel = this.LIZ.getMiniAppModel().getMicroAppModel();
        if (microAppModel != null) {
            return microAppModel.getAppId();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final float getMusicVolume() {
        return (float) this.LIZ.getEditorData().getAudioData().getMusicModel().getMusicVolume();
    }

    @Override // X.InterfaceC744940T3x
    public final float getVoiceVolume() {
        return (float) this.LIZ.getEditorData().getAudioData().getMusicModel().getVoiceVolume();
    }

    @Override // X.InterfaceC744940T3x
    public final String hn() {
        UploadSaveModel saveModel;
        PublishModel publishModel = this.LIZ.getPublishModel();
        if (publishModel != null && (saveModel = publishModel.getSaveModel()) != null) {
            return saveModel.getLocalTempPath();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> i9() {
        return new ArrayList<>(this.LIZ.getShootModel().getDraftShootModel().getCameraLensInfo());
    }

    @Override // X.InterfaceC744940T3x
    public final boolean iq() {
        InfiniECModel ecModel = this.LIZ.getEcModel();
        if (ecModel == null || !ecModel.isCommerceShowOffVideo()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public GrootStickerModel jf() {
        InfiniPackStickerData stickerData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (stickerData = infiniPackData.getStickerData()) != null) {
            return stickerData.getGrootStickerModel();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int jn() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        return Intrinsics.areEqual(creationData.getEditorData().getAudioData().getMusicId(), C744890T3s.LIZ) ? 1 : 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean js() {
        if (!CreationReviewerExtKt.LLLLLJLJLL(this.LIZ) && !CreationReviewerExtKt.LLII(this.LIZ) && !CreationReviewerExtKt.LLILZLL(this.LIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean kj() {
        Boolean remoteVideoCanSkipUpload = this.LIZ.getPassThroughData().getRemoteVideoCanSkipUpload();
        if (remoteVideoCanSkipUpload != null) {
            return remoteVideoCanSkipUpload.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String kk() {
        String curFilerLabels = this.LIZ.getShootModel().getDraftShootModel().getCurFilerLabels();
        if (curFilerLabels == null) {
            return "";
        }
        return curFilerLabels;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean km() {
        ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            return Intrinsics.areEqual(shareToStoryModel.isQuickShareToStoryPublish(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer lf() {
        return Integer.valueOf(this.LIZ.getEditorData().getPackData().get(0).getSyntheticData().getWatermarkVideoWidth());
    }

    @Override // X.InterfaceC744940T3x
    public final boolean lm() {
        return Intrinsics.areEqual(this.LIZ.getEditorData().getEnterFrom(), "image_group_old_draft");
    }

    @Override // X.InterfaceC744940T3x
    public final String lo() {
        MvMobData mvMobData;
        MvThemeCreationData mvThemeCreationData = this.LIZ.getMvThemeCreationData();
        if (mvThemeCreationData != null && (mvMobData = mvThemeCreationData.getMvMobData()) != null) {
            return mvMobData.getMvTab();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String mo() {
        InfiniPassThroughDataForMob infiniPassThroughDataForMob = this.LIZ.getPassThroughData().getInfiniPassThroughDataForMob();
        if (infiniPassThroughDataForMob != null) {
            return infiniPassThroughDataForMob.getFromPropEffectParentId();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean mq() {
        if (C719710S4w.LJIIIZ(new C0TEQ(this.LIZ).LIZ()) != 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer mr() {
        return this.LIZ.getEditorData().getPackData().get(0).isBlackFrame();
    }

    @Override // X.InterfaceC744940T3x
    public final String ns() {
        String contentUnderstandingKey;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RecommendFrameResult recommendFrameResult = creationData.getEditorData().getRecommendFrameResult();
        if (recommendFrameResult == null || (contentUnderstandingKey = recommendFrameResult.getContentUnderstandingKey()) == null) {
            return "";
        }
        return contentUnderstandingKey;
    }

    @Override // X.InterfaceC744940T3x
    public final String po() {
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        Map<String, String> coreTrackParams = editReportModel.getCoreTrackParams();
        if (!coreTrackParams.containsKey("trends_name")) {
            coreTrackParams = editReportModel.getPassthoughMobParams();
        }
        return coreTrackParams.get("trends_name");
    }

    @Override // X.InterfaceC744940T3x
    public GrootModelResultStruct<GrootDetailInfoStruct> ps() {
        InfiniPackStickerData stickerData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (stickerData = infiniPackData.getStickerData()) != null) {
            return stickerData.getGrootModelResultStructFromSmartScan();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final DynamicTemplateInfo qm() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getDynamicTemplateInfo();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qo() {
        if (this.LIZ.getEditReportModel().getQuickSaveType() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qr() {
        LiveModel liveModel = this.LIZ.getLiveModel();
        if (liveModel != null && C748290TGu.LIZJ(liveModel)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final EditPageSlideEffectMobModel rl() {
        InfiniEditEffectData editPageEffectData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null) {
            return editPageEffectData.getEditPageSlideEffectMobModel();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String sn() {
        if (this.LIZ.getEditorData().getAudioData().getMusicModel().getVoiceVolume() > 0.0d) {
            return "on";
        }
        return "off";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tl() {
        LiveModel liveModel = this.LIZ.getLiveModel();
        if (liveModel != null && C748290TGu.LIZJ(liveModel) && !TextUtils.isEmpty(liveModel.getPromotionId())) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String um() {
        ShareContext shareContext;
        MainBusinessContext mainBusinessContextMo15if = mo15if();
        if (mainBusinessContextMo15if != null && (shareContext = mainBusinessContextMo15if.getShareContext()) != null) {
            return shareContext.mClientKey;
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int videoHeight() {
        InfiniPackSyntheticData syntheticData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            return syntheticData.getPreviewDrawHeight();
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final int videoWidth() {
        InfiniPackSyntheticData syntheticData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            return syntheticData.getPreviewDrawWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer vn() {
        SocialData socialData = this.LIZ.getSocialData();
        if (socialData != null) {
            return Integer.valueOf(socialData.getExtraSocialExpressType());
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yk() {
        return StringExtKt.isNotNullOrEmpty(this.LIZ.getShootModel().getDraftShootModel().getVideoSpeed());
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yn() {
        ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
        if (shareToStoryModel != null) {
            return Intrinsics.areEqual(shareToStoryModel.getHasEdit(), Boolean.TRUE);
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String zl() {
        IMStartEditPageParam startEditPageParam;
        ImShootBaseData baseData;
        InfiniIMShareModel infiniIMShareModelLIZ = C0TMK.LIZ(this.LIZ);
        if (infiniIMShareModelLIZ != null && (startEditPageParam = infiniIMShareModelLIZ.getStartEditPageParam()) != null && (baseData = startEditPageParam.getBaseData()) != null) {
            return baseData.getImEntrance();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Bq() {
        String uuid;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData == null || (uuid = infiniPackData.getUuid()) == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return uuid;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ci() {
        this.LIZ.getEditorData().getPackData();
        if (this.LIZ.getEditorData().isImageMode() || (PublishSlidesNewPreviewStyleExperiment.getValue() && this.LIZ.getEditorData().isSlides())) {
            if (CoverMobKt.LJ(this.LIZ)) {
                return true;
            }
            return false;
        }
        if (getPublishModel().isCoverImageEdited()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int Dj() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ArrayList arrayList = (ArrayList) CreationReviewerExtKt.p0(creationData);
        int i = 0;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (((StickerItemModel) it.next()).isTextSticker() && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Dm() {
        String templateId;
        if (Jm()) {
            SlideGenericTemplateModel slideGenericTemplateModelCj = cj();
            String templateId2 = null;
            if (slideGenericTemplateModelCj != null) {
                templateId = slideGenericTemplateModelCj.getTemplateId();
            } else {
                templateId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(templateId)) {
                SlideGenericTemplateModel slideGenericTemplateModelCj2 = cj();
                if (slideGenericTemplateModelCj2 != null) {
                    templateId2 = slideGenericTemplateModelCj2.getTemplateId();
                }
                if (Intrinsics.areEqual(templateId2, lk())) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ek() {
        EditInsertPropParam editInsertPropParam;
        List<String> customPropIds;
        if (!CreationReviewerExtKt.LLLLII(this.LIZ) || (editInsertPropParam = this.LIZ.getRecordPropModel().getEditInsertPropParam()) == null || (customPropIds = editInsertPropParam.getCustomPropIds()) == null || !(!customPropIds.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ep() {
        if (!TextUtils.equals(this.LIZ.getEditReportModel().getShootWay(), "lv_sync") && !TextUtils.equals(this.LIZ.getEditReportModel().getShootWay(), "retouch_sync") && !TextUtils.equals(this.LIZ.getEditReportModel().getShootWay(), "beautyme_sync")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fi() {
        EditInsertPropParam editInsertPropParam;
        List<String> customPropIds;
        if (!CreationReviewerExtKt.LLLL(this.LIZ) || (editInsertPropParam = this.LIZ.getRecordPropModel().getEditInsertPropParam()) == null || (customPropIds = editInsertPropParam.getCustomPropIds()) == null || !customPropIds.isEmpty()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final EnableMode Fk() {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorAutoAnchor editorAutoAnchor;
        EnableMode enable;
        FeatureConfig featureConfig = this.LIZ.getFeatureConfig();
        if (featureConfig == null || (pageEditor = featureConfig.getPageEditor()) == null || (feature = pageEditor.getFeature()) == null || (editorAutoAnchor = feature.getEditorAutoAnchor()) == null || (enable = editorAutoAnchor.getEnable()) == null) {
            return EnableMode.ENABLEMOEE_WITH_STATUS;
        }
        return enable;
    }

    @Override // X.InterfaceC744940T3x
    public String Hj() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            sb.append(((InfiniPackData) it.next()).getOriginResolution());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return StringsKt__StringsKt.removeSuffix(sb, Constants.ACCEPT_TIME_SEPARATOR_SP).toString();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Hk() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!Intrinsics.areEqual("search_tag_page", creationData.getEditReportModel().getShootWay()) && !Intrinsics.areEqual("douyin_trending_search", creationData.getEditReportModel().getShootWay())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ik() {
        String str;
        VideoShareInfoStruct videoShareInfoStruct;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        if (shareToStoryModel != null && (videoShareInfoStruct = shareToStoryModel.getVideoShareInfoStruct()) != null) {
            str = videoShareInfoStruct.extra;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str).optString("jumpTitle");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.cre1", "pajutit", "java/lang/Exception", ProfileManager.VERSION);
                return "";
            }
        }
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final int Ip() {
        String strNn = Nn();
        String strMq = Mq();
        if (!StringExtKt.isNotNullOrEmpty(strNn)) {
            strNn = null;
        }
        if (strNn == null || strMq == null) {
            return 0;
        }
        if (!this.LJI.contains(strMq) && !StringsKt__StringsJVMKt.startsWith$default(strMq, "edit_page_search", false, 2, null)) {
            return 2;
        }
        return 1;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Jr() {
        String originResourcePath;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        InfiniProjectData editorData = this.LIZ.getEditorData();
        if (editorData != null && (packData = editorData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
            originResourcePath = infiniClipOriginalData.getOriginResourcePath();
        } else {
            originResourcePath = null;
        }
        return NetworkUtils.LIZJ(originResourcePath);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kj() {
        CreationData creationData = this.LIZ;
        if (creationData == null) {
            return false;
        }
        if ((!Intrinsics.areEqual("comment_reply", creationData.getEditReportModel().getShootWay()) && !Intrinsics.areEqual(UGCMonitor.TYPE_WENDA_ANSWER, creationData.getEditReportModel().getShootWay()) && !Intrinsics.areEqual("video_reply", creationData.getEditReportModel().getShootWay())) || creationData.getCommentVideoModel() == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final InteractStickerStruct LJ() {
        if (this.LIZ.getEditReportModel().getFlashMobStruct() == null) {
            this.LIZ.getEditReportModel().setFlashMobStruct(this.LIZ.getEditorData().getProjectStickerData().getFlashMobStickerStruct());
        }
        return this.LIZ.getEditReportModel().getFlashMobStruct();
    }

    @Override // X.InterfaceC744940T3x
    public final InteractStickerStruct LJJ() {
        if (this.LIZ.getEditReportModel().getHashtagStruct() == null) {
            this.LIZ.getEditReportModel().setHashtagStruct(this.LIZ.getEditorData().getProjectStickerData().getHashtagStickerStruct());
        }
        return this.LIZ.getEditReportModel().getHashtagStruct();
    }

    @Override // X.InterfaceC744940T3x
    public String LJJIII() {
        String draftDirFilePath;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)) != null) {
            draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
        } else {
            draftDirFilePath = null;
        }
        return String.valueOf(draftDirFilePath);
    }

    @Override // X.InterfaceC744940T3x
    public final Triple<Integer, Integer, Integer> LJJIIJZLJL() {
        C711530Roq mediaCount = this.LIZ.getEditorData().getMediaCount();
        return new Triple<>(Integer.valueOf(mediaCount.LIZ), Integer.valueOf(mediaCount.LIZIZ), Integer.valueOf(mediaCount.LIZLLL));
    }

    @Override // X.InterfaceC744940T3x
    public InfoStickerModel LJJIIZI() {
        Object next;
        InfiniPackStickerData stickerData;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InfiniPackData) next).getStickerData().getInfoStickerModel() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) next;
        if (infiniPackData == null || (stickerData = infiniPackData.getStickerData()) == null) {
            return null;
        }
        return stickerData.getInfoStickerModel();
    }

    @Override // X.InterfaceC744940T3x
    public boolean LJJIJ() {
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    public final int LJJIJIL() {
        CreationData creationData = this.LIZ;
        EditPermissionModel editPermissionModel = creationData.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.INFINI_CREATION_DATA_PROVIDER_GETTER;
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        return C748930TJg.LJ(new C745360T5n(awemePermissionDependScene, creationId), editPermissionModel);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LLIIIL() {
        if (!CreationReviewerExtKt.LLZZLLIL(this.LIZ) || ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData())).getSyntheticData().getPreviewDrawWidth() >= ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData())).getSyntheticData().getPreviewDrawHeight()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public InterfaceC744920T3v Li() {
        if (this.LIZ.getEditorData().getPackData().size() > 0 && !((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData())).getOriginDataList().isEmpty()) {
            return new InterfaceC744920T3v(this) { // from class: X.0TK1
                public final InfiniPackData LIZ;
                public final InfiniClipOriginalData LIZIZ;

                @Override // X.InterfaceC744920T3v
                public final int LJJIIJ() {
                    return this.LIZIZ.getOriginWidth();
                }

                @Override // X.InterfaceC744920T3v
                public final int LJJIIJZLJL() {
                    return this.LIZIZ.getOriginHeight();
                }

                @Override // X.InterfaceC744920T3v
                public final int LJJIIZ() {
                    return (int) this.LIZIZ.getPlayDuration();
                }

                @Override // X.InterfaceC744920T3v
                public final int LJJIIZI() {
                    return this.LIZIZ.getOriginBitrate();
                }

                @Override // X.InterfaceC744920T3v
                public final int fps() {
                    return this.LIZIZ.getOriginFps();
                }

                @Override // X.InterfaceC744920T3v
                public final String LJJIII() {
                    return ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getOriginDataList())).getDraftDirFilePath();
                }

                {
                    InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData());
                    this.LIZ = infiniPackData;
                    this.LIZIZ = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList());
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public boolean Nk() {
        for (Object obj : this.LIZ.getEditorData().getPackData()) {
            if (((InfiniPackData) obj).getEditedData().isTrimmed()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ok() {
        ArrayList<Integer> countDownModes = this.LIZ.getShootModel().getCountDownModes();
        if (countDownModes != null) {
            Iterator<Integer> it = countDownModes.iterator();
            while (it.hasNext()) {
                if (it.next().intValue() != 0) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qk() {
        PublishModel publishModel;
        UploadSaveModel saveModel;
        if (this.LIZ.getPublishModel().getSaveModel() == null || (publishModel = this.LIZ.getPublishModel()) == null || (saveModel = publishModel.getSaveModel()) == null || !C749430TLe.LIZ(saveModel)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qm() {
        boolean zIsFromAvatarChanging;
        Intrinsics.checkNotNullParameter(this, "<this>");
        StaticImageVideoContext staticImageVideoContext = Om().getStaticImageVideoContext();
        if (staticImageVideoContext != null) {
            zIsFromAvatarChanging = staticImageVideoContext.isFromAvatarChanging();
        } else {
            zIsFromAvatarChanging = false;
        }
        if (!zIsFromAvatarChanging && getSocialData().getExtraSocialExpressType() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Rj() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        if ((packData instanceof Collection) && packData.isEmpty()) {
            return false;
        }
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            if (InfiniPackDataReviewerExtKt.LJJJJL((InfiniPackData) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Rq() {
        for (Object obj : this.LIZ.getEditorData().getPackData()) {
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

    @Override // X.InterfaceC744940T3x
    public final String Rr() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        try {
            String strLIZJ = C2325508x8.LIZJ(UploadInfoHelper.LJIILIIL(creationData));
            Intrinsics.checkNotNull(strLIZJ);
            return strLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.upl2", "gupistr2", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C0GHI.LIZIZ, O.C("getUploadInfoStr error: ", e.getMessage()));
            return "";
        }
    }

    @Override // X.InterfaceC744940T3x
    public boolean Sl() {
        for (Object obj : this.LIZ.getEditorData().getPackData()) {
            if (InfiniPackDataReviewerExtKt.LJIILL((InfiniPackData) obj)) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Sp() {
        List<InfiniClipOriginalData> originDataList;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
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

    @Override // X.InterfaceC744940T3x
    public final boolean Sr() {
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((InfiniPackData) it.next()).getSmartBeautyData().isSmartBeauty()) {
                z = true;
            }
        }
        return z;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Tm() {
        String strNq = Nq();
        if (strNq == null) {
            return false;
        }
        if (!Intrinsics.areEqual("lv", strNq) && !Intrinsics.areEqual("beautyme", strNq) && !Intrinsics.areEqual("retouch", strNq)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final Boolean Tr() {
        InfiniSubtitleData subtitleData;
        if (this.LIZ.getEditorData().getPackData().size() <= 0 || (subtitleData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData())).getSubtitleData()) == null) {
            return null;
        }
        return subtitleData.isMandarinTranslation();
    }

    @Override // X.InterfaceC744940T3x
    public final int Uj() {
        String strNn = Nn();
        String strMq = Mq();
        if (!StringExtKt.isNotNullOrEmpty(strNn)) {
            strNn = null;
        }
        if (strNn != null && strMq != null) {
            if (!this.LJII.contains(strMq) && !StringsKt__StringsJVMKt.startsWith$default(strMq, "shoot_page_search", false, 2, null)) {
                if (!this.LJI.contains(strMq)) {
                    return 2;
                }
            } else {
                return 1;
            }
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Up() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        String shootEnterFrom = creationData.getEditReportModel().getShootEnterFrom();
        if ((shootEnterFrom != null && C1301950jsM.LIZ.LJII(shootEnterFrom)) || CreationReviewerExtKt.LLLFF(creationData) || CreationReviewerExtKt.LLLFFI(creationData)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Vl() {
        String strVj = vj();
        Integer numValueOf = null;
        if (TextUtils.isEmpty(strVj)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strVj);
            if (jSONObject.has("show_anchor")) {
                numValueOf = Integer.valueOf(jSONObject.optInt("show_anchor"));
                return numValueOf;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.inf11", "gsanc", "java/lang/Exception", ProfileManager.VERSION);
        }
        return numValueOf;
    }

    @Override // X.InterfaceC744940T3x
    public final SlideGenericTemplateModel Wq() {
        Object next;
        InfiniEditEffectData editPageEffectData;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (InfiniPackDataReviewerExtKt.LJJIJIL((InfiniPackData) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) next;
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null) {
            return null;
        }
        return editPageEffectData.getSlideGenericTemplateModel();
    }

    @Override // X.InterfaceC744940T3x
    public final int Wr() {
        String templateId;
        SlideGenericTemplateModel slideGenericTemplateModelCj = cj();
        if (slideGenericTemplateModelCj == null || (templateId = slideGenericTemplateModelCj.getTemplateId()) == null || !StringExtKt.isNotNullOrEmpty(templateId) || !StringExtKt.isNotNullOrEmpty(slideGenericTemplateModelCj.getMvSource())) {
            return 0;
        }
        if (CollectionsKt___CollectionsKt.contains(this.LJ, slideGenericTemplateModelCj.getMvSource())) {
            return 1;
        }
        return 2;
    }

    @Override // X.InterfaceC744940T3x
    public final String Xk() {
        InfiniSubtitlesTemplateData subtitlesTemplate;
        SubtitlesTemplateInfo templateInfo;
        Effect effect;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        if (!it.hasNext() || (subtitlesTemplate = ((InfiniPackData) it.next()).getSubtitlesTemplate()) == null || (templateInfo = subtitlesTemplate.getTemplateInfo()) == null || (effect = templateInfo.getEffect()) == null) {
            return null;
        }
        return effect.getEffectId();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Yk() {
        InfiniPackStickerData stickerData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (stickerData = infiniPackData.getStickerData()) != null && stickerData.getRecordGrootModel() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Yl() {
        InfiniSubtitlesTemplateData subtitlesTemplate;
        String currentSlotsType;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        if (!it.hasNext() || (subtitlesTemplate = ((InfiniPackData) it.next()).getSubtitlesTemplate()) == null || (currentSlotsType = subtitlesTemplate.getCurrentSlotsType()) == null) {
            return null;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = currentSlotsType.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    @Override // X.InterfaceC744940T3x
    public final Pair<String, Integer> Zl() {
        int imageCurrentIndex = 0;
        String str = "default";
        if (CreationReviewerExtKt.LLLLLLZ(this.LIZ)) {
            CoverPublishModel coverPublishModel = this.LIZ.getPublishModel().getCoverPublishModel();
            if (coverPublishModel != null && (imageCurrentIndex = coverPublishModel.getImageCurrentIndex()) != 0) {
                str = "select";
            }
            return new Pair<>(str, Integer.valueOf(imageCurrentIndex));
        }
        return new Pair<>("default", 0);
    }

    @Override // X.InterfaceC744940T3x
    public String aj() {
        InfiniAudioEffectData audioEffectData;
        String selectVoiceTab;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditorData().getPackData().size() <= 0 || (audioEffectData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getAudioEffectData()) == null || (selectVoiceTab = audioEffectData.getSelectVoiceTab()) == null) {
            return "";
        }
        return selectVoiceTab;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0038  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String ar() {
        /*
            r4 = this;
            java.lang.String r3 = r4.zk()
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel r0 = r0.getShootModel()
            com.ss.ugc.aweme.creative.ShootModel r0 = r0.getDraftShootModel()
            java.lang.String r2 = r0.getCurFilerLabels()
            if (r2 == 0) goto L3f
            int r0 = r2.length()
            if (r0 == 0) goto L38
            if (r3 == 0) goto L36
            int r0 = r3.length()
            if (r0 == 0) goto L36
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r2)
            r0 = 44
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L36:
            if (r2 == 0) goto L3f
        L38:
            int r0 = r2.length()
            if (r0 == 0) goto L3f
            return r2
        L3f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.ar():java.lang.String");
    }

    @Override // X.InterfaceC744940T3x
    public final String bo() {
        String cutSameMvId;
        String str;
        MvCreateVideoData mvCreateVideoDataLJIILJJIL = LJIILJJIL();
        if (mvCreateVideoDataLJIILJJIL != null && (str = mvCreateVideoDataLJIILJJIL.mvId) != null && str.length() > 0) {
            return str;
        }
        CutSameEditData cutSameEditDataVj = Vj();
        if (cutSameEditDataVj != null && (cutSameMvId = cutSameEditDataVj.getCutSameMvId()) != null && cutSameMvId.length() > 0) {
            return cutSameMvId;
        }
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final Integer co() {
        BizData bizData;
        BizDataSchemaCompat bizDataSchemaCompat;
        YuandanBizData yuanDanConfig;
        Integer memoryType;
        Creation creation;
        CreationData creationData = this.LIZ;
        if (creationData != null && (creation = creationData.getCreation()) != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (yuanDanConfig = bizDataSchemaCompat.getYuanDanConfig()) != null && (memoryType = yuanDanConfig.getMemoryType()) != null) {
            return memoryType;
        }
        CreationModel creationModel = this.LIZ.getEditReportModel().getCreationModel();
        if (creationModel == null) {
            return null;
        }
        return creationModel.getMemoryType();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean cp() {
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (((InfiniPackData) it.next()).getEditedData().getModifyInCrop()) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String dn() {
        InfiniSubtitleData subtitleData;
        if (this.LIZ.getEditorData().getPackData().size() <= 0 || (subtitleData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData())).getSubtitleData()) == null) {
            return null;
        }
        return subtitleData.getTranslationLanguage();
    }

    @Override // X.InterfaceC744940T3x
    /* renamed from: do */
    public final Integer mo14do() {
        String contentSource;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        EditReportModel editReportModel = creationData.getEditReportModel();
        if (editReportModel != null) {
            contentSource = editReportModel.getContentSource();
        } else {
            contentSource = null;
        }
        if (!Intrinsics.areEqual(contentSource, "shoot")) {
            return null;
        }
        return Integer.valueOf(!CreationReviewerExtKt.LIZJ(creationData) ? 1 : 0);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean dq() {
        for (Object obj : this.LIZ.getEditorData().getPackData()) {
            if (((InfiniPackData) obj).getEditedData().getHasEdited()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:?, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0029, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLFZ(r3.LIZ) != false) goto L17;
     */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean fl() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r2 = r0.iterator()
        Le:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L23
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJII(r0)
            if (r0 == 0) goto Le
            if (r1 != 0) goto L2d
        L23:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r3.LIZ
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LLFZ(r0)
            if (r0 != 0) goto L2d
            r0 = 0
            return r0
        L2d:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.fl():boolean");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean fn() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            if (((InfiniPackData) it.next()).getEditedData().isTransformed()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final BeautyModel getBeautyModel() {
        BeautyModel oldBeautyModel = this.LIZ.getRecordBeautyModel().getOldBeautyModel();
        if (oldBeautyModel == null) {
            return new BeautyModel(null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, new ArrayList(), 0, 0, -1, new ArrayList(), null);
        }
        return oldBeautyModel;
    }

    @Override // X.InterfaceC744940T3x
    public final CoverPublishModel getCoverPublishModel() {
        CoverPublishModel coverPublishModel = this.LIZ.getPublishModel().getCoverPublishModel();
        if (coverPublishModel == null) {
            return new CoverPublishModel(new EffectTextModel(false, null, null, null, null), -1.0f, 0.0f, 0.0f, null, false, 0.0f, -1, false, null, null, 0, -1.0f, -1.0f, false);
        }
        return coverPublishModel;
    }

    @Override // X.InterfaceC744940T3x
    public final Chapter getDraftChapter() {
        if (getPublishModel().getChapter() == null) {
            getPublishModel().setChapter(new Chapter(new ArrayList(), null, null, null, new ArrayList()));
        }
        return getPublishModel().getChapter();
    }

    @Override // X.InterfaceC744940T3x
    public final String getPrePage() {
        EditOriginTextModel originTextModel = this.LIZ.getOriginTextModel();
        if (originTextModel != null && Intrinsics.areEqual(originTextModel.isAiText(), Boolean.TRUE)) {
            return "text_to_photo_page";
        }
        return this.LIZ.getEditorData().getEditorPrePage();
    }

    @Override // X.InterfaceC744940T3x
    public String getUploadId() {
        InfiniAudioEffectData audioEffectData;
        String uploadId;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (creationData.getEditorData().getPackData().size() <= 0 || (audioEffectData = ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData())).getAudioEffectData()) == null || (uploadId = audioEffectData.getUploadId()) == null) {
            return "";
        }
        return uploadId;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hr() {
        SlideGenericTemplateModel slideGenericTemplateModelCj = cj();
        if (slideGenericTemplateModelCj == null || !StringExtKt.isNotNullOrEmpty(slideGenericTemplateModelCj.getTemplateId())) {
            return false;
        }
        if (!Intrinsics.areEqual(slideGenericTemplateModelCj.getMvSource(), "inspiration_tab") && !Intrinsics.areEqual(slideGenericTemplateModelCj.getMvSource(), "mv_tab_banner")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean il() {
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            if (InfiniPackDataReviewerExtKt.LJJJ((InfiniPackData) it.next())) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int io() {
        String title;
        String text;
        int length = 0;
        if (Ke()) {
            length = 0 + Dj();
        }
        PublishModel publishModel = this.LIZ.getPublishModel();
        if (publishModel != null && (text = publishModel.getText()) != null) {
            length += text.length();
        }
        PublishModel publishModel2 = this.LIZ.getPublishModel();
        if (publishModel2 != null && (title = publishModel2.getTitle()) != null) {
            return length + title.length();
        }
        return length;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isFromNotes() {
        String str;
        Map<String, String> createAwemeParams;
        if (!CreationReviewerExtKt.LLLLZLLIL(this.LIZ)) {
            CreationModel creationModel = getEditReportModel().getCreationModel();
            if (creationModel != null && (createAwemeParams = creationModel.getCreateAwemeParams()) != null) {
                str = createAwemeParams.get("publish_way");
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isFromShoot() {
        boolean z;
        boolean z2;
        if (this.LIZ.getEditContextModel().getOriginal() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (!kf() && !isMvThemeVideoType() && !Qm()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z || z2) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isLongVideo() {
        if (!CreationReviewerExtKt.g(this.LIZ) || ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData())).getSyntheticData().getTotalPlayDuration() < 61000) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean kl() {
        String editFilterId;
        Iterator it = CollectionsKt___CollectionsKt.asSequence(this.LIZ.getEditorData().getPackData()).iterator();
        while (it.hasNext()) {
            FilterModel filterModel = ((InfiniPackData) it.next()).getFilterModel();
            if (filterModel != null) {
                editFilterId = filterModel.getEditFilterId();
            } else {
                editFilterId = null;
            }
            if (StringExtKt.isNotNullOrEmpty(editFilterId) || (!r1.getFilterList().isEmpty())) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean lj() {
        if (this.LIZ.getEditorData().getPackData().size() == 1 && ((InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZ.getEditorData().getPackData())).getOriginDataList().size() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ml() {
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (((InfiniPackData) it.next()).getNativeTextData() != null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer mp() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        int i = 0;
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJIIJZLJL((InfiniPackData) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return Integer.valueOf(i);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nl() {
        if (!CreationReviewerExtKt.LLLLLLZ(this.LIZ) && !CreationReviewerExtKt.k0(this.LIZ)) {
            if (CreationReviewerExtKt.g(this.LIZ) || CreationReviewerExtKt.j(this.LIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nm() {
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJI((InfiniPackData) it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean no() {
        if (getSocialData().getExtraSocialExpressType() != 6 && getSocialData().getExtraSocialExpressType() != 7 && getSocialData().getExtraSocialExpressType() != 9 && getSocialData().getExtraSocialExpressType() != 10 && getSocialData().getExtraSocialExpressType() != 11) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String np() {
        String strLp = lp();
        String curFilterIds = this.LIZ.getShootModel().getDraftShootModel().getCurFilterIds();
        if (curFilterIds == null) {
            curFilterIds = "";
        }
        if (curFilterIds.length() != 0 && strLp != null && strLp.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(curFilterIds);
            sb.append(',');
            sb.append(strLp);
            return StringBuilderCache.release(sb);
        }
        if (curFilterIds.length() == 0) {
            return strLp;
        }
        return curFilterIds;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nr() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (CreationReviewerExtKt.LLLZ(creationData)) {
            List<InfiniPackData> packData = creationData.getEditorData().getPackData();
            if (!(packData instanceof Collection) || !packData.isEmpty()) {
                Iterator<T> it = packData.iterator();
                while (it.hasNext()) {
                    if (InfiniPackDataReviewerExtKt.LJJIIZI((InfiniPackData) it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean oj() {
        for (Object obj : this.LIZ.getEditorData().getPackData()) {
            if (((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) obj).getOriginDataList())).isHDR()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean oq() {
        /*
            r2 = this;
            boolean r0 = r2.Ke()
            if (r0 != 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r2.LIZ
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            r1 = 0
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getText()
        L13:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r2.LIZ
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            if (r0 == 0) goto L25
            java.lang.String r1 = r0.getTitle()
        L25:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L33
            r0 = 0
        L2c:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L31:
            r0 = r1
            goto L13
        L33:
            r0 = 1
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.oq():java.lang.Boolean");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean pj() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        while (it.hasNext()) {
            if (((StickerItemModel) it.next()).hasEditTime) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final List<InfiniAdvanceEditEffectData> pq() {
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniPackData) it.next()).getAdvanceEditEffectData());
        }
        return arrayList;
    }

    @Override // X.InterfaceC744940T3x
    public boolean rk() {
        for (Object obj : this.LIZ.getEditorData().getPackData()) {
            if (((InfiniPackData) obj).getSyntheticData().isSyntheticHardEncode()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public boolean sf() {
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJJLL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        return !arrayList.isEmpty();
    }

    @Override // X.InterfaceC744940T3x
    public final InfiniNativeTextData to() {
        Object next;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((InfiniPackData) next).getNativeTextData() != null) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) next;
        if (infiniPackData == null) {
            return null;
        }
        return infiniPackData.getNativeTextData();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean uq() {
        if (CreationReviewerExtKt.g(this.LIZ) && !CreationReviewerExtKt.LLZZZZ(this.LIZ)) {
            CreationData creationData = this.LIZ;
            return C0TKQ.LIZIZ(creationData, (InfiniPackData) CollectionsKt___CollectionsKt.first((List) creationData.getEditorData().getPackData()));
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public boolean ur() {
        for (Object obj : this.LIZ.getEditorData().getPackData()) {
            if (((InfiniPackData) obj).hasOriginalSoundFile()) {
                if (obj != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean wj() {
        if (this.LIZ.getPublishModel().getSaveModel() != null) {
            UploadSaveModel saveModel = this.LIZ.getPublishModel().getSaveModel();
            Intrinsics.checkNotNull(saveModel);
            if (saveModel.isSaveLocal()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int wk() {
        InfiniMusicBeatModel musicBeatModel = this.LIZ.getEditorData().getAudioData().getMusicBeatModel();
        if (!fp()) {
            return 0;
        }
        if (musicBeatModel != null && musicBeatModel.getManualApplyBeats()) {
            return 1;
        }
        return 2;
    }

    @Override // X.InterfaceC744940T3x
    public final int Ap() {
        int i;
        List<StickerItemModel> list;
        Boolean boolValueOf;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
            if (infoStickerModel == null || (list = infoStickerModel.stickers) == null || ((list instanceof Collection) && list.isEmpty())) {
                i = 0;
            } else {
                Iterator<T> it2 = list.iterator();
                i = 0;
                while (it2.hasNext()) {
                    StickerMobParams stickerMobParams = ((StickerItemModel) it2.next()).stickerMobParams;
                    if (stickerMobParams != null) {
                        boolValueOf = Boolean.valueOf(stickerMobParams.isIMSticker());
                    } else {
                        boolValueOf = null;
                    }
                    if (C759160TjT.LIZLLL(boolValueOf) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
        }
        return i2;
    }

    @Override // X.InterfaceC744940T3x
    public final int Bi() {
        ThirdMetaData metadata;
        MusicInfo musicInfo;
        Integer startTime;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!TextUtils.isEmpty(CreationReviewerExtKt.LJJJJ(creationData)) && CreationReviewerExtKt.LLJLLIL(creationData) && (metadata = creationData.getThirdPartyShare().getMetadata()) != null && (musicInfo = metadata.getMusicInfo()) != null && (startTime = musicInfo.getStartTime()) != null && startTime.intValue() > 0) {
            return startTime.intValue();
        }
        return creationData.getEditorData().getAudioData().getMusicStartTime();
    }

    @Override // X.InterfaceC744940T3x
    public boolean Fp() {
        Object next;
        String currentSlotsType;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        ArrayList<UtteranceWithWords> subtitleList;
        LanguageData languageData;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (true) {
            String currentLanguage = null;
            if (!it.hasNext()) {
                return false;
            }
            next = it.next();
            InfiniPackData infiniPackData = (InfiniPackData) next;
            InfiniSubtitlesTemplateData subtitlesTemplate2 = infiniPackData.getSubtitlesTemplate();
            if (subtitlesTemplate2 != null) {
                currentSlotsType = subtitlesTemplate2.getCurrentSlotsType();
            } else {
                currentSlotsType = null;
            }
            InfiniSubtitlesTemplateData subtitlesTemplate3 = infiniPackData.getSubtitlesTemplate();
            if (subtitlesTemplate3 != null && (languageData = subtitlesTemplate3.getLanguageData(currentSlotsType)) != null) {
                currentLanguage = languageData.getCurrentLanguage();
            }
            InfoStickerModel infoStickerModel = infiniPackData.getStickerData().getInfoStickerModel();
            if ((infoStickerModel != null && infoStickerModel.hasSubtitle()) || (currentLanguage != null && (subtitlesTemplate = infiniPackData.getSubtitlesTemplate()) != null && (subtitleList = subtitlesTemplate.getSubtitleList(currentSlotsType, currentLanguage)) != null && (!subtitleList.isEmpty()))) {
                break;
            }
        }
        if (next == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Gm() {
        String saveLocalCreationType;
        String saveLocalCreationType2;
        SaveLocalModel saveLocalModel = this.LIZ.getSaveLocalModel();
        InfiniPackMode mode = null;
        if (saveLocalModel != null) {
            saveLocalCreationType = saveLocalModel.getSaveLocalCreationType();
        } else {
            saveLocalCreationType = null;
        }
        if (!Intrinsics.areEqual(saveLocalCreationType, "single_image")) {
            SaveLocalModel saveLocalModel2 = this.LIZ.getSaveLocalModel();
            if (saveLocalModel2 != null) {
                saveLocalCreationType2 = saveLocalModel2.getSaveLocalCreationType();
            } else {
                saveLocalCreationType2 = null;
            }
            if (!Intrinsics.areEqual(saveLocalCreationType2, "image_collection_current_image")) {
                return false;
            }
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null) {
            mode = infiniPackData.getMode();
        }
        if (mode == InfiniPackMode.SINGLE_IMAGE) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (r3.hasNext() == false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
    
        r2 = r3.next();
        r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x004c, code lost:
    
        if (r1.getOriginDataList().size() != 1) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        if (X.C749640TLz.LIZJ(X.C749640TLz.LIZIZ(r1)) == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r2 == null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0029, code lost:
    
        r3 = r6.LIZ.getEditorData().getPackData().iterator();
     */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean Jk() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r2 = r0.iterator()
        Le:
            boolean r0 = r2.hasNext()
            r5 = 0
            r4 = 1
            if (r0 == 0) goto L29
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.AIImageExpandData r0 = r0.getAiImageExpandData()
            int r0 = r0.getStatus()
            if (r0 != r4) goto Le
            if (r1 != 0) goto L5a
        L29:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r3 = r0.iterator()
        L37:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r2 = r3.next()
            r1 = r2
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r1 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1
            java.util.List r0 = r1.getOriginDataList()
            int r0 = r0.size()
            if (r0 != r4) goto L37
            java.util.ArrayList r0 = X.C749640TLz.LIZIZ(r1)
            boolean r0 = X.C749640TLz.LIZJ(r0)
            if (r0 == 0) goto L37
            if (r2 == 0) goto L5b
        L5a:
            r5 = 1
        L5b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Jk():boolean");
    }

    @Override // X.InterfaceC744940T3x
    public final int LJIIZILJ() {
        int originFps;
        String draftDirFilePath;
        VEUtils.VEVideoFileInfo vEVideoFileInfoLIZ;
        List<InfiniClipOriginalData> originDataList;
        InfiniClipOriginalData infiniClipOriginalData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null && (infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList)) != null) {
            originFps = infiniClipOriginalData.getOriginFps();
            draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
            if (draftDirFilePath == null) {
            }
            if (originFps != -100 && !TextUtils.isEmpty(draftDirFilePath) && (vEVideoFileInfoLIZ = C532680Ko3.LIZ(draftDirFilePath)) != null) {
                return vEVideoFileInfoLIZ.fps;
            }
            return originFps;
        }
        originFps = -1;
        draftDirFilePath = "";
        if (originFps != -100) {
        }
        return originFps;
    }

    @Override // X.InterfaceC744940T3x
    public final String Lo() {
        String hashTagName;
        List<TextExtraStruct> textExtra = this.LIZ.getPublishModel().getTextExtra();
        ArrayList arrayList = new ArrayList();
        for (Object obj : textExtra) {
            TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
            if (textExtraStruct.getType() == 1 && (hashTagName = textExtraStruct.getHashTagName()) != null && hashTagName.length() != 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((TextExtraStruct) it.next()).getHashTagName());
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Np() {
        /*
            r6 = this;
            r5 = 0
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r6.LIZ     // Catch: java.lang.Throwable -> L27
            com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout r1 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.LJJJJIZL(r0)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L25
            java.lang.String r0 = "commentContentText"
            com.ss.android.ugc.aweme.services.share_story.layout.View r0 = com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayoutExtKt.findViewById(r1, r0)     // Catch: java.lang.Throwable -> L27
            com.ss.android.ugc.aweme.services.share_story.layout.ImageView r0 = (com.ss.android.ugc.aweme.services.share_story.layout.ImageView) r0     // Catch: java.lang.Throwable -> L27
            if (r0 == 0) goto L25
            java.lang.String r1 = com.ss.android.ugc.aweme.services.share_story.layout.ImageViewExtraExtKt.getPostscript(r0)     // Catch: java.lang.Throwable -> L27
            if (r1 == 0) goto L25
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)     // Catch: java.lang.Throwable -> L27
            r0 = r0 ^ 1
            if (r0 == 0) goto L25
        L21:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L27
            goto L3a
        L25:
            r1 = r5
            goto L21
        L27:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.mob.dat4.pro4.inf11"
            java.lang.String r0 = "shareCommentContent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L3a:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L41
            r5 = r1
        L41:
            java.lang.String r5 = (java.lang.String) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Np():java.lang.String");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Oi() {
        Integer numValueOf;
        InfiniPackLivePhotoData livePhotoData;
        if (!CreationReviewerExtKt.c(this.LIZ)) {
            return false;
        }
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (livePhotoData = infiniPackData.getLivePhotoData()) != null) {
            numValueOf = Integer.valueOf(livePhotoData.getMode());
        } else {
            numValueOf = null;
        }
        int modeValue = LivePhotoMode.LIVE.getModeValue();
        if (numValueOf == null || numValueOf.intValue() != modeValue) {
            int modeValue2 = LivePhotoMode.LOOP.getModeValue();
            if (numValueOf == null || numValueOf.intValue() != modeValue2) {
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String Oq() {
        AVPublishContentType aVPublishContentType;
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        if ((packData instanceof Collection) && packData.isEmpty()) {
            aVPublishContentType = AVPublishContentType.Video;
        } else {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (((InfiniPackData) it.next()).getMode() == InfiniPackMode.SINGLE_IMAGE) {
                    aVPublishContentType = AVPublishContentType.Image;
                    break;
                }
            }
            aVPublishContentType = AVPublishContentType.Video;
        }
        GoodsPublishModel goodsPublishModel = (GoodsPublishModel) AVPublishExtensionUtils.findModel(new PublishExtensionManager(aVPublishContentType, null).LIZIZ(), GoodsPublishModel.class);
        if (goodsPublishModel == null) {
            return null;
        }
        return goodsPublishModel.getGoodsDraftId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final String Tp() {
        String stickerType;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        while (true) {
            int iIsCrop = 0;
            if (!it.hasNext()) {
                break;
            }
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            StickerMobParams stickerMobParams = stickerItemModel.stickerMobParams;
            if (stickerMobParams != null) {
                stickerType = stickerMobParams.getStickerType();
            } else {
                stickerType = null;
            }
            if (TextUtils.equals(stickerType, "custom")) {
                StickerMobParams stickerMobParams2 = stickerItemModel.stickerMobParams;
                if (stickerMobParams2 != null) {
                    iIsCrop = stickerMobParams2.isCrop();
                }
                sb.append(iIsCrop);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String Ul() {
        Integer numValueOf;
        List<ChapterDetail> chapterDetails;
        if (getPublishModel().getChapter() == null) {
            getPublishModel().setChapter(new Chapter(new ArrayList(), null, null, null, new ArrayList()));
        }
        Chapter chapter = getPublishModel().getChapter();
        if (chapter != null && (chapterDetails = chapter.getChapterDetails()) != null) {
            numValueOf = Integer.valueOf(chapterDetails.size());
        } else {
            numValueOf = null;
        }
        return String.valueOf(numValueOf);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        r2 = r4.LIZ.getEditorData().getPackData().iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0045, code lost:
    
        if (r2.hasNext() == false) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0047, code lost:
    
        r1 = r2.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0056, code lost:
    
        if (((com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r1).getAdjustData().hasAdjust() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0058, code lost:
    
        if (r1 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        r0 = false;
     */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.aweme.creative.AdvanceEditorModel Vq() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZ
            com.ss.ugc.aweme.creative.AdvanceEditorModel r3 = r0.getAdvanceEditorModel()
            boolean r0 = r3.isAdvancedEdit()
            if (r0 != 0) goto L5a
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r2 = r0.iterator()
        L1a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditStateData r0 = r0.getEditedData()
            boolean r0 = r0.getModifyInTrim()
            if (r0 == 0) goto L1a
            if (r1 != 0) goto L5a
        L33:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r4.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.Iterator r2 = r0.iterator()
        L41:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5f
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdjustData r0 = r0.getAdjustData()
            boolean r0 = r0.hasAdjust()
            if (r0 == 0) goto L41
            if (r1 == 0) goto L5f
        L5a:
            r0 = 1
        L5b:
            r3.setAdvancedEdit(r0)
            return r3
        L5f:
            r0 = 0
            goto L5b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Vq():com.ss.ugc.aweme.creative.AdvanceEditorModel");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Wl() {
        String saveLocalCreationType;
        String saveLocalCreationType2;
        SaveLocalModel saveLocalModel = this.LIZ.getSaveLocalModel();
        InfiniPackMode mode = null;
        if (saveLocalModel != null) {
            saveLocalCreationType = saveLocalModel.getSaveLocalCreationType();
        } else {
            saveLocalCreationType = null;
        }
        if (!Intrinsics.areEqual(saveLocalCreationType, "image_collection_video")) {
            SaveLocalModel saveLocalModel2 = this.LIZ.getSaveLocalModel();
            if (saveLocalModel2 != null) {
                saveLocalCreationType2 = saveLocalModel2.getSaveLocalCreationType();
            } else {
                saveLocalCreationType2 = null;
            }
            if (!Intrinsics.areEqual(saveLocalCreationType2, UGCMonitor.TYPE_VIDEO)) {
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
                if (infiniPackData != null) {
                    mode = infiniPackData.getMode();
                }
                if (mode != InfiniPackMode.SINGLE_VIDEO) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String Xl() {
        String title;
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String genericTemplateStr;
        CKGenericTemplateModel cKGenericTemplateModel;
        InfiniEditEffectData editPageEffectData2;
        SlideGenericTemplateModel slideGenericTemplateModel2;
        Effect effect;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackDataLIZLLL = CoverExtKt.LIZLLL(creationData);
        if (infiniPackDataLIZLLL == null || (editPageEffectData2 = infiniPackDataLIZLLL.getEditPageEffectData()) == null || (slideGenericTemplateModel2 = editPageEffectData2.getSlideGenericTemplateModel()) == null || (effect = slideGenericTemplateModel2.getEffect()) == null || (genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (title = genericTemplateModel.getTitle()) == null) {
            InfiniPackData infiniPackDataLIZLLL2 = CoverExtKt.LIZLLL(creationData);
            title = "";
            if (infiniPackDataLIZLLL2 != null && (editPageEffectData = infiniPackDataLIZLLL2.getEditPageEffectData()) != null && (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) != null && (genericTemplateStr = slideGenericTemplateModel.getGenericTemplateStr()) != null && (cKGenericTemplateModel = (CKGenericTemplateModel) GsonUtil.fromJson(genericTemplateStr, CKGenericTemplateModel.class)) != null) {
                String title2 = cKGenericTemplateModel.getTitle();
                if (title2 == null) {
                    return "";
                }
                return title2;
            }
        }
        return title;
    }

    @Override // X.InterfaceC744940T3x
    public final int Xm() {
        Integer numIsPermissionRefactor;
        if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen() && this.LIZ.getPublishModel().isFromShortCutPublish() && Intrinsics.areEqual(this.LIZ.getQuickStoryModel().is24Story(), Boolean.TRUE) && (numIsPermissionRefactor = this.LIZ.getQuickStoryModel().isPermissionRefactor()) != null && numIsPermissionRefactor.intValue() == 1) {
            AwemePermissionDependScene awemePermissionDependScene = AwemePermissionDependScene.GET_BY_STORE_TYPE;
            String creationId = this.LIZ.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = C500380Jd3.LIZ();
            }
            Integer numLJFF = C748930TJg.LJFF(new C745360T5n(awemePermissionDependScene, creationId), this.LIZ.getQuickStoryModel());
            if (numLJFF != null) {
                return numLJFF.intValue();
            }
            return C0TSO.LIZ(false);
        }
        return Oo();
    }

    @Override // X.InterfaceC744940T3x
    public final String Xn() {
        List<TextExtraStruct> textExtra = this.LIZ.getPublishModel().getTextExtra();
        StringBuilder sb = new StringBuilder("");
        int size = textExtra.size();
        for (int i = 0; i < size; i++) {
            TextExtraStruct textExtraStruct = textExtra.get(i);
            String hashTagName = textExtraStruct.getHashTagName();
            if (hashTagName != null && hashTagName.length() != 0) {
                if (i == 0) {
                    sb.append(textExtraStruct.getHashTagName());
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(textExtraStruct.getHashTagName());
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC744940T3x
    public final String Yr() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            sb.append(stickerItemModel.endTime - stickerItemModel.startTime);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        return "";
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String ak() throws org.json.JSONException {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LIZ
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt.c(r0)
            r4 = 0
            if (r0 != 0) goto La
            return r4
        La:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r3 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r3
            if (r3 != 0) goto L1d
            return r4
        L1d:
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJJJLL(r3)
            if (r0 == 0) goto L4e
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJJLIIIJJI(r3)
            if (r0 != 0) goto L4e
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r5.LIZ
            boolean r0 = X.C0TMU.LIZ(r0)
            r2 = 1
            if (r0 == 0) goto L51
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r3.getEditPageEffectData()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L4f
            com.ss.android.ugc.effectmanager.effect.model.Effect r1 = r0.getEffect()
        L42:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.sticker.template.GenericTemplate
            if (r0 == 0) goto L51
            if (r1 == 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.isTemplateTypeOfGeneric(r1)
            if (r0 != r2) goto L51
        L4e:
            return r4
        L4f:
            r1 = r4
            goto L42
        L51:
            boolean r0 = r5.ho()
            if (r0 != 0) goto L4e
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "type"
            r1.put(r0, r2)
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData r0 = r3.getLivePhotoData()
            if (r0 == 0) goto L6b
            int r2 = r0.getMode()
        L6b:
            java.lang.String r0 = "mode"
            r1.put(r0, r2)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.ak():java.lang.String");
    }

    @Override // X.InterfaceC744940T3x
    public final int ao() {
        int length;
        String text;
        String strLIZIZ;
        C0TG1 c0tg1LIZIZ = C0TLH.LIZIZ(this.LIZ);
        int length2 = 0;
        if (c0tg1LIZIZ != null && (strLIZIZ = c0tg1LIZIZ.LIZIZ()) != null) {
            length = strLIZIZ.length();
        } else {
            length = 0;
        }
        List<String> listLJJJI = CreationReviewerExtKt.LJJJI(this.LIZ);
        if (listLJJJI != null) {
            Iterator<String> it = listLJJJI.iterator();
            while (it.hasNext()) {
                length += it.next().length();
            }
        }
        PublishModel publishModel = this.LIZ.getPublishModel();
        if (publishModel != null && (text = publishModel.getText()) != null) {
            length2 = text.length();
        }
        return length + length2;
    }

    @Override // X.InterfaceC744940T3x
    public final List<VideoCutInfo> cm() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((InfiniPackData) it.next()).getOriginDataList().iterator();
            while (it2.hasNext()) {
                arrayList.add(new VideoCutInfo(0L, ((InfiniClipOriginalData) it2.next()).getPlayDuration(), 0.0f, 0));
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC744940T3x
    public AudioEffectParam getVeAudioEffectParam() {
        InfiniAudioEffectData audioEffectData;
        AudioEffectParam audioEffectParam = new AudioEffectParam("", 0, 0, "", "", 0, 0, null, null, 0, "", "");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (audioEffectData = infiniPackData.getAudioEffectData()) != null) {
            String uploadId = audioEffectData.getUploadId();
            String str = "";
            if (uploadId == null) {
                uploadId = "";
            }
            audioEffectParam.setUploadId(uploadId);
            String effectPath = audioEffectData.getEffectPath();
            if (effectPath == null) {
                effectPath = "";
            }
            audioEffectParam.setEffectPath(effectPath);
            String effectTag = audioEffectData.getEffectTag();
            if (effectTag == null) {
                effectTag = "";
            }
            audioEffectParam.setEffectTag(effectTag);
            String voiceConversionAudioPath = audioEffectData.getVoiceConversionAudioPath();
            if (voiceConversionAudioPath != null) {
                str = voiceConversionAudioPath;
            }
            audioEffectParam.setVoiceConversionAudioPath(str);
        }
        return audioEffectParam;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gn() {
        boolean z;
        CommentVideoModel commentVideoModel = getCommentVideoModel();
        if (commentVideoModel != null) {
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommentUtils.isDataValid(commentVideoModel) = ");
            sb.append(CommentUtils.LIZIZ(commentVideoModel));
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("commentVideoModel != null : ");
            sb2.append(true);
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("CommentUtils.COMMENT_TYPE_VIDEO_DUET == commentVideoModel.getReplyAwemeVersion(): ");
            if (2 == commentVideoModel.getReplyAwemeVersion()) {
                z = true;
            } else {
                z = false;
            }
            sb3.append(z);
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("commentVideoModel.isVideoReply() = ");
            sb4.append(commentVideoModel.isVideoReply());
            C1G59.LIZJ(c0ghi, StringBuilderCache.release(sb4));
        }
        if (!CommentUtils.LIZIZ(commentVideoModel) && (commentVideoModel == null || 2 != commentVideoModel.getReplyAwemeVersion() || !commentVideoModel.isVideoReply())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final TranscodingModel go() {
        InfiniClipOriginalData infiniClipOriginalData;
        int originWidth;
        List<InfiniClipOriginalData> originDataList;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        Double dValueOf = null;
        if (infiniPackData != null && (originDataList = infiniPackData.getOriginDataList()) != null) {
            infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) originDataList);
        } else {
            infiniClipOriginalData = null;
        }
        TranscodingModel transcodingModel = new TranscodingModel(null, 0, 0);
        if (infiniClipOriginalData != null) {
            dValueOf = Double.valueOf(infiniClipOriginalData.getOriginBitrate());
        }
        transcodingModel.setBitrate(dValueOf);
        int originHeight = 0;
        if (infiniClipOriginalData != null) {
            originWidth = infiniClipOriginalData.getOriginWidth();
        } else {
            originWidth = 0;
        }
        transcodingModel.setOutputWidth(originWidth);
        if (infiniClipOriginalData != null) {
            originHeight = infiniClipOriginalData.getOriginHeight();
        }
        transcodingModel.setOutputHeight(originHeight);
        return transcodingModel;
    }

    @Override // X.InterfaceC744940T3x
    public final int hf() {
        InfiniSubtitlesTemplateData subtitlesTemplate;
        String currentSlotsType;
        LanguageData languageData;
        String currentLanguage;
        ArrayList<UtteranceWithWords> subtitleList;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        if (!it.hasNext() || (subtitlesTemplate = ((InfiniPackData) it.next()).getSubtitlesTemplate()) == null || (languageData = subtitlesTemplate.getLanguageData((currentSlotsType = subtitlesTemplate.getCurrentSlotsType()))) == null || (currentLanguage = languageData.getCurrentLanguage()) == null || subtitlesTemplate == null || (subtitleList = subtitlesTemplate.getSubtitleList(currentSlotsType, currentLanguage)) == null) {
            return 0;
        }
        Integer numValueOf = 0;
        Iterator<UtteranceWithWords> it2 = subtitleList.iterator();
        while (it2.hasNext()) {
            numValueOf = Integer.valueOf(numValueOf.intValue() + it2.next().getText().length());
        }
        if (numValueOf == null) {
            return 0;
        }
        return numValueOf.intValue();
    }

    @Override // X.InterfaceC744940T3x
    public final List<VideoFileInfo> ij() {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                arrayList.add(new VideoFileInfo(infiniClipOriginalData.getOriginWidth(), infiniClipOriginalData.getOriginHeight(), infiniClipOriginalData.getDuration(), -100, 0, -1, -1, -1, -100, false, 0, 0));
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ir() {
        CommentVideoModel commentVideoModel;
        MvCreateVideoData mvCreateVideoDataLJIILJJIL;
        if (!LJJIIJ()) {
            Intrinsics.checkNotNullParameter(this.LIZ, "<this>");
            if ((!C0TM2.LIZLLL(this) || Intrinsics.areEqual(getEditContextModel().getNeedShowChooseMusicScene(), Boolean.TRUE)) && !Intrinsics.areEqual(LJJIFFI().getDisableMusicModule(), Boolean.TRUE) && (((commentVideoModel = getCommentVideoModel()) == null || commentVideoModel.getType() != 5 || ((!pp() || (mvCreateVideoDataLJIILJJIL = LJIILJJIL()) == null || mvCreateVideoDataLJIILJJIL.getImageCount() != 1) && ((Om().getStaticImageVideoContext() == null && !this.LIZ.getEditorData().isOnePhoto()) || C0TM2.LIZIZ(this)))) && !C0TM2.LIZLLL(this))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // X.InterfaceC744940T3x
    public final int jj() {
        int i;
        List<StickerItemModel> list;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
            if (infoStickerModel == null || (list = infoStickerModel.stickers) == null || ((list instanceof Collection) && list.isEmpty())) {
                i = 0;
            } else {
                Iterator<T> it2 = list.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if ((!((StickerItemModel) it2.next()).isTextSticker()) && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            ?? LLI = CreationReviewerExtKt.LLI(creationData, 1);
            int i3 = LLI;
            if (CreationReviewerExtKt.LLI(creationData, 11)) {
                i3 = LLI + 1;
            }
            if (CreationReviewerExtKt.LLI(creationData, 24)) {
                i3++;
            }
            i2 += i + i3;
        }
        return i2;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ll() {
        Boolean boolValueOf;
        List<InteractStickerStruct> pluginStickerStructs;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        do {
            boolean z = false;
            if (!it.hasNext()) {
                return false;
            }
            InteractStickerData interactStickerData = ((InfiniPackData) it.next()).getStickerData().getInteractStickerData();
            if (interactStickerData != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null) {
                if (!(pluginStickerStructs instanceof Collection) || !pluginStickerStructs.isEmpty()) {
                    Iterator<T> it2 = pluginStickerStructs.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        if (((InteractStickerStruct) it2.next()).tagInteraction != null) {
                            z = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
            } else {
                boolValueOf = null;
            }
        } while (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE));
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String mf() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String propProvider = creationData.getStickerInfo().getPropProvider();
        if (propProvider == null) {
            propProvider = "";
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(CreationReviewerExtKt.LJJJJLI(creationData), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (propProvider.length() == 0) {
            return strJoinToString$default;
        }
        if (strJoinToString$default.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(propProvider);
            sb.append(',');
            sb.append(strJoinToString$default);
            return StringBuilderCache.release(sb);
        }
        return propProvider;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final String nj() {
        String stickerType;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        while (true) {
            int iIsCutout = 0;
            if (!it.hasNext()) {
                break;
            }
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            StickerMobParams stickerMobParams = stickerItemModel.stickerMobParams;
            if (stickerMobParams != null) {
                stickerType = stickerMobParams.getStickerType();
            } else {
                stickerType = null;
            }
            if (TextUtils.equals(stickerType, "custom")) {
                StickerMobParams stickerMobParams2 = stickerItemModel.stickerMobParams;
                if (stickerMobParams2 != null) {
                    iIsCutout = stickerMobParams2.isCutout();
                }
                sb.append(iIsCutout);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String ok() {
        String str;
        EditImageTemplateModel imageTemplateModel;
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
            if (editPageEffectData != null && (imageTemplateModel = editPageEffectData.getImageTemplateModel()) != null && imageTemplateModel.isRecommend()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            arrayList.add(str);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744940T3x
    public final String on() {
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            arrayList.add(((InfiniPackData) it.next()).getFrameMode());
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, "[", "]", 0, null, AFLambdaS375S0000000_18.get$arr$(70), 25, null);
        C761940Tnx c761940Tnx = C761940Tnx.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCreateScaleType ");
        sb.append(strJoinToString$default);
        sb.append(' ');
        ToolsLogUtil.i(c761940Tnx, StringBuilderCache.release(sb));
        return strJoinToString$default;
    }

    @Override // X.InterfaceC744940T3x
    public final String qk() {
        String tabType;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        String propTabType = this.LIZ.getRecordPropModel().getPropTabType();
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null) {
            tabType = editPageSlideEffectMobModel.getTabType();
        } else {
            tabType = null;
        }
        if (StringExtKt.isNotNullOrEmpty(propTabType) && StringExtKt.isNotNullOrEmpty(tabType)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(propTabType);
            sb.append(", ");
            sb.append(tabType);
            return StringBuilderCache.release(sb);
        }
        if (StringExtKt.isNotNullOrEmpty(propTabType)) {
            return propTabType;
        }
        if (!StringExtKt.isNotNullOrEmpty(tabType)) {
            return null;
        }
        return tabType;
    }

    @Override // X.InterfaceC744940T3x
    public final int ql() {
        int i;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<StickerItemModel> listP0 = CreationReviewerExtKt.p0(creationData);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listP0).iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            StickerItemModel stickerItemModel = (StickerItemModel) next;
            if (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((StickerItemModel) it2.next()).hasEditTime) {
                i++;
            }
        }
        return i;
    }

    @Override // X.InterfaceC744940T3x
    public final String qq() {
        int customCutoutModelType;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        while (it.hasNext()) {
            StickerMobParams stickerMobParams = ((StickerItemModel) it.next()).stickerMobParams;
            if (stickerMobParams != null && (customCutoutModelType = stickerMobParams.getCustomCutoutModelType()) > 0) {
                sb.append(SaliencyCutoutConfigHelper.LIZJ(customCutoutModelType));
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final int sj() {
        String shootWay;
        if (TextUtils.isEmpty(this.LIZ.getEditReportModel().getShootWay()) || (shootWay = this.LIZ.getEditReportModel().getShootWay()) == null) {
            return 0;
        }
        int iHashCode = shootWay.hashCode();
        if (iHashCode != -870003186) {
            if (iHashCode != -407293722) {
                if (iHashCode != 535669808 || !shootWay.equals("lv_sync")) {
                    return 0;
                }
                return 1775;
            }
            if (!shootWay.equals("beautyme_sync")) {
                return 0;
            }
            return 150121;
        }
        if (!shootWay.equals("retouch_sync")) {
            return 0;
        }
        return 2515;
    }

    @Override // X.InterfaceC744940T3x
    public final String wl() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (InfiniPackData infiniPackData : this.LIZ.getEditorData().getPackData()) {
            if (infiniPackData.getEraseData().isEraseUsed()) {
                if (infiniPackData.getEraseData().isManualSelectUsed()) {
                    linkedHashSet.add("manual");
                }
                if (infiniPackData.getEraseData().isAiSelectUsed()) {
                    linkedHashSet.add("auto");
                }
                if (infiniPackData.getEraseData().isMosaicUsed()) {
                    linkedHashSet.add("mosaic");
                }
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, ", ", null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744940T3x
    public final String wp() {
        InfiniEditEffectData editPageEffectData;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String templateId;
        Long type;
        MvMobModel mvMobModel;
        String provider;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData());
        if (infiniPackData == null || (editPageEffectData = infiniPackData.getEditPageEffectData()) == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || (templateId = slideGenericTemplateModel.getTemplateId()) == null || templateId.length() == 0 || !slideGenericTemplateModel.getUseGenericTemplate() || (type = slideGenericTemplateModel.getType()) == null || !GenericTemplateExtKt.LIZIZ(Integer.valueOf((int) type.longValue())) || (mvMobModel = slideGenericTemplateModel.getMvMobModel()) == null || (provider = mvMobModel.getProvider()) == null) {
            return "";
        }
        return provider;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean xm() {
        MultiEditVideoStatusRecordData multiEditVideoRecordData;
        MultiEditVideoRecordData multiEditVideoRecordData2;
        List<MultiEditVideoSegmentRecordData> list;
        if (!LJIJ() || !CreationReviewerExtKt.LLLLLL(this.LIZ) || (multiEditVideoRecordData = this.LIZ.getShootModel().getMultiEditVideoRecordData()) == null || (multiEditVideoRecordData2 = multiEditVideoRecordData.curMultiEditVideoRecordData) == null || (list = multiEditVideoRecordData2.segmentDataList) == null) {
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

    @Override // X.InterfaceC744940T3x
    public final int yp() {
        int i;
        List<StickerItemModel> list;
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        int i2 = 0;
        while (it.hasNext()) {
            InfoStickerModel infoStickerModel = ((InfiniPackData) it.next()).getStickerData().getInfoStickerModel();
            if (infoStickerModel == null || (list = infoStickerModel.stickers) == null || ((list instanceof Collection) && list.isEmpty())) {
                i = 0;
            } else {
                Iterator<T> it2 = list.iterator();
                i = 0;
                while (it2.hasNext()) {
                    if (((StickerItemModel) it2.next()).isTextSticker() && (i = i + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
            i2 += i;
        }
        return i2;
    }

    @Override // X.InterfaceC744940T3x
    public final int zo() {
        int i;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        List<StickerItemModel> listP0 = CreationReviewerExtKt.p0(creationData);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listP0).iterator();
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            StickerItemModel stickerItemModel = (StickerItemModel) next;
            if (!stickerItemModel.isTextSticker() && !stickerItemModel.isTextTemplateSticker()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((StickerItemModel) it2.next()).hasEditTime) {
                i++;
            }
        }
        return i;
    }

    @Override // X.InterfaceC744940T3x
    public final Map<String, String> Gn() {
        String bgStartColor;
        String bgEndColor;
        HashMap map = new HashMap();
        if (bq()) {
            try {
                map.put("is_lynx_card", ProfileManager.VERSION);
                map.put("lynx_card_type", ProfileManager.VERSION);
                C0TLC c0tlc = new C0TLC();
                C0TLB c0tlb = new C0TLB();
                ShareToStoryModel shareToStoryModel = this.LIZ.getShareToStoryModel();
                String str = "";
                if (shareToStoryModel == null || (bgStartColor = shareToStoryModel.getBgStartColor()) == null) {
                    bgStartColor = "";
                }
                c0tlb.LIZIZ(bgStartColor);
                ShareToStoryModel shareToStoryModel2 = this.LIZ.getShareToStoryModel();
                if (shareToStoryModel2 != null && (bgEndColor = shareToStoryModel2.getBgEndColor()) != null) {
                    str = bgEndColor;
                }
                c0tlb.LIZ(str);
                c0tlc.LIZ(c0tlb);
                map.put("lynx_params", FormatExtensionKtKt.toJSONString(c0tlc));
                map.put("share_story_ui_info", FormatExtensionKtKt.toJSONString(Ko()));
                if (CreationReviewerExtKt.LLLLLZL(this.LIZ)) {
                    map.put("is_new_share", "2");
                    String strAl = al();
                    if (strAl != null) {
                        map.put("video_id_reuse_scene", strAl);
                        return map;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.inf11", "gshsto3nearcp", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C0GHI.LIZIZ, e.toString());
            }
        }
        return map;
    }

    @Override // X.InterfaceC744940T3x
    public final GeneralPostMobData Nl() {
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        GeneralPostThemeCCGModel generalPostTemplateModel;
        InfiniPackData infiniPackData2;
        InfiniEditEffectData editPageEffectData2;
        GeneralPostThemeCCGModel generalPostTemplateModel2;
        List<CKGenericTemplateModel> data;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        GeneralPostThemeData generalPostThemeData = creationData.getGeneralPostThemeData();
        if (generalPostThemeData != null && (data = generalPostThemeData.getData()) != null && (!data.isEmpty())) {
            GeneralPostThemeData generalPostThemeData2 = creationData.getGeneralPostThemeData();
            if (generalPostThemeData2 != null) {
                return generalPostThemeData2.getMobData();
            }
            return null;
        }
        if (creationData.fromDraft() && creationData.getEditorData().getPackData().size() == 1 && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (generalPostTemplateModel = editPageEffectData.getGeneralPostTemplateModel()) != null && generalPostTemplateModel.getFromRemoteVideo() && (infiniPackData2 = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), 0)) != null && (editPageEffectData2 = infiniPackData2.getEditPageEffectData()) != null && (generalPostTemplateModel2 = editPageEffectData2.getGeneralPostTemplateModel()) != null) {
            return generalPostTemplateModel2.getMobData();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ol() {
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        androidx.core.util.Pair<String, String> pairLJLL = CreationReviewerExtKt.LJLL(creationData);
        String str = pairLJLL.first;
        String str2 = pairLJLL.second;
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                it.next();
                if (!TextUtils.isEmpty(str2)) {
                    sb.append(str2);
                }
            }
        }
        if (creationData.getCommentVideoModel() != null) {
            CommentVideoModel commentVideoModel = creationData.getCommentVideoModel();
            Intrinsics.checkNotNull(commentVideoModel);
            if (!TextUtils.isEmpty(commentVideoModel.getAwemeId())) {
                if (!TextUtils.isEmpty(sb.toString())) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append("comment_reply");
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Iterator it2 = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        StringBuilder sb2 = new StringBuilder();
        boolean z = true;
        while (it2.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it2.next();
            if (!TextUtils.isEmpty(stickerItemModel.stickerId) && stickerItemModel.type != 2) {
                if (z) {
                    z = false;
                } else {
                    sb2.append(',');
                }
                if (!TextUtils.isEmpty(stickerItemModel.tabId)) {
                    sb2.append(stickerItemModel.tabId);
                } else if (stickerItemModel.type == 10 || stickerItemModel.isFromSearch()) {
                    sb2.append("search");
                }
            }
        }
        String string2 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(string2);
        sb3.append(string);
        return StringBuilderCache.release(sb3);
    }

    @Override // X.InterfaceC744940T3x
    public final String Op() {
        Object objValueOf;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String propZipSize = creationData.getStickerInfo().getPropZipSize();
        if (propZipSize == null) {
            propZipSize = "0";
        }
        List<InfiniPackData> packData = creationData.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJIILIIL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
            if (editPageEffectData == null || (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) == null || (effect = editPageSlideEffectMobModel.getEffect()) == null) {
                objValueOf = "0";
            } else {
                objValueOf = Long.valueOf(effect.getZipSize());
            }
            arrayList2.add(objValueOf);
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        if (propZipSize.length() == 0) {
            return strJoinToString$default;
        }
        if (strJoinToString$default.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(propZipSize);
            sb.append(',');
            sb.append(strJoinToString$default);
            return StringBuilderCache.release(sb);
        }
        return propZipSize;
    }

    @Override // X.InterfaceC744940T3x
    public final String Pl() {
        String provider;
        SlideGenericTemplateModel slideGenericTemplateModel;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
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
            InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
            if (editPageEffectData != null) {
                slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel();
            } else {
                slideGenericTemplateModel = null;
            }
            arrayList2.add(slideGenericTemplateModel);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            SlideGenericTemplateModel slideGenericTemplateModel2 = (SlideGenericTemplateModel) it2.next();
            if (slideGenericTemplateModel2 != null) {
                MvMobModel mvMobModel = slideGenericTemplateModel2.getMvMobModel();
                if (mvMobModel != null && (provider = mvMobModel.getProvider()) != null) {
                    str = provider;
                }
                arrayList3.add(str);
            }
        }
        if (arrayList3.isEmpty()) {
            return "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744940T3x
    public final String Qj() {
        String fontType;
        C1371380lgL c1371380lgL;
        Effect effect;
        String effectId;
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = packData.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, CollectionsKt___CollectionsJvmKt.filterIsInstance(((InfiniPackData) it.next()).getStickerData().getStickers(), InfiniTextSticker.class));
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InfiniTextSticker infiniTextSticker = (InfiniTextSticker) it2.next();
            C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
            TextStickerParams params = infiniTextSticker.getParams();
            String str = "";
            if (params == null || (fontType = params.getFontType()) == null) {
                fontType = "";
            }
            c0t36LJIIIIZZ.getClass();
            Pair pairLJFF = C0T36.LJFF(fontType);
            if (pairLJFF != null && (c1371380lgL = (C1371380lgL) pairLJFF.getSecond()) != null && (effect = c1371380lgL.LJIILIIL) != null && (effectId = effect.getEffectId()) != null) {
                str = effectId;
            }
            arrayList2.add(str);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744940T3x
    public final String Rn() {
        SlideGenericTemplateModel slideGenericTemplateModel;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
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
            InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
            if (editPageEffectData != null) {
                slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel();
            } else {
                slideGenericTemplateModel = null;
            }
            arrayList2.add(slideGenericTemplateModel);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            SlideGenericTemplateModel slideGenericTemplateModel2 = (SlideGenericTemplateModel) it2.next();
            if (slideGenericTemplateModel2 != null) {
                String templateId = slideGenericTemplateModel2.getTemplateId();
                if (templateId != null) {
                    str = templateId;
                }
                if (!arrayList3.contains(str)) {
                    arrayList3.add(str);
                }
            }
        }
        if (arrayList3.isEmpty()) {
            return "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008f  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.ugc.aweme.ScanInteractionStruct> Si() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r2 = r9.LIZ
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r2.getEditorData()
            com.ss.android.ugc.aweme.shortvideo.infini.infini.sticker.InfiniProjectStickerData r0 = r0.getProjectStickerData()
            java.util.List r4 = r0.getAllProjectStickerStruct()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r2.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r1 = r0.iterator()
        L29:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData r0 = r0.getStickerData()
            com.ss.android.ugc.aweme.sticker.model.InteractStickerData r0 = r0.getInteractStickerData()
            if (r0 == 0) goto L45
            java.util.List r0 = r0.getPluginStickerStructs()
            if (r0 != 0) goto L49
        L45:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L49:
            kotlin.collections.CollectionsKt.addAll(r3, r0)
            goto L29
        L4d:
            java.util.List r0 = kotlin.collections.CollectionsKt.plus(r4, r3)
            java.util.Iterator r4 = r0.iterator()
        L55:
            boolean r0 = r4.hasNext()
            r1 = 1
            r8 = 0
            r7 = 0
            if (r0 == 0) goto Lf1
            java.lang.Object r3 = r4.next()
            r0 = r3
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r0
            com.ss.ugc.aweme.ScanInteractionStruct r0 = r0.scanInteraction
            if (r0 == 0) goto L55
        L69:
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r3 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r3
            if (r3 == 0) goto L6f
            com.ss.ugc.aweme.ScanInteractionStruct r7 = r3.scanInteraction
        L6f:
            java.lang.String r5 = "plant"
            java.lang.String r4 = "animal"
            if (r7 == 0) goto L97
            com.ss.ugc.aweme.ScanInteractionStruct r0 = r3.scanInteraction
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.species
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 != 0) goto L8f
            com.ss.ugc.aweme.ScanInteractionStruct r0 = r3.scanInteraction
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.species
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 == 0) goto L97
        L8f:
            com.ss.ugc.aweme.ScanInteractionStruct r0 = r3.scanInteraction
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r6.add(r0)
        L97:
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext r0 = r2.getMainBusinessContext()
            if (r0 == 0) goto Lf4
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext r2 = r2.getMainBusinessContext()
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage[] r1 = new com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage[r1]
            com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage r0 = com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage.TRACK_PAGE_EDIT
            r1[r8] = r0
            java.util.List r1 = X.C0TMS.LJIIIZ(r2, r1)
            boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r1)
            if (r0 != 0) goto Lf4
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.util.Iterator r3 = r1.iterator()
        Lb8:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lf4
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r2 = (com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct) r2
            int r1 = r2.getType()
            r0 = 21
            if (r1 != r0) goto Lb8
            com.ss.ugc.aweme.ScanInteractionStruct r0 = r2.scanInteraction
            if (r0 == 0) goto Lb8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.species
            boolean r0 = android.text.TextUtils.equals(r4, r0)
            if (r0 != 0) goto Le8
            com.ss.ugc.aweme.ScanInteractionStruct r0 = r2.scanInteraction
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.species
            boolean r0 = android.text.TextUtils.equals(r5, r0)
            if (r0 == 0) goto Lb8
        Le8:
            com.ss.ugc.aweme.ScanInteractionStruct r0 = r2.scanInteraction
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r6.add(r0)
            goto Lb8
        Lf1:
            r3 = r7
            goto L69
        Lf4:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Si():java.util.List");
    }

    @Override // X.InterfaceC744940T3x
    public final String Sn() {
        String strJoinToString$default;
        if (this.LIZ.getEditorData().getAutoEnhanceInfo().isOn()) {
            switch (this.LIZ.getEditorData().getAutoEnhanceInfo().getType()) {
                case 20001:
                case 20002:
                case 20003:
                case 20004:
                    strJoinToString$default = String.valueOf(Eq());
                    break;
                default:
                    strJoinToString$default = "20000";
                    break;
            }
        } else {
            strJoinToString$default = "0";
        }
        if (Sr()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
            while (it.hasNext()) {
                if (((InfiniPackData) it.next()).getSmartBeautyData().isColor()) {
                    linkedHashSet.add("color");
                }
            }
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        if (il()) {
            return "ai_enhance";
        }
        return strJoinToString$default;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076 A[PHI: r0
      0x0076: PHI (r0v23 java.lang.String) = (r0v22 java.lang.String), (r0v26 java.lang.String) binds: [B:25:0x0073, B:18:0x005d] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Vo() {
        /*
            r11 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r11.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r0.getEditorData()
            java.util.List r0 = r0.getPackData()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L2a
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIILIIL(r0)
            if (r0 == 0) goto L13
            r3.add(r1)
            goto L13
        L2a:
            java.util.ArrayList r4 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L39:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r2 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r2
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt.LJIIZILJ(r2)
            java.lang.String r1 = ""
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r0 = r0.getSlideGenericTemplateModel()
            if (r0 == 0) goto L5f
            java.lang.String r0 = r0.getImprPosition()
            if (r0 != 0) goto L76
        L5f:
            r4.add(r1)
            goto L39
        L63:
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r2.getEditPageEffectData()
            if (r0 == 0) goto L5f
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r0 = r0.getEditPageSlideEffectMobModel()
            if (r0 == 0) goto L5f
            java.lang.String r0 = r0.getPropImprPosition()
            if (r0 != 0) goto L76
            goto L5f
        L76:
            r1 = r0
            goto L5f
        L78:
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r11.LIZ
            com.ss.android.ugc.aweme.sticker.StickerInfo r0 = r0.getStickerInfo()
            java.lang.String r5 = r0.getImprPosition()
            if (r5 == 0) goto Lc4
            java.lang.String r0 = ","
            java.lang.String[] r6 = new java.lang.String[]{r0}
            r7 = 0
            r9 = 6
            r10 = 0
            r8 = r7
            java.util.List r0 = kotlin.text.StringsKt.split$default(r5, r6, r7, r8, r9, r10)
            if (r0 == 0) goto Lc4
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r3 = r0.iterator()
        L9d:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc9
            java.lang.Object r2 = r3.next()
            r1 = r2
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto L9d
            java.lang.String r0 = "-1"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L9d
            java.lang.String r0 = "null"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L9d
            r5.add(r2)
            goto L9d
        Lc4:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
        Lc9:
            java.util.List r0 = kotlin.collections.CollectionsKt.plus(r5, r4)
            java.lang.String r1 = ","
            r2 = 0
            r4 = 0
            r7 = 62
            r3 = r2
            r5 = r2
            r6 = r2
            r8 = r2
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Vo():java.lang.String");
    }

    @Override // X.InterfaceC744940T3x
    public final String Yo() {
        MvMobModel mvMobModel;
        String templateSubType;
        SlideGenericTemplateModel slideGenericTemplateModel;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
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
            InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
            if (editPageEffectData != null) {
                slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel();
            } else {
                slideGenericTemplateModel = null;
            }
            arrayList2.add(slideGenericTemplateModel);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            SlideGenericTemplateModel slideGenericTemplateModel2 = (SlideGenericTemplateModel) it2.next();
            if (slideGenericTemplateModel2 != null && (mvMobModel = slideGenericTemplateModel2.getMvMobModel()) != null && (templateSubType = mvMobModel.getTemplateSubType()) != null) {
                linkedHashSet.addAll(StringsKt__StringsKt.split$default((CharSequence) templateSubType, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null));
            }
        }
        if (linkedHashSet.isEmpty()) {
            return "";
        }
        return CollectionsKt___CollectionsKt.joinToString$default(linkedHashSet, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Yp() {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r1 = r9.LIZ
            java.lang.String r8 = ""
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r6 = 0
            r5 = 1
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9d
            r4.<init>()     // Catch: java.lang.Throwable -> L9d
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData r0 = r1.getEditorData()     // Catch: java.lang.Throwable -> L9d
            java.util.List r0 = r0.getPackData()     // Catch: java.lang.Throwable -> L9d
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)     // Catch: java.lang.Throwable -> L9d
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData r0 = (com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData) r0     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData r0 = r0.getEditPageEffectData()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel r7 = r0.getSlideGenericTemplateModel()     // Catch: java.lang.Throwable -> L9d
            if (r7 == 0) goto L8f
            java.lang.String r0 = r7.getTemplateId()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L3a
            int r0 = r0.length()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L3a
            r0 = 0
            goto L3b
        L3a:
            r0 = 1
        L3b:
            if (r0 != 0) goto L8f
            boolean r0 = r7.getUseGenericTemplate()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L8f
            java.lang.Long r0 = r7.getType()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L5a
            long r1 = r0.longValue()     // Catch: java.lang.Throwable -> L9d
            int r0 = (int) r1     // Catch: java.lang.Throwable -> L9d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L9d
            boolean r0 = com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt.LIZIZ(r0)     // Catch: java.lang.Throwable -> L9d
            if (r0 != r5) goto L5a
            r0 = 1
            goto L5b
        L5a:
            r0 = 0
        L5b:
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.shortvideo.editmodel.MvMobModel r0 = r7.getMvMobModel()     // Catch: java.lang.Throwable -> L9d
            if (r0 == 0) goto L8f
            java.lang.String r3 = r0.getProvider()     // Catch: java.lang.Throwable -> L9d
            if (r3 == 0) goto L8f
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L9d
            if (r0 <= 0) goto L71
            r0 = 1
            goto L72
        L71:
            r0 = 0
        L72:
            if (r0 != 0) goto L75
            r3 = r6
        L75:
            if (r3 == 0) goto L8f
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L9d
            r2.<init>()     // Catch: java.lang.Throwable -> L9d
            java.lang.String r1 = "provider"
            int r0 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L9d
            org.json.JSONObject r1 = r2.put(r1, r0)     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = r7.getTemplateId()     // Catch: java.lang.Throwable -> L9d
            r4.put(r0, r1)     // Catch: java.lang.Throwable -> L9d
            r0 = 1
            goto L90
        L8f:
            r0 = 0
        L90:
            if (r0 == 0) goto L93
            goto L95
        L93:
            r1 = r8
            goto L99
        L95:
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r4)     // Catch: java.lang.Throwable -> L9d
        L99:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L9d
            goto Lb0
        L9d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.inf.cre1"
            java.lang.String r2 = "gtempro8"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        Lb0:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r1)
            if (r0 == 0) goto Lcb
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto Lbd
            r6 = r1
        Lbd:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto Lcb
            int r0 = r6.length()
            if (r0 > 0) goto Lc8
            r5 = 0
        Lc8:
            if (r5 == 0) goto Lcb
            return r6
        Lcb:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Yp():java.lang.String");
    }

    @Override // X.InterfaceC744940T3x
    public final boolean bq() {
        boolean zAreEqual;
        boolean z;
        boolean z2;
        boolean z3;
        ShareToStoryModel shareToStoryModel;
        Boolean boolIsShareOriginVideo;
        ShareToStoryModel shareToStoryModel2;
        String originAwemeId;
        List<String> listEi = Ei();
        C0TG1 c0tg1LIZIZ = C0TLH.LIZIZ(this.LIZ);
        String strLIZIZ = null;
        if (c0tg1LIZIZ != null) {
            strLIZIZ = c0tg1LIZIZ.LIZIZ();
        }
        ShareToStoryModel shareToStoryModel3 = this.LIZ.getShareToStoryModel();
        if (shareToStoryModel3 != null) {
            zAreEqual = Intrinsics.areEqual(shareToStoryModel3.isQuickShareToStoryPublish(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual && (shareToStoryModel = this.LIZ.getShareToStoryModel()) != null && (boolIsShareOriginVideo = shareToStoryModel.isShareOriginVideo()) != null && boolIsShareOriginVideo.booleanValue() && (shareToStoryModel2 = this.LIZ.getShareToStoryModel()) != null && (originAwemeId = shareToStoryModel2.getOriginAwemeId()) != null && !StringsKt__StringsKt.isBlank(originAwemeId) && !Vr()) {
            z = true;
        } else {
            z = false;
        }
        if ((listEi == null || ((ArrayList) listEi).isEmpty()) && ((strLIZIZ == null || StringsKt__StringsKt.isBlank(strLIZIZ)) && ToolsExternalBusinessServiceImpl.LJJJJZI().LJJJJZ())) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!C01BB.LIZ() && !ABManager.getInstance().getBooleanValue(true, "creation_share_story_in_new_arch_v2_support_postscript", 31744, false)) {
            z3 = false;
        } else {
            z3 = true;
        }
        if (!z) {
            return false;
        }
        if (!z2 && !z3) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String getStickerType() {
        String stickerType;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        List<StickerItemModel> listP0 = CreationReviewerExtKt.p0(creationData);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) listP0).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((StickerItemModel) next).type != 2) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            String str = "";
            if (!it2.hasNext()) {
                break;
            }
            StickerMobParams stickerMobParams = ((StickerItemModel) it2.next()).stickerMobParams;
            if (stickerMobParams != null && (stickerType = stickerMobParams.getStickerType()) != null) {
                str = stickerType;
            }
            sb.append(str);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (CreationReviewerExtKt.LLI(creationData, 1)) {
            sb.append("vote");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (CreationReviewerExtKt.LLI(creationData, 11)) {
            sb.append("live");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (CreationReviewerExtKt.LLI(creationData, 24)) {
            sb.append("flash_mob");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    @Override // X.InterfaceC744940T3x
    public final String gj() {
        String str;
        FlashMobInfoStruct flashMobInfoStruct;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        while (true) {
            str = null;
            Object objFromJson = null;
            str = null;
            if (!it.hasNext()) {
                break;
            }
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            if (stickerItemModel != null && (stickerItemModel.isTextSticker() || stickerItemModel.isTextTemplateSticker())) {
                try {
                    objFromJson = CukaieManifest.LJ().fromJson(stickerItemModel.extra, SimpleTextStickerData.class);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.inf.cre1", "reateseltabli", "java/lang/Throwable", ProfileManager.VERSION);
                }
                SimpleTextStickerData simpleTextStickerData = (SimpleTextStickerData) objFromJson;
                if (simpleTextStickerData != null && simpleTextStickerData.getHasReadTextAudio()) {
                    sb.append(simpleTextStickerData.getSelectTabName());
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (CreationReviewerExtKt.LL(creationData)) {
            InteractStickerStruct flashMobStickerStruct = creationData.getEditorData().getProjectStickerData().getFlashMobStickerStruct();
            if (flashMobStickerStruct != null && (flashMobInfoStruct = flashMobStickerStruct.flashMobInfo) != null) {
                str = flashMobInfoStruct.selectTabName;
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

    @Override // X.InterfaceC744940T3x
    public final String hj() {
        String customStickerEntrance;
        String tabName;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        StringBuilder sb = new StringBuilder();
        Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData)).iterator();
        while (true) {
            String str = "";
            if (!it.hasNext()) {
                break;
            }
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            StickerMobParams stickerMobParams = stickerItemModel.stickerMobParams;
            if (stickerMobParams != null) {
                customStickerEntrance = stickerMobParams.getCustomStickerEntrance();
            } else {
                customStickerEntrance = null;
            }
            if (!TextUtils.equals(customStickerEntrance, "sidebar") && stickerItemModel.type != 2) {
                StickerMobParams stickerMobParams2 = stickerItemModel.stickerMobParams;
                if (stickerMobParams2 != null && (tabName = stickerMobParams2.getTabName()) != null) {
                    str = tabName;
                }
                sb.append(str);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        if (CreationReviewerExtKt.LLI(creationData, 1)) {
            sb.append("热门");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (CreationReviewerExtKt.LLI(creationData, 11)) {
            sb.append("热门");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (CreationReviewerExtKt.LLI(creationData, 24)) {
            sb.append("热门");
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sb.length() <= 0) {
            return "";
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkNotNull(strSubstring);
        return strSubstring;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hm() {
        ArrayList<TimeSpeedModelExtension> arrayList;
        SlideGenericTemplateModel slideGenericTemplateModel;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        Effect effect;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn = Jn();
        ArrayList<TimeSpeedModelExtension> arrayListLJLLL = null;
        if (multiEditVideoStatusRecordDataJn != null) {
            arrayList = multiEditVideoStatusRecordDataJn.editSegments;
        } else {
            arrayList = null;
        }
        if (Lists.notEmpty(arrayList)) {
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataJn2 = Jn();
            if (multiEditVideoStatusRecordDataJn2 != null) {
                arrayListLJLLL = multiEditVideoStatusRecordDataJn2.editSegments;
            }
        } else {
            arrayListLJLLL = ShortVideoContext.LJLLL(this.LIZ.getShootModel().getDraftShootModel().getVideoSegmentsdesc());
        }
        if (arrayListLJLLL != null) {
            Iterator<TimeSpeedModelExtension> it = arrayListLJLLL.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                if (it.next().isBusiSticker()) {
                    return true;
                }
            }
        }
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        if ((packData instanceof Collection) && packData.isEmpty()) {
            return false;
        }
        for (InfiniPackData infiniPackData : packData) {
            InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
            if (editPageEffectData != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (effect = editPageSlideEffectMobModel.getEffect()) != null && effect.isBusiness()) {
                return true;
            }
            InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
            if (editPageEffectData2 != null && (slideGenericTemplateModel = editPageEffectData2.getSlideGenericTemplateModel()) != null && slideGenericTemplateModel.isBusiness()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int hq() {
        Boolean boolIsUseAdvancedEditAudio;
        NLEResType nLEResTypeLJIIIIZZ;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null) {
            boolIsUseAdvancedEditAudio = infiniPackData.isUseAdvancedEditAudio();
        } else {
            boolIsUseAdvancedEditAudio = null;
        }
        int i = 0;
        if (Intrinsics.areEqual(boolIsUseAdvancedEditAudio, Boolean.TRUE)) {
            NLEModel nLEModelLJJJJIZL = NLEModel.LJJJJIZL(this.LIZ.getAdvanceEditorModel().getAdvanceMusicTrackJson());
            if (nLEModelLJJJJIZL != null) {
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJJJJIZL.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it2.hasNext()) {
                        NLEResourceNode resource = it2.next().LJJLIIIJILLIZJL().getResource();
                        if (resource != null) {
                            nLEResTypeLJIIIIZZ = resource.LJIIIIZZ();
                        } else {
                            nLEResTypeLJIIIIZZ = null;
                        }
                        if (nLEResTypeLJIIIIZZ != NLEResType.SOUND) {
                            i++;
                        }
                    }
                }
            }
            if (this.LIZ.getAdvanceEditorModel().getAdvanceMusicTrackJson() == null && this.LIZ.getEditorData().getAudioData().getMusic() != null) {
                return i + 1;
            }
            return i;
        }
        if (Intrinsics.areEqual(boolIsUseAdvancedEditAudio, Boolean.FALSE)) {
            if (this.LIZ.getEditorData().getAudioData().getMusic() == null) {
                return 0;
            }
            return 1;
        }
        if (boolIsUseAdvancedEditAudio == null) {
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.InterfaceC744940T3x
    public final String mm() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.LIZ.getEditReportModel().getActivityExtraJson())) {
                String activityExtraJson = this.LIZ.getEditReportModel().getActivityExtraJson();
                Intrinsics.checkNotNull(activityExtraJson);
                jSONObject = new JSONObject(activityExtraJson);
            }
            InterfaceC497690JWy interfaceC497690JWy = C2317371Fga.LJIJI;
            if (interfaceC497690JWy != null) {
                jSONObject.put("e_activity_user", interfaceC497690JWy.isEActivityUser());
            }
            C1G59.LIZJ(C740490SuS.LIZIZ, "CQCQ activity_extra_json: " + jSONObject);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.inf11", "ass2acexj", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LIZJ(C740490SuS.LIZIZ, "CQCQ activity_extra_json: " + Log.getStackTraceString(e));
            EditReportModel editReportModel = this.LIZ.getEditReportModel();
            Intrinsics.checkNotNull(editReportModel);
            String activityExtraJson2 = editReportModel.getActivityExtraJson();
            if (activityExtraJson2 == null) {
                activityExtraJson2 = "";
            }
            if (!TextUtils.isEmpty(activityExtraJson2)) {
                EditReportModel editReportModel2 = this.LIZ.getEditReportModel();
                Intrinsics.checkNotNull(editReportModel2);
                String activityExtraJson3 = editReportModel2.getActivityExtraJson();
                if (activityExtraJson3 != null) {
                    return activityExtraJson3;
                }
            }
            return "";
        }
    }

    @Override // X.InterfaceC744940T3x
    public final int ms() {
        Boolean boolIsUseAdvancedEditAudio;
        NLEResType nLEResTypeLJIIIIZZ;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null) {
            boolIsUseAdvancedEditAudio = infiniPackData.isUseAdvancedEditAudio();
        } else {
            boolIsUseAdvancedEditAudio = null;
        }
        int i = 0;
        if (Intrinsics.areEqual(boolIsUseAdvancedEditAudio, Boolean.TRUE)) {
            NLEModel nLEModelLJJJJIZL = NLEModel.LJJJJIZL(this.LIZ.getAdvanceEditorModel().getAdvanceMusicTrackJson());
            if (nLEModelLJJJJIZL != null) {
                ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModelLJJJJIZL.LJJLIIIJL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                    Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it2.hasNext()) {
                        NLEResourceNode resource = it2.next().LJJLIIIJILLIZJL().getResource();
                        if (resource != null) {
                            nLEResTypeLJIIIIZZ = resource.LJIIIIZZ();
                        } else {
                            nLEResTypeLJIIIIZZ = null;
                        }
                        if (nLEResTypeLJIIIIZZ == NLEResType.SOUND) {
                            i++;
                        }
                    }
                }
            }
        } else if (!Intrinsics.areEqual(boolIsUseAdvancedEditAudio, Boolean.FALSE) && boolIsUseAdvancedEditAudio != null) {
            throw new NoWhenBranchMatchedException();
        }
        return i;
    }

    @Override // X.InterfaceC744940T3x
    public final String pr() {
        ArrayList arrayList;
        boolean z;
        String str;
        List<RecordSegmentStickerModel> segmentStickerModels;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        RecordStickerModel recordStickerModel = creationData.getRecordPropModel().getRecordStickerModel();
        Object obj = null;
        if (recordStickerModel != null && (segmentStickerModels = recordStickerModel.getSegmentStickerModels()) != null) {
            arrayList = new ArrayList();
            Iterator<T> it = segmentStickerModels.iterator();
            while (it.hasNext()) {
                String stickerType = ((RecordSegmentStickerModel) it.next()).getStickerType();
                if (stickerType != null) {
                    arrayList.add(stickerType);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && (!arrayList.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "normal_prop";
        if (!z) {
            str = "";
        } else {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                if (Intrinsics.areEqual(next, "music_prop")) {
                    obj = next;
                    break;
                }
            }
            str = (String) obj;
            if (str == null) {
                str = "normal_prop";
            }
        }
        if (CreationReviewerExtKt.LJJJJJL(creationData).length() <= 0) {
            str2 = "";
        } else if (CreationReviewerExtKt.LJZI(creationData)) {
            str2 = "music_prop";
        }
        if (str.length() == 0) {
            return str2;
        }
        if (str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(',');
            sb.append(str2);
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final UploadNewMomentInfo sm() {
        String draftDirFilePath;
        String strLIZ;
        DescriptionData data;
        MomentInfo momentInfo;
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LLLF(creationData)) {
            return new UploadNewMomentInfo(0);
        }
        UploadNewMomentInfo uploadNewMomentInfo = new UploadNewMomentInfo(0);
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                if (C535220Ks9.LIZ[infiniClipOriginalData.getType().ordinal()] == 2 && (draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath()) != null && !StringsKt__StringsKt.isBlank(draftDirFilePath) && (strLIZ = FileMetaInfoQueryManager.LIZ(draftDirFilePath, "UserComment")) != null) {
                    try {
                        DescriptionDataWrapper descriptionDataWrapper = (DescriptionDataWrapper) C2325508x8.LIZ(strLIZ, DescriptionDataWrapper.class);
                        if (descriptionDataWrapper != null && (data = descriptionDataWrapper.getData()) != null && (momentInfo = data.getMomentInfo()) != null) {
                            uploadNewMomentInfo.LJ(uploadNewMomentInfo.LIZ() + 1);
                            String filterInfo = momentInfo.getFilterInfo();
                            if (filterInfo != null && filterInfo.length() > 0) {
                                uploadNewMomentInfo.LIZIZ().add(filterInfo);
                            }
                            String frameInfo = momentInfo.getFrameInfo();
                            if (frameInfo != null && frameInfo.length() > 0) {
                                uploadNewMomentInfo.LIZJ().add(frameInfo);
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.upl2", "gimdes3dwra1", "java/lang/Exception", ProfileManager.VERSION);
                        C1G59.LJI(C0GHI.LIZIZ, O.C("UploadInfoHelper getImageDescriptionDataWrapper parse userComment error: ", draftDirFilePath));
                    }
                }
            }
        }
        return uploadNewMomentInfo;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String yj() {
        /*
            r13 = this;
            com.ss.android.ugc.aweme.shortvideo.infini.CreationData r0 = r13.LIZ
            com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel r0 = r0.getShootModel()
            com.ss.ugc.aweme.creative.ShootModel r0 = r0.getDraftShootModel()
            java.lang.String r7 = r0.getVideoSpeed()
            if (r7 != 0) goto L12
            r0 = 0
            return r0
        L12:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.lang.String r6 = ","
            java.lang.String[] r8 = new java.lang.String[]{r6}
            r9 = 0
            r11 = 6
            r12 = 0
            r10 = r9
            java.util.List r2 = kotlin.text.StringsKt.split$default(r7, r8, r9, r10, r11, r12)
            r3 = 0
            java.lang.String[] r0 = new java.lang.String[r9]
            java.lang.Object[] r4 = r2.toArray(r0)
            java.lang.String[] r4 = (java.lang.String[]) r4
            int r2 = r4.length
        L2f:
            if (r3 >= r2) goto L78
            r5 = r4[r3]
            int r0 = r5.hashCode()
            switch(r0) {
                case 49: goto L6d;
                case 50: goto L62;
                case 51: goto L57;
                case 52: goto L4c;
                case 53: goto L41;
                default: goto L3a;
            }
        L3a:
            r0 = r7
        L3b:
            r1.add(r0)
            int r3 = r3 + 1
            goto L2f
        L41:
            java.lang.String r0 = "5"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3a
            java.lang.String r0 = "3.0"
            goto L3b
        L4c:
            java.lang.String r0 = "4"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3a
            java.lang.String r0 = "2.0"
            goto L3b
        L57:
            java.lang.String r0 = "3"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3a
            java.lang.String r0 = "1.0"
            goto L3b
        L62:
            java.lang.String r0 = "2"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3a
            java.lang.String r0 = "0.5"
            goto L3b
        L6d:
            java.lang.String r0 = "1"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L3a
            java.lang.String r0 = "0.33"
            goto L3b
        L78:
            com.google.common.base.Joiner r0 = com.google.common.base.Joiner.on(r6)
            java.lang.String r0 = r0.join(r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.yj():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x012e  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Cn() {
        /*
            Method dump skipped, instructions count: 326
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Cn():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d9 A[Catch: all -> 0x015b, TryCatch #0 {all -> 0x015b, blocks: (B:9:0x0048, B:13:0x0059, B:18:0x0064, B:20:0x006e, B:21:0x0074, B:23:0x007a, B:25:0x0082, B:26:0x0085, B:28:0x0089, B:33:0x0094, B:35:0x009c, B:41:0x00a9, B:46:0x00b4, B:49:0x00ce, B:51:0x00d9, B:53:0x00e2, B:55:0x00f0, B:56:0x00f5, B:58:0x00fb, B:60:0x0103, B:61:0x0106, B:63:0x010a, B:68:0x0115, B:70:0x011d, B:76:0x012a, B:81:0x0135, B:86:0x0153, B:87:0x0157), top: B:103:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0151  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Gq() {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider.Gq():java.lang.String");
    }

    @Override // X.InterfaceC744940T3x
    public final String Ll() {
        String templateId;
        String strLJJLIIIJ;
        String templateId2;
        String shootWay;
        String strLIZ;
        SlideGenericTemplateModel slideGenericTemplateModel;
        String shootWay2;
        CreationData creationData = this.LIZ;
        boolean z = true;
        boolean z2 = false;
        if (CreationReviewerExtKt.LLZLI(creationData, CreationReviewerExtKt.LJJJJJL(creationData))) {
            EditInsertPropParam editInsertPropParam = creationData.getRecordPropModel().getEditInsertPropParam();
            if (editInsertPropParam != null) {
                if (editInsertPropParam.getPropId().length() <= 0 || !Intrinsics.areEqual(editInsertPropParam.getPropId(), CreationReviewerExtKt.LJJJJJL(creationData))) {
                    z = false;
                }
                z2 = z;
            }
            EditReportModel editReportModel = creationData.getEditReportModel();
            if (editReportModel == null || (shootWay2 = editReportModel.getShootWay()) == null) {
                shootWay2 = " ";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("编辑页_");
            sb.append(shootWay2);
            String strRelease = StringBuilderCache.release(sb);
            if (TextUtils.equals(shootWay2, "direct_shoot") && !TextUtils.isEmpty(Le())) {
                strRelease = "编辑页_prop_plus_icon";
            }
            if (!z2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("_user_select");
                return StringBuilderCache.release(sb2);
            }
            return strRelease;
        }
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJIILIIL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            templateId = null;
            StickerInfo stickerInfo = null;
            if (!it.hasNext()) {
                break;
            }
            InfiniPackData infiniPackData = (InfiniPackData) it.next();
            if (InfiniPackDataReviewerExtKt.LJIIZILJ(infiniPackData)) {
                InfiniEditEffectData editPageEffectData = infiniPackData.getEditPageEffectData();
                if (editPageEffectData == null || (slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel()) == null || (strLIZ = slideGenericTemplateModel.getPropSelectedFrom()) == null) {
                    strLIZ = "编辑页_prop_panel_generic_template";
                }
            } else {
                InfiniEditEffectData editPageEffectData2 = infiniPackData.getEditPageEffectData();
                if (editPageEffectData2 != null) {
                    stickerInfo = editPageEffectData2.getStickerInfo();
                }
                strLIZ = C0RJO.LIZ(stickerInfo);
            }
            arrayList2.add(strLIZ);
        }
        String propSelectFrom = this.LIZ.getPropSelectFrom();
        Intrinsics.checkNotNullExpressionValue(propSelectFrom, "getPropSelectFrom(...)");
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) propSelectFrom, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : listSplit$default) {
            String str = (String) obj2;
            if (str != null && !StringsKt__StringsKt.isBlank(str) && !Intrinsics.areEqual(str, "0")) {
                arrayList3.add(obj2);
            }
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList2);
        if ((listPlus == null || listPlus.isEmpty()) && (strLJJLIIIJ = CreationReviewerExtKt.LJJLIIIJ(this.LIZ)) != null && !StringsKt__StringsKt.isBlank(strLJJLIIIJ)) {
            SlideGenericTemplateModel slideGenericTemplateModelCj = cj();
            if (slideGenericTemplateModelCj != null) {
                templateId2 = slideGenericTemplateModelCj.getTemplateId();
            } else {
                templateId2 = null;
            }
            if (!Intrinsics.areEqual(templateId2, CreationReviewerExtKt.LJJLIIIJ(this.LIZ))) {
                SlideImageTemplateModel slideImageTemplateModelCr = cr();
                if (slideImageTemplateModelCr != null) {
                    templateId = slideImageTemplateModelCr.getTemplateId();
                }
                if (Intrinsics.areEqual(templateId, CreationReviewerExtKt.LJJLIIIJ(this.LIZ))) {
                    return "inspiration_tab";
                }
            } else {
                return "inspiration_tab";
            }
        }
        EditReportModel editReportModel2 = getEditReportModel();
        if (editReportModel2 != null && (shootWay = editReportModel2.getShootWay()) != null && Intrinsics.areEqual(shootWay, "shoot_button")) {
            return shootWay;
        }
        return CollectionsKt___CollectionsKt.joinToString$default(listPlus, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744940T3x
    public final String Mj() {
        LivePhotoDraftModel livePhotoModel;
        LivePhotoMode livePhotoModeLIZLLL;
        String desc;
        String albumLiveStatus;
        String desc2;
        Object next;
        InfiniPackLivePhotoData livePhotoData;
        LivePhotoMode livePhotoModeLIZLLL2;
        if (!((Boolean) LivePhotoStatisticFix.LIZ.getValue()).booleanValue()) {
            Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InfiniPackData infiniPackData = (InfiniPackData) next;
            if (infiniPackData == null || (livePhotoData = infiniPackData.getLivePhotoData()) == null || (livePhotoModeLIZLLL2 = C0TWZ.LIZLLL(livePhotoData.getMode())) == null) {
                return null;
            }
            return livePhotoModeLIZLLL2.getDesc();
        }
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        String strSubstring = "";
        while (it2.hasNext()) {
            InfiniPackLivePhotoData livePhotoData2 = ((InfiniPackData) it2.next()).getLivePhotoData();
            Intrinsics.checkNotNull(livePhotoData2);
            LivePhotoMode livePhotoModeLIZLLL3 = C0TWZ.LIZLLL(livePhotoData2.getMode());
            if (livePhotoModeLIZLLL3 != null && (desc2 = livePhotoModeLIZLLL3.getDesc()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strSubstring);
                sb.append(desc2);
                sb.append(',');
                strSubstring = StringBuilderCache.release(sb);
            }
        }
        if (strSubstring.length() > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        if (strSubstring.length() == 0 && (albumLiveStatus = this.LIZ.getAlbumLiveStatus()) != null) {
            strSubstring = albumLiveStatus;
        }
        if (strSubstring.length() == 0 && C0TWZ.LIZJ(this.LIZ.getLivePhotoModel()) && (livePhotoModel = this.LIZ.getLivePhotoModel()) != null && (livePhotoModeLIZLLL = C0TWZ.LIZLLL(livePhotoModel.getMode())) != null && (desc = livePhotoModeLIZLLL.getDesc()) != null) {
            return desc;
        }
        return strSubstring;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [X.0TLr, java.lang.Object] */
    @Override // X.InterfaceC744940T3x
    public final String cl() {
        Object objCreateFailure;
        boolean zBooleanValue;
        boolean z;
        Object next;
        Pair<Double, Double> latlngPlain;
        boolean z2;
        boolean z3;
        boolean z4;
        if (!((Boolean) UploadSourceLatlngs.LIZ.getValue()).booleanValue()) {
            return null;
        }
        boolean zIsExifPermissionSwitchOn = SettingServiceImpl.LIZ().isExifPermissionSwitchOn();
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                if (ContextCompat.checkSelfPermission(C2317371Fga.LIZ, "android.permission.ACCESS_MEDIA_LOCATION") == 0) {
                    z = true;
                } else {
                    z = false;
                }
                objCreateFailure = Boolean.valueOf(z);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mob.dat4.pro4.inf11", "mediaLatlngs", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        } else {
            zBooleanValue = true;
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        C1G59.LJIILIIL(c0ghi, "isAllowReadExifGps=" + zIsExifPermissionSwitchOn + ", hasMediaLocationPermission=" + zBooleanValue);
        if (zIsExifPermissionSwitchOn && zBooleanValue) {
            C1G59.LJIILIIL(c0ghi, "imageMode=" + this.LIZ.getEditorData().isImageMode() + ", isSlides=" + this.LIZ.getEditorData().isSlides());
            if (!this.LIZ.getEditorData().isImageMode() && !this.LIZ.getEditorData().isSlides()) {
                C1G59.LJIILIIL(c0ghi, "mediaLatlngs not match condition");
            } else {
                ArrayList arrayList = new ArrayList();
                List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
                for (InfiniPackData infiniPackData : packData) {
                    Iterator<T> it = infiniPackData.getOriginDataList().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) next;
                            C1G59.LJIILIIL(C0GHI.LIZIZ, "latlngPlain=" + infiniClipOriginalData.getLatlngPlain() + ", latlng=" + infiniClipOriginalData.getLatlng());
                            if (infiniClipOriginalData.getLatlngPlain() != null) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    InfiniClipOriginalData infiniClipOriginalData2 = (InfiniClipOriginalData) next;
                    if (infiniClipOriginalData2 != null) {
                        latlngPlain = infiniClipOriginalData2.getLatlngPlain();
                    } else {
                        latlngPlain = null;
                    }
                    if (latlngPlain != null && arrayList.size() < SettingsManager.getInstance().getIntValue("studio_image_gps_list_max_count", 10)) {
                        ?? r5 = new Object() { // from class: X.0TLr

                            @SerializedName("uri")
                            public String LIZ;

                            @SerializedName("video_id")
                            public String LIZIZ;

                            @SerializedName("lat")
                            public String LIZJ;

                            @SerializedName("lon")
                            public String LIZLLL;

                            public final void LIZ(String str) {
                                this.LIZJ = str;
                            }

                            public final void LIZIZ(String str) {
                                this.LIZLLL = str;
                            }

                            public final void LIZJ(String str) {
                                this.LIZ = str;
                            }

                            public final void LIZLLL(String str) {
                                this.LIZIZ = str;
                            }
                        };
                        String uploadTosKey = infiniPackData.getSyntheticData().getImageUploadData().getUploadTosKey();
                        if (uploadTosKey.length() > 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!Boolean.valueOf(z2).booleanValue()) {
                            uploadTosKey = null;
                        }
                        r5.LIZJ(uploadTosKey);
                        String videoId = infiniPackData.getSyntheticData().getVideoUploadData().getVideoId();
                        if (videoId.length() > 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!Boolean.valueOf(z3).booleanValue()) {
                            videoId = null;
                        }
                        r5.LIZLLL(videoId);
                        r5.LIZ(String.valueOf(latlngPlain.getFirst().doubleValue()));
                        r5.LIZIZ(String.valueOf(latlngPlain.getSecond().doubleValue()));
                        arrayList.add(r5);
                    }
                    arrayList2.add(Unit.INSTANCE);
                }
                if (!arrayList.isEmpty()) {
                    return FormatExtensionKtKt.toJSONString(arrayList);
                }
            }
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Cj(boolean z) {
        return CreationReviewerExtKt.LJJZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void Am(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        PublicationExamineMob.LIZ(eventMapBuilder, this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void Ck(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0TRM.LIZLLL(eventMapBuilder, Jn());
    }

    @Override // X.InterfaceC744940T3x
    public final Pair<String, List<TextExtraStruct>> Gk(InterfaceC744940T3x args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Pattern pattern = C0TJP.LIZ;
        return C0TJP.LJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void Ml(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        C0TGC.LIZLLL(this.LIZ, fieldmap);
    }

    @Override // X.InterfaceC744940T3x
    public final void Pk(PublishPitayaResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.getPublishMobData().setPublishPitayaResult(result);
    }

    @Override // X.InterfaceC744940T3x
    public final void Ql(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        PublicationExamineController.LJIIJJI(this.LIZ, fieldmap);
    }

    @Override // X.InterfaceC744940T3x
    public final void So(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        C0TGC.LIZJ(this.LIZ, fieldmap);
    }

    @Override // X.InterfaceC744940T3x
    public final List Xi(InteractTrackPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return C0TMS.LJIIJ(this.LIZ, InteractTrackPage.TRACK_PAGE_EDIT);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yl(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return CreationReviewerExtKt.LLZLI(this.LIZ, effectId);
    }

    @Override // X.InterfaceC744940T3x
    public final void Hm(AVMusic aVMusic) {
        this.LIZ.getEditorData().getAudioData().setMusic(aVMusic, new AbstractC722690SGi() { // from class: X.0SGk
        }, null);
    }

    @Override // X.InterfaceC744940T3x
    public final void LIZIZ(float f) {
        this.LIZ.getEditorData().getAudioData().getMusicModel().setVoiceVolume(f);
    }

    @Override // X.InterfaceC744940T3x
    public final void LIZJ(float f) {
        this.LIZ.getEditorData().getAudioData().getMusicModel().setMusicVolume(f);
    }

    @Override // X.InterfaceC744940T3x
    public final Collection<InteractStickerStruct> Lk(InteractTrackPage vararg) {
        Intrinsics.checkNotNullParameter(vararg, "vararg");
        return C0TMS.LJIIIIZZ(this.LIZ, InteractTrackPage.TRACK_PAGE_EDIT);
    }

    @Override // X.InterfaceC744940T3x
    public void Ni(Map<String, Object> map) {
        InfiniPackSyntheticData syntheticData;
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZ.getEditorData().getPackData());
        if (infiniPackData != null && (syntheticData = infiniPackData.getSyntheticData()) != null) {
            syntheticData.setMetadataMap(map);
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void dk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        MobUtilsKt.LJJIJL(eventMapBuilder, editReportModel, CreationReviewerExtKt.LJJIL(this.LIZ));
    }

    @Override // X.InterfaceC744940T3x
    public final void mk(JSONArray stickerTextArray) {
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
        C2268221DjV.LIZ().LJIIZILJ().LJJIJL(this.LIZ, stickerTextArray);
    }

    @Override // X.InterfaceC744940T3x
    public final void nk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        MobUtilsKt.LJIIJJI(this.LIZ.getEditContextModel().getLastGroupId(), eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void wm(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C755990TeM.LIZJ(this.LIZ.getMainBusinessContext(), this.LIZ.getEditorData().getPackData(), eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void Wk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        String shootEnterFrom = this.LIZ.getEditReportModel().getShootEnterFrom();
        boolean zIsFromCrash = this.LIZ.isFromCrash();
        String restoreCrashSource = this.LIZ.getEditReportModel().getRestoreCrashSource();
        C0T70.LIZ(1, eventMapBuilder, "is_restore_crash", zIsFromCrash);
        eventMapBuilder.appendParamIfNotNull("restore_crash_source", restoreCrashSource);
        eventMapBuilder.appendParam("shoot_enter_from", shootEnterFrom);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final void Zq(LinkedHashMap<String, String> fieldmap) {
        AVUploadMiscInfoStruct aVUploadMiscInfoStructOl;
        Object objFirstOrNull;
        String welfareActivityId;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        StickerInfo stickerInfoZi = zi();
        if ((stickerInfoZi != null && (welfareActivityId = stickerInfoZi.getWelfareActivityId()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) welfareActivityId, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listSplit$default)) != null) || ((aVUploadMiscInfoStructOl = ol()) != null && (objFirstOrNull = aVUploadMiscInfoStructOl.welfareActivityId) != null)) {
            fieldmap.put("welfare_activity_id", objFirstOrNull);
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void im(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        String cameraIds = this.LIZ.getShootModel().getDraftShootModel().getCameraIds();
        if (cameraIds == null) {
            return;
        }
        C424650GeC.LIZIZ(cameraIds, String.valueOf(this.LIZ.getShootModel().getDraftShootModel().getLastCameraPosition()), eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void jp(LinkedHashMap<String, String> fieldmap) {
        String challengeTaskKey;
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        InterfaceC699710RPy interfaceC699710RPyLJLIIIL = C2268221DjV.LIZ().LJLIIIL();
        EditReportModel editReportModel = this.LIZ.getEditReportModel();
        Intrinsics.checkNotNullExpressionValue(editReportModel, "getEditReportModel(...)");
        RapidRedPacketModel rapidRedPacketInfo = this.LIZ.getRedPacketModel().getRapidRedPacketInfo();
        InterfaceC701430RWo interfaceC701430RWo = new InterfaceC701430RWo() { // from class: X.0TF6
            @Override // X.InterfaceC701430RWo
            public final PublishExternalModel getRapidPublishExternalModel() {
                return this.a.LIZ.publishExternalModel;
            }

            @Override // X.InterfaceC701430RWo
            public final EditReportModel getRapidEditReportModel() {
                EditReportModel editReportModel2 = this.a.LIZ.getEditReportModel();
                Intrinsics.checkNotNullExpressionValue(editReportModel2, "getEditReportModel(...)");
                return editReportModel2;
            }

            @Override // X.InterfaceC701430RWo
            public final boolean getRapidIsShowRedPackSticker() {
                return this.a.LIZ.getEditorData().getProjectStickerData().isShowRedPackSticker();
            }
        };
        PublishExternalModel publishExternalModel = this.LIZ.publishExternalModel;
        if (publishExternalModel == null || (challengeTaskKey = publishExternalModel.getChallengeTaskKey()) == null) {
            challengeTaskKey = "";
        }
        interfaceC699710RPyLJLIIIL.LJIILIIL(editReportModel, rapidRedPacketInfo, interfaceC701430RWo, null, challengeTaskKey, LJJIJIL(), fieldmap);
    }

    @Override // X.InterfaceC744940T3x
    public final int lq(String isDefaultProp) {
        Intrinsics.checkNotNullParameter(isDefaultProp, "isDefaultProp");
        if (StringsKt__StringsKt.contains$default((CharSequence) Cn(), (CharSequence) "video_shoot_page", false, 2, (Object) null)) {
            if (Intrinsics.areEqual(isDefaultProp, "0")) {
                return 1;
            }
            if (Intrinsics.areEqual(isDefaultProp, ProfileManager.VERSION)) {
                return 2;
            }
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final void zj(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        if (C0T54.LIZ(this.LIZ) instanceof C0T4G) {
            fieldmap.put("anchor_check_item_type", String.valueOf(ICommonFeedService.ItemTypeForAnchor.VIDEO.getRpcValue()));
        } else {
            fieldmap.put("anchor_check_item_type", String.valueOf(ICommonFeedService.ItemTypeForAnchor.IMAGE.getRpcValue()));
        }
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Pi(String sticker) {
        List<InteractStickerStruct> pluginStickerStructs;
        String hashtagName;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                InteractStickerData interactStickerData = ((InfiniPackData) it.next()).getStickerData().getInteractStickerData();
                if (interactStickerData != null && (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) != null && (!(pluginStickerStructs instanceof Collection) || !pluginStickerStructs.isEmpty())) {
                    for (InteractStickerStruct interactStickerStruct : pluginStickerStructs) {
                        if (interactStickerStruct.getType() == 9) {
                            HashtagStruct hashtagInfo = interactStickerStruct.getHashtagInfo();
                            if (hashtagInfo != null) {
                                hashtagName = hashtagInfo.getHashtagName();
                            } else {
                                hashtagName = null;
                            }
                            if (Intrinsics.areEqual(sticker, hashtagName)) {
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final void as(LinkedHashMap<String, String> fieldmap) {
        int imageCurrentIndex;
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        if (((Boolean) TmpPublishBugfixCoverTspErrorSwitch.LIZ.getValue()).booleanValue()) {
            fieldmap.put("cover_tsp", String.valueOf(this.LIZ.getPublishModel().getCoverTsp()));
        } else {
            fieldmap.put("cover_tsp", String.valueOf(this.LIZ.getPublishModel().getCoverTsp() * 1000));
        }
        if (CreationReviewerExtKt.LLLLLLZ(this.LIZ)) {
            CoverPublishModel coverPublishModel = this.LIZ.getPublishModel().getCoverPublishModel();
            if (coverPublishModel != null) {
                imageCurrentIndex = coverPublishModel.getImageCurrentIndex();
            } else {
                imageCurrentIndex = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(imageCurrentIndex);
            sb.append("");
            fieldmap.put("images_spf_cover_index", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void bp(EventMapBuilder eventMapBuilder) {
        int imageCurrentIndex;
        Pair pair;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        CoverPublishModel coverPublishModel = creationData.getPublishModel().getCoverPublishModel();
        String str = "default";
        if (coverPublishModel == null) {
            pair = new Pair("default", 0);
        } else {
            if (CreationReviewerExtKt.LLLJ(creationData)) {
                imageCurrentIndex = coverPublishModel.getImageCurrentIndex();
                if (imageCurrentIndex != 0) {
                    str = "select";
                }
            } else {
                imageCurrentIndex = 0;
            }
            pair = new Pair(str, Integer.valueOf(imageCurrentIndex));
        }
        String str2 = (String) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        eventMapBuilder.appendParam("cover_selected_from", str2);
        eventMapBuilder.appendParam("cover_frame", iIntValue);
        eventMapBuilder.appendParam("recommend_succeed", 0);
    }

    @Override // X.InterfaceC744940T3x
    public final void dp(LinkedHashMap<String, String> fieldMap) {
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        boolean[] zArr = {false, false};
        ArrayList arrayList = (ArrayList) CreationReviewerExtKt.p0(creationData);
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                if (stickerItemModel.isImageSticker()) {
                    zArr[0] = true;
                    if (stickerItemModel.cutout) {
                        zArr[1] = true;
                    }
                }
            }
        }
        fieldMap.put("is_diy_prop", String.valueOf(zArr[0] ? 1 : 0));
        fieldMap.put("remove_background", String.valueOf(zArr[1] ? 1 : 0));
    }

    @Override // X.InterfaceC744940T3x
    public final void eo(int i) throws JSONException {
        String description;
        ThirdMetaData metadata;
        String strVj = vj();
        HashMap<String, List<String>> map = C0TXK.LIZ;
        String strLIZJ = C0TXK.LIZJ(strVj, this.LIZ.getMainBusinessContext());
        if (TextUtils.isEmpty(strLIZJ)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strLIZJ);
            jSONObject.put("show_anchor", i);
            jSONObject.put("jy_aweme_version", C765500Tth.LJ());
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ThirdMetaData metadata2 = this.LIZ.getThirdPartyShare().getMetadata();
            if (metadata2 != null) {
                description = metadata2.getDescription();
            } else {
                description = null;
            }
            if (!TextUtils.isEmpty(description) && (metadata = this.LIZ.getThirdPartyShare().getMetadata()) != null) {
                metadata.setDescription(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            this.LIZ.getShareModel().setSourceInfo(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.inf11", "sesanc", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void jm(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Iterator<T> it = this.LIZ.getEditorData().getPackData().iterator();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (it.hasNext()) {
            InfiniAdjustData adjustData = ((InfiniPackData) it.next()).getAdjustData();
            if (adjustData.getSelectedRatioIndex() != 0) {
                i++;
            }
            if (adjustData.getScale() != 1.0f) {
                i2++;
            }
            if (adjustData.hasAdjust()) {
                i3++;
            }
        }
        eventMapBuilder.appendParam("change_photo_ratio_cnt", i);
        eventMapBuilder.appendParam("pinch_photo_cnt", i2);
        eventMapBuilder.appendParam("is_cut_photo", i3);
        eventMapBuilder.appendParam("pic_ratio", C2268221DjV.LIZ().LJIIZILJ().LJI(this.LIZ.getEditorData().getPackData()));
    }

    @Override // X.InterfaceC744940T3x
    public final void vr(EventMapBuilder eventMapBuilder) {
        boolean z;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        CreationData model = this.LIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        if (CreationReviewerExtKt.LLZZJLIL(model)) {
            RedPacketInfo redPacketInfo = model.getRedPacketModel().getRedPacketInfo();
            if (redPacketInfo != null && redPacketInfo.isCouponRp()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                eventMapBuilder.appendParam("redpacket_type", "regular_packet");
            } else {
                RedPacketInfo redPacketInfo2 = model.getRedPacketModel().getRedPacketInfo();
                if (redPacketInfo2 != null && redPacketInfo2.c2cHasPaid()) {
                    eventMapBuilder.appendParam("redpacket_type", "lucky");
                }
            }
        }
        MobUtilsKt.LJJI(eventMapBuilder, model.getEditReportModel().getShootWay(), model.getRedPacketModel().getRedPacketInfo());
    }

    public InfiniCreationDataProvider(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 122));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, BuildConfig.VERSION_CODE));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 123));
        new Gson();
        this.LJ = CollectionsKt__CollectionsKt.arrayListOf("edit_ai_upload", "edit_ai_video_upload");
        this.LJFF = CollectionsKt__CollectionsKt.arrayListOf("prop_music_recommended", "edit_page_auto_load", "ai_upload_rec");
        this.LJI = CollectionsKt__CollectionsKt.arrayListOf("edit_page_import", "edit_page_recommend", "edit_page_recommend_favourite", "edit_page_favourite", "edit_page_recent", "edit_page_search", "edit_page_list", "edit_page_lyricsticker");
        this.LJII = CollectionsKt__CollectionsKt.arrayListOf("shoot_page_import", "shoot_page_recommend", "shoot_page_recommend_favourite", "shoot_page_favourite", "shoot_page_recent", "shoot_page_search", "shoot_page_list", "shoot_page_hot");
    }

    @Override // X.InterfaceC744940T3x
    public final String Hn(AObjectS112S0000000_18 getPublishMvType) throws JSONException {
        SlideGenericTemplateModel slideGenericTemplateModel;
        Intrinsics.checkNotNullParameter(getPublishMvType, "getPublishMvType");
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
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
            InfiniEditEffectData editPageEffectData = ((InfiniPackData) it.next()).getEditPageEffectData();
            if (editPageEffectData != null) {
                slideGenericTemplateModel = editPageEffectData.getSlideGenericTemplateModel();
            } else {
                slideGenericTemplateModel = null;
            }
            arrayList2.add(slideGenericTemplateModel);
        }
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            SlideGenericTemplateModel slideGenericTemplateModel2 = (SlideGenericTemplateModel) it2.next();
            if (slideGenericTemplateModel2 != null) {
                String templateId = slideGenericTemplateModel2.getTemplateId();
                if (templateId == null) {
                    templateId = "";
                }
                if (!arrayList3.contains(templateId)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("mv_id", templateId);
                    jSONObject.put("mv_type", ((Number) getPublishMvType.invoke(slideGenericTemplateModel2)).intValue());
                    jSONArray.put(jSONObject);
                    arrayList3.add(templateId);
                }
            }
        }
        return jSONArray.toString();
    }

    @Override // X.InterfaceC744940T3x
    public final void Pp(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        CommentVideoModel commentVideoModel = this.LIZ.getCommentVideoModel();
        if (commentVideoModel == null) {
            return;
        }
        fieldmap.put("reply_id", commentVideoModel.getReplyId());
        fieldmap.put("reply_to_reply_id", commentVideoModel.getReplyToReplyId());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(commentVideoModel.getChannelId());
        sb.append("");
        fieldmap.put("channel_id", StringBuilderCache.release(sb));
        if (commentVideoModel.getReplyToCommentSource() == 1 && !TextUtils.isEmpty(commentVideoModel.getReplyAwemeId())) {
            fieldmap.put("reply_aweme_id", commentVideoModel.getReplyAwemeId());
        } else if (!TextUtils.isEmpty(commentVideoModel.getAwemeId())) {
            fieldmap.put("reply_aweme_id", commentVideoModel.getAwemeId());
        }
        if (2 == commentVideoModel.getReplyAwemeVersion() || 3 == commentVideoModel.getReplyAwemeVersion() || 4 == commentVideoModel.getReplyAwemeVersion()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(commentVideoModel.getReplyAwemeVersion());
            sb2.append("");
            fieldmap.put("reply_aweme_version", StringBuilderCache.release(sb2));
            fieldmap.put("is_long_text", ProfileManager.VERSION);
        }
        fieldmap.put("reply_user_id", commentVideoModel.getUserId());
        if (commentVideoModel.getCommentContent() != null) {
            fieldmap.put("comment_text", commentVideoModel.getCommentContent());
            fieldmap.put("text", commentVideoModel.getCommentContent());
        }
        ArrayList<TextExtraStruct> commentTextExtraList = commentVideoModel.getCommentTextExtraList();
        if (commentTextExtraList != null) {
            fieldmap.put("comment_text_extra", GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, commentTextExtraList));
        }
        fieldmap.put("reply_to_comment_source", String.valueOf(commentVideoModel.getReplyToCommentSource()));
        String clusterID = commentVideoModel.getClusterID();
        if (clusterID != null) {
            fieldmap.put("channel_obj_id", clusterID);
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void am(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (getEditContextModel().getContinueEditScene() == 1) {
            if (this.LIZ.getEditReportModel().getDraftSaveFrom() != -2) {
                eventMapBuilder.appendParam("enter_method", "continue_popup_draft");
            } else {
                eventMapBuilder.appendParam("enter_method", "click_popup");
            }
        } else if (getEditContextModel().getContinueEditScene() == 2) {
            eventMapBuilder.appendParam("enter_method", "re_edit");
        } else if (getEditContextModel().getContinueEditScene() == 3) {
            eventMapBuilder.appendParam("enter_method", "save_draft");
        } else if (Intrinsics.areEqual(getEditReportModel().getEnterMethod(), "re_edit_after_delete")) {
            eventMapBuilder.appendParam("enter_method", "re_edit_after_delete");
        } else if (getEditContextModel().getContinueEditScene() == 4) {
            eventMapBuilder.appendParam("enter_method", "auto_save");
        }
        if (!TextUtils.isEmpty(getEditReportModel().getEnterMethod())) {
            eventMapBuilder.appendParam("enter_edit_method", getEditReportModel().getEnterMethod());
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void fm(LinkedHashMap<String, String> fieldMap) {
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        try {
            if (!CreationReviewerExtKt.LLIIIILZ(this.LIZ)) {
                fieldMap.put("is_text_reading", "0");
            } else {
                fieldMap.put("tone_list", CreationReviewerExtKt.X(this.LIZ));
                fieldMap.put("is_text_reading", ProfileManager.VERSION);
            }
            String strLJLJL = CreationReviewerExtKt.LJLJL(this.LIZ, true);
            if (!TextUtils.isEmpty(strLJLJL)) {
                fieldMap.put("tts_id_list", "[" + strLJLJL + ']');
            }
            String uploadId = getUploadId();
            if (!TextUtils.isEmpty(uploadId)) {
                fieldMap.put("voice_modify_id_list", "[\"" + uploadId + "\"]");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.inf11", "set3reatei", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C0GHI.LIZIZ, "setupReadTextInfo failed: " + e.getMessage());
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void rm(EventMapBuilder eventMapBuilder) {
        int i;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        ArrayList arrayList = (ArrayList) CreationReviewerExtKt.p0(this.LIZ);
        int i2 = 1;
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                if (stickerItemModel != null && stickerItemModel.isTextTemplateSticker()) {
                    i = 1;
                    break;
                }
            }
            i = 0;
        } else {
            i = 0;
        }
        ArrayList arrayList2 = (ArrayList) CreationReviewerExtKt.p0(this.LIZ);
        if (!arrayList2.isEmpty()) {
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                StickerItemModel stickerItemModel2 = (StickerItemModel) it2.next();
                if (stickerItemModel2 != null && stickerItemModel2.isUseNewTextTemplate) {
                    break;
                }
            }
            i2 = 0;
        } else {
            i2 = 0;
        }
        Triple<Boolean, Boolean, Boolean> textStickerInput = this.LIZ.getEditReportModel().getTextStickerInput();
        boolean zBooleanValue = textStickerInput.getFirst().booleanValue();
        boolean zBooleanValue2 = textStickerInput.getSecond().booleanValue();
        boolean zBooleanValue3 = textStickerInput.getThird().booleanValue();
        eventMapBuilder.appendParam("is_text_template_used", i);
        eventMapBuilder.appendParam("is_new_text_template", i2);
        eventMapBuilder.appendParam("is_text_font_changed", zBooleanValue ? 1 : 0);
        eventMapBuilder.appendParam("is_text_style_changed", zBooleanValue2 ? 1 : 0);
        eventMapBuilder.appendParam("is_text_scale_changed", zBooleanValue3 ? 1 : 0);
    }

    @Override // X.InterfaceC744940T3x
    public final void rp(EventMapBuilder eventMapBuilder) {
        MvMobData mvMobData;
        MvThemeCreationData mvThemeCreationData;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        String mvEntrance = null;
        if (CreationReviewerExtKt.LLLLLLLLLL(this.LIZ) || CreationReviewerExtKt.LLLF(this.LIZ) || ((mvThemeCreationData = this.LIZ.getMvThemeCreationData()) != null && mvThemeCreationData.getMvMobData() != null)) {
            MvThemeCreationData mvThemeCreationData2 = this.LIZ.getMvThemeCreationData();
            if (mvThemeCreationData2 != null) {
                mvEntrance = mvThemeCreationData2.getMvEntrance();
            }
            eventMapBuilder.appendParam("mv_entrance", mvEntrance);
            MvThemeCreationData mvThemeCreationData3 = this.LIZ.getMvThemeCreationData();
            if (mvThemeCreationData3 != null && (mvMobData = mvThemeCreationData3.getMvMobData()) != null) {
                eventMapBuilder.appendParam("mv_source", mvMobData.getMvSource());
                eventMapBuilder.appendParam("videocut_group_id", mvMobData.getVideocutGroupId());
                C432840GrP.LIZ(0, mvMobData.getMvLocation(), new ALambdaS888S0100000_4(eventMapBuilder, 691));
                C432840GrP.LIZIZ(mvMobData.getMvTab(), new ALambdaS902S0100000_18(eventMapBuilder, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
                C432840GrP.LIZIZ(mvMobData.getMvRequestId(), new ALambdaS901S0100000_17(eventMapBuilder, 157));
            }
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void sp(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        try {
            List<StickerItemModel> listP0 = CreationReviewerExtKt.p0(this.LIZ);
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listP0).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((StickerItemModel) next).type == 2) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add((TextStickerData) CukaieManifest.LJ().fromJson(((StickerItemModel) it2.next()).extra, TextStickerData.class));
            }
            eventMapBuilder.appendParam("text_font_titles", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(57), 30, null));
            eventMapBuilder.appendParam("text_colors", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(67), 30, null));
            eventMapBuilder.appendParam("text_modes", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(68), 30, null));
            eventMapBuilder.appendParam("text_aligns", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(69), 30, null));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.inf11", "aptestip", "java/lang/Exception", ProfileManager.VERSION);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendParams");
            sb.append(e.getMessage());
            ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void Lp(LinkedHashMap<String, String> fieldMap) {
        boolean zAreEqual;
        boolean z;
        boolean zAreEqual2;
        boolean z2;
        C0TIK currentUser;
        int iIntValue;
        Integer nearbyPublishMode;
        Integer douyinNearbyPublishMode;
        Integer douyinNearbyPublishMode2;
        Boolean syncToNearbyFeed;
        Boolean distributedInNearbyFeed;
        String str;
        NearbyModel nearbyModel;
        String nearbyPublishDesc;
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        if (!this.LIZ.getPublishModel().isFromShortCutPublish() && (nearbyModel = this.LIZ.nearbyModel) != null && (nearbyPublishDesc = nearbyModel.getNearbyPublishDesc()) != null && nearbyPublishDesc.length() != 0 && nearbyPublishDesc != null) {
            fieldMap.put("text", nearbyPublishDesc);
        }
        NearbyModel nearbyModel2 = this.LIZ.nearbyModel;
        String str2 = "0";
        if (nearbyModel2 != null && (distributedInNearbyFeed = nearbyModel2.getDistributedInNearbyFeed()) != null) {
            distributedInNearbyFeed.booleanValue();
            NearbyModel nearbyModel3 = this.LIZ.nearbyModel;
            if (nearbyModel3 == null || !Intrinsics.areEqual(nearbyModel3.getDistributedInNearbyFeed(), Boolean.TRUE)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            fieldMap.put("distributed_in_nearby_feed", str);
        }
        NearbyModel nearbyModel4 = this.LIZ.nearbyModel;
        if (nearbyModel4 != null && (syncToNearbyFeed = nearbyModel4.getSyncToNearbyFeed()) != null) {
            syncToNearbyFeed.booleanValue();
            NearbyModel nearbyModel5 = this.LIZ.nearbyModel;
            if (nearbyModel5 != null && Intrinsics.areEqual(nearbyModel5.getSyncToNearbyFeed(), Boolean.TRUE)) {
                str2 = ProfileManager.VERSION;
            }
            fieldMap.put("sync_to_nearby_feed", str2);
        }
        NearbyModel nearbyModel6 = this.LIZ.nearbyModel;
        if (nearbyModel6 != null && (douyinNearbyPublishMode2 = nearbyModel6.getDouyinNearbyPublishMode()) != null) {
            fieldMap.put("sync_to_nearby_feed", String.valueOf(douyinNearbyPublishMode2.intValue()));
        }
        CreationData creation = this.LIZ;
        Intrinsics.checkNotNullParameter(creation, "creation");
        NearbyModel nearbyModel7 = creation.nearbyModel;
        if (nearbyModel7 != null) {
            zAreEqual = Intrinsics.areEqual(nearbyModel7.getDistributedInNearbyFeed(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        NearbyModel nearbyModel8 = creation.nearbyModel;
        if (nearbyModel8 != null && (douyinNearbyPublishMode = nearbyModel8.getDouyinNearbyPublishMode()) != null && douyinNearbyPublishMode.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        NearbyModel nearbyModel9 = creation.nearbyModel;
        if (nearbyModel9 != null) {
            zAreEqual2 = Intrinsics.areEqual(nearbyModel9.getSyncToNearbyFeed(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        if (!zAreEqual && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        C740490SuS c740490SuS = C740490SuS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfiniNearByPublishUtils | isLandingToNearbyAfterPublish:");
        sb.append(z2);
        sb.append(" isOpenNearbyRecommendSwitch:");
        sb.append(zAreEqual);
        sb.append(" isAllowNearbyPublish:");
        sb.append(zAreEqual2);
        sb.append(" isNearbyPublishPrefer:");
        sb.append(z);
        sb.append(' ');
        C1G59.LIZJ(c740490SuS, StringBuilderCache.release(sb));
        if (!z2 && (currentUser = C2268221DjV.LIZ().getAccountService().getCurrentUser()) != null && !currentUser.isSecret()) {
            C2317371Fga.LJIILLIIL.getClass();
            if (C2401111IsM.LIZIZ.LLLILZJ() && !currentUser.LIZLLL() && C2317371Fga.LJI.checkLocationPermission() && C2317371Fga.LJI.checkLocationSystemPermission()) {
                IPoiService iPoiService = C2317371Fga.LJIIJ;
                POIModel pOIModel = creation.getPOIModel();
                if (pOIModel != null) {
                    C20832416Xf.LIZIZ(pOIModel);
                }
                if (iPoiService.LJIILIIL().booleanValue()) {
                    PublishExternalModel publishExternalModel = creation.publishExternalModel;
                    if (publishExternalModel != null && (nearbyPublishMode = publishExternalModel.getNearbyPublishMode()) != null) {
                        iIntValue = nearbyPublishMode.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    String creationId = creation.getEditContextModel().getCreationId();
                    if (creationId == null) {
                        creationId = C500380Jd3.LIZ();
                    }
                    C745370T5o c745370T5o = new C745370T5o(creationId);
                    EditPermissionModel editPermissionModel = creation.getEditPermissionModel();
                    Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                    if (C0TDB.LIZJ(editPermissionModel, AwemePermissionDependScene.PERMISSION_TYPE_JUDGE, c745370T5o) == 0 && iIntValue != 0) {
                        fieldMap.put("sync_to_nearby_feed", ProfileManager.VERSION);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void pl(EventMapBuilder eventMapBuilder) {
        Object next;
        long videoDuration;
        long videoDuration2;
        Long lValueOf;
        Object next2;
        long videoDuration3;
        long videoDuration4;
        InfiniPackLivePhotoData livePhotoData;
        InfiniPackLivePhotoData livePhotoData2;
        int videoDuration5;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        List<InfiniPackData> packData = this.LIZ.getEditorData().getPackData();
        ArrayList arrayList = new ArrayList();
        for (Object obj : packData) {
            InfiniPackData infiniPackData = (InfiniPackData) obj;
            if (InfiniPackDataReviewerExtKt.LJJJJLL(infiniPackData)) {
                InfiniPackLivePhotoData livePhotoData3 = infiniPackData.getLivePhotoData();
                if (livePhotoData3 != null) {
                    videoDuration5 = (int) livePhotoData3.getVideoDuration();
                } else {
                    videoDuration5 = Integer.MIN_VALUE;
                }
                if (videoDuration5 > ((C749550TLq) AlbumLivePhotoDurationLimit.LIZIZ.getValue()).LIZIZ()) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        eventMapBuilder.appendParam("long_live_cnt", arrayList.size());
        Iterator it = arrayList.iterator();
        Long lValueOf2 = null;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                InfiniPackLivePhotoData livePhotoData4 = ((InfiniPackData) next).getLivePhotoData();
                if (livePhotoData4 != null) {
                    videoDuration = livePhotoData4.getVideoDuration();
                } else {
                    videoDuration = -1;
                }
                do {
                    Object next3 = it.next();
                    InfiniPackLivePhotoData livePhotoData5 = ((InfiniPackData) next3).getLivePhotoData();
                    if (livePhotoData5 != null) {
                        videoDuration2 = livePhotoData5.getVideoDuration();
                    } else {
                        videoDuration2 = -1;
                    }
                    if (videoDuration > videoDuration2) {
                        next = next3;
                        videoDuration = videoDuration2;
                    }
                } while (it.hasNext());
            }
        }
        InfiniPackData infiniPackData2 = (InfiniPackData) next;
        if (infiniPackData2 != null && (livePhotoData2 = infiniPackData2.getLivePhotoData()) != null) {
            lValueOf = Long.valueOf(livePhotoData2.getVideoDuration());
        } else {
            lValueOf = null;
        }
        eventMapBuilder.appendParam("long_live_min_duration", lValueOf);
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            next2 = null;
        } else {
            next2 = it2.next();
            if (it2.hasNext()) {
                InfiniPackLivePhotoData livePhotoData6 = ((InfiniPackData) next2).getLivePhotoData();
                if (livePhotoData6 != null) {
                    videoDuration3 = livePhotoData6.getVideoDuration();
                } else {
                    videoDuration3 = -1;
                }
                do {
                    Object next4 = it2.next();
                    InfiniPackLivePhotoData livePhotoData7 = ((InfiniPackData) next4).getLivePhotoData();
                    if (livePhotoData7 != null) {
                        videoDuration4 = livePhotoData7.getVideoDuration();
                    } else {
                        videoDuration4 = -1;
                    }
                    if (videoDuration3 < videoDuration4) {
                        next2 = next4;
                        videoDuration3 = videoDuration4;
                    }
                } while (it2.hasNext());
            }
        }
        InfiniPackData infiniPackData3 = (InfiniPackData) next2;
        if (infiniPackData3 != null && (livePhotoData = infiniPackData3.getLivePhotoData()) != null) {
            lValueOf2 = Long.valueOf(livePhotoData.getVideoDuration());
        }
        eventMapBuilder.appendParam("long_live_max_duration", lValueOf2);
    }

    @Override // X.InterfaceC744940T3x
    public final void jl(List<InteractStickerStruct> stickerStructList) {
        Pair<Integer, Integer> previewSize;
        List<NormalTrackTimeStamp> list;
        boolean z;
        float[] fArr;
        int i;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(stickerStructList, "stickerStructList");
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (!C410370FwG.LIZ(stickerStructList) && (previewSize = creationData.getEditorData().getProjectStickerData().getPreviewSize()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            CreationData creationData2 = creationData;
            for (InteractStickerStruct interactStickerStruct : stickerStructList) {
                Integer num = interactStickerStruct.imageIndex;
                if (num != null) {
                    InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), num.intValue());
                    if (infiniPackData != null) {
                        InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
                        if ((syntheticData.getPreviewDrawWidth() != previewSize.getFirst().intValue() || syntheticData.getPreviewDrawHeight() != previewSize.getSecond().intValue()) && !CreationReviewerExtKt.LLLZ(creationData)) {
                            try {
                                list = (List) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStruct.getTrackList(), new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0TLs
                                }.getType());
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.st.int32", "prcoo2", "java/lang/Exception", ProfileManager.VERSION);
                                list = null;
                            }
                            if (Lists.notEmpty(list)) {
                                Intrinsics.checkNotNull(list);
                                for (NormalTrackTimeStamp normalTrackTimeStamp : list) {
                                    if (normalTrackTimeStamp != null) {
                                        Object objLJIIIZ = linkedHashMap.get(infiniPackData);
                                        if (objLJIIIZ == null) {
                                            objLJIIIZ = C2268221DjV.LIZ().LJIIJJI().LJIIIZ(creationData, infiniPackData);
                                            linkedHashMap.put(infiniPackData, objLJIIIZ);
                                        }
                                        int[] iArrLIZ = C738900Srt.LIZ(previewSize.getFirst().intValue(), previewSize.getSecond().intValue(), (int[]) objLJIIIZ);
                                        float x = normalTrackTimeStamp.getX();
                                        float y = normalTrackTimeStamp.getY();
                                        int iIntValue = previewSize.getFirst().intValue();
                                        int iIntValue2 = previewSize.getSecond().intValue();
                                        int i3 = iArrLIZ[0];
                                        int i4 = iArrLIZ[1];
                                        float f = i3;
                                        float f2 = f * 1.0f;
                                        float f3 = iIntValue;
                                        float f4 = f2 / f3;
                                        float f5 = i4;
                                        float f6 = iIntValue2;
                                        float f7 = (f5 * 1.0f) / f6;
                                        float f8 = (f3 * 1.0f) / f6;
                                        float f9 = f2 / f5;
                                        C418520GMl c418520GMl = C418520GMl.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("VideoExpandUtils.kt transformYInfini, sticker position, scaleX=");
                                        sb.append(f4);
                                        sb.append(", scaleY=");
                                        sb.append(f7);
                                        sb.append(", outWidth=");
                                        sb.append(i3);
                                        sb.append(", outHeight=");
                                        sb.append(i4);
                                        sb.append(", canvasWidth=");
                                        sb.append(iIntValue);
                                        sb.append(", canvasHeight=");
                                        sb.append(iIntValue2);
                                        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
                                        if (f4 == f7) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (!z && f8 != f9) {
                                            if (f7 == 1.0f) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                ToolsLogUtil.d(c418520GMl, "scaleY == 1f");
                                                fArr = new float[]{(((x * f3) * f7) + ((f - (f3 * f7)) / 2.0f)) / f, y};
                                            } else if (f4 == 1.0f) {
                                                ToolsLogUtil.d(c418520GMl, "scaleX == 1f");
                                                fArr = new float[]{x, (((y * f6) * f4) + ((f5 - (f6 * f4)) / 2.0f)) / f5};
                                            } else {
                                                StringBuilder sb2 = StringBuilderCache.get();
                                                sb2.append("outRatio: ");
                                                sb2.append(f9);
                                                sb2.append(" canvasRatio: ");
                                                sb2.append(f8);
                                                ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb2));
                                                if (f9 < f8) {
                                                    fArr = new float[]{(((x * f3) * f7) + ((f - (f3 * f7)) / 2.0f)) / f, y};
                                                } else {
                                                    fArr = new float[]{x, (((y * f6) * f4) + ((f5 - (f6 * f4)) / 2.0f)) / f5};
                                                }
                                            }
                                        } else {
                                            fArr = new float[]{x, y};
                                        }
                                        Object objLJIIIZ2 = linkedHashMap.get(infiniPackData);
                                        if (objLJIIIZ2 == null) {
                                            objLJIIIZ2 = C2268221DjV.LIZ().LJIIJJI().LJIIIZ(creationData, infiniPackData);
                                            linkedHashMap.put(infiniPackData, objLJIIIZ2);
                                        }
                                        int[] iArr = (int[]) objLJIIIZ2;
                                        int iIntValue3 = previewSize.getFirst().intValue();
                                        int iIntValue4 = previewSize.getSecond().intValue();
                                        if (iIntValue3 != 0 && iIntValue4 != 0) {
                                            float f10 = iIntValue4;
                                            float f11 = iIntValue3;
                                            if (iArr != null && iArr.length == 2 && iArr[0] > 0 && iArr[1] > 0) {
                                                int[] iArrLIZ2 = C738900Srt.LIZ(iIntValue3, iIntValue4, iArr);
                                                if (iArrLIZ2.length == 2 && (i = iArrLIZ2[0]) != 0 && (i2 = iArrLIZ2[1]) != 0) {
                                                    normalTrackTimeStamp.setHeight(((normalTrackTimeStamp.getHeight() * f10) * ((i * 1.0f) / f11)) / (i2 * 1.0f));
                                                }
                                            }
                                        }
                                        if (!Double.isInfinite(fArr[0]) && !Double.isNaN(fArr[0]) && !Double.isInfinite(fArr[1]) && !Double.isNaN(fArr[1])) {
                                            normalTrackTimeStamp.setX(C0TRM.LJIIIZ(fArr[0]));
                                            normalTrackTimeStamp.setY(C0TRM.LJIIIZ(fArr[1]));
                                        } else {
                                            C0GHI c0ghi = C0GHI.LIZIZ;
                                            String str = String.format(Locale.getDefault(), "processCoordinates crash, x: %f, y: %f, cW: %d, cH: %d, vW: %d, vH: %d", Arrays.copyOf(new Object[]{Float.valueOf(normalTrackTimeStamp.getX()), Float.valueOf(normalTrackTimeStamp.getY()), Integer.valueOf(syntheticData.getCanvasWidthOnSurface()), Integer.valueOf(syntheticData.getCanvasHeightOnSurface()), Integer.valueOf(syntheticData.getOriginalWidthOnSurface()), Integer.valueOf(syntheticData.getOriginalHeightOnSurface())}, 6));
                                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                            C1G59.LJI(c0ghi, str);
                                        }
                                        creationData2 = creationData;
                                    }
                                }
                                try {
                                    interactStickerStruct.setTrackList(GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, list));
                                } catch (JsonIOException e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.inf.st.int32", "prcoo2", "com/google/gson/JsonIOException", ProfileManager.VERSION);
                                }
                            }
                        }
                    }
                }
                creationData = creationData2;
            }
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void Xp(LinkedHashMap<String, String> fieldmap, List<CreateAnchorInfo> anchors) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        C0TLE.LIZLLL(this, fieldmap, anchors);
    }

    @Override // X.InterfaceC744940T3x
    public final void oo(AnchorStage type, C0TKL c0tkl) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0TKI.LIZJ(this.LIZ, type, "lose", c0tkl);
    }

    @Override // X.InterfaceC744940T3x
    public final void Kp(String str, List stickerStructList) {
        Intrinsics.checkNotNullParameter(stickerStructList, "stickerStructList");
        if (!CollectionUtils.isEmpty(stickerStructList) && !TextUtils.isEmpty(str)) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(str);
            Iterator it = stickerStructList.iterator();
            while (it.hasNext()) {
                ScanInteractionStruct scanInteractionStruct = ((InteractStickerStruct) it.next()).scanInteraction;
                if (scanInteractionStruct != null) {
                    Intrinsics.checkNotNull(scanInteractionStruct);
                    scanInteractionStruct.srcImage = urlModel;
                }
            }
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void xr(LinkedHashMap<String, String> fieldmap, List<CreateAnchorInfo> anchors) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        Iterator it = ((ArrayList) ((C20844016ah) C2317371Fga.LJIILLIIL).LIZJ()).iterator();
        while (it.hasNext()) {
            ((InterfaceC545250LJw) it.next()).LIZ(this.LIZ, fieldmap, anchors);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final void hl(EventMapBuilder uploadParam, PublishConfigModel publishConfigModel, boolean z, C0TL7 c0tl7) {
        String remoteVideoResourceId;
        int iAreEqual;
        String remoteVideoScene;
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
        CreationData creationData = this.LIZ;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ShareToStoryModel shareToStoryModel = creationData.getShareToStoryModel();
        String str = "";
        if (shareToStoryModel == null || (remoteVideoResourceId = shareToStoryModel.getRemoteVideoResourceId()) == null) {
            remoteVideoResourceId = "";
        }
        uploadParam.appendParam("reuse_video_id", remoteVideoResourceId);
        ShareToStoryModel shareToStoryModel2 = creationData.getShareToStoryModel();
        if (shareToStoryModel2 != null && (remoteVideoScene = shareToStoryModel2.getRemoteVideoScene()) != null) {
            str = remoteVideoScene;
        }
        uploadParam.appendParam("reuse_video_scene", str);
        ShareToStoryModel shareToStoryModel3 = creationData.getShareToStoryModel();
        int iLJJLIIIJLJLI = 0;
        if (shareToStoryModel3 != null) {
            iAreEqual = Intrinsics.areEqual(shareToStoryModel3.getHasEdit(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        uploadParam.appendParam("is_edited", iAreEqual);
        if (publishConfigModel != null) {
            iLJJLIIIJLJLI = publishConfigModel.LJJLIIIJLJLI();
        }
        uploadParam.appendParam("reuse_video_valid", iLJJLIIIJLJLI);
        uploadParam.appendParam("is_vid_reused", z ? 1 : 0);
        if (c0tl7 != null) {
            Boolean bool = c0tl7.LIZ;
            Boolean bool2 = Boolean.TRUE;
            uploadParam.appendParam("cloud_task_enable", Intrinsics.areEqual(bool, bool2) ? 1 : 0);
            uploadParam.appendParam("cloud_task_ignore_compile", Intrinsics.areEqual(c0tl7.LIZIZ, bool2) ? 1 : 0);
            uploadParam.appendParam("cloud_task_stage", c0tl7.LIZJ);
            uploadParam.appendParam("cloud_task_skip_success", Intrinsics.areEqual(c0tl7.LIZLLL, bool2) ? 1 : 0);
        }
    }
}
