package com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider;

import O.O;
import X.C0GHI;
import X.C0RLA;
import X.C0RME;
import X.C0SFV;
import X.C0T4C;
import X.C0T5V;
import X.C0T69;
import X.C0T78;
import X.C0TDB;
import X.C0TEQ;
import X.C0TG1;
import X.C0TGC;
import X.C0TH7;
import X.C0TII;
import X.C0TJP;
import X.C0TKI;
import X.C0TKL;
import X.C0TKQ;
import X.C0TL7;
import X.C0TL8;
import X.C0TLA;
import X.C0TLB;
import X.C0TLC;
import X.C0TLE;
import X.C0TLH;
import X.C0TMS;
import X.C0TRM;
import X.C0TSO;
import X.C0TWZ;
import X.C0TXK;
import X.C1301950jsM;
import X.C1G59;
import X.C20844016ah;
import X.C20845416av;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2325508x8;
import X.C410370FwG;
import X.C413901cU;
import X.C418520GMl;
import X.C424650GeC;
import X.C501920JfX;
import X.C702660RaX;
import X.C711590Row;
import X.C719710S4w;
import X.C719730S4y;
import X.C739690StA;
import X.C744890T3s;
import X.C745360T5n;
import X.C745450T5w;
import X.C748080TFz;
import X.C748930TJg;
import X.C749600TLv;
import X.C749610TLw;
import X.C755990TeM;
import X.InterfaceC497690JWy;
import X.InterfaceC545250LJw;
import X.InterfaceC744920T3v;
import X.InterfaceC744940T3x;
import Y.AObjectS112S0000000_18;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.draft.model.CutSameEditData;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.effect.AIEffectCaptionModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContextV2;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import com.ss.android.ugc.aweme.groot.GrootStickerModel;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.images.ImageTextStickerParam;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.ktv.KtvRecordParam;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionDependScene;
import com.ss.android.ugc.aweme.pitaya.PublishPitayaResult;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.property.bytebench.SaliencyCutoutConfigHelper;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineController;
import com.ss.android.ugc.aweme.publishcheck.publicationexamine.PublicationExamineMob;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.setting.performance.FriendsDailyStoryPermissionChange;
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
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LivePhotoMode;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PoiIndirect;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditImportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditShareModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.GeneralPostMobData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideEffectMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAdvanceEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniShootModel;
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
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.util.UploadInfoHelper;
import com.ss.android.ugc.aweme.smartvideo.MvMobData;
import com.ss.android.ugc.aweme.sticker.StickerInfo;
import com.ss.android.ugc.aweme.sticker.data.CreateAnchorInfo;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.ScanInteractionStruct;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.commerce.NearbyModel;
import com.ss.ugc.aweme.creative.AIGCStickerModel;
import com.ss.ugc.aweme.creative.AdvanceEditorModel;
import com.ss.ugc.aweme.creative.AspectRatioData;
import com.ss.ugc.aweme.creative.BeautyModel;
import com.ss.ugc.aweme.creative.CaptionModel;
import com.ss.ugc.aweme.creative.Chapter;
import com.ss.ugc.aweme.creative.CreationModel;
import com.ss.ugc.aweme.creative.FilterModel;
import com.ss.ugc.aweme.creative.LivePhotoDraftModel;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.creative.RecordInspireModel;
import com.ss.ugc.aweme.creative.RecordModel;
import com.ss.ugc.aweme.creative.RecordSegmentStickerModel;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import com.ss.ugc.aweme.creative.TranscodingModel;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import com.ss.ugc.aweme.live.LiveModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticModel;
import com.ss.ugc.aweme.poi.POIModel;
import com.ss.ugc.aweme.social.SocialData;
import com.ss.ugc.aweme.social.UnModifyPublishParams;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.SynthesisSettingsResolverKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class EditModelDataProvider implements InterfaceC744940T3x {
    public final VideoPublishEditModel LIZ;

    @Override // X.InterfaceC744940T3x
    public final ShareToStoryModel An() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Bl() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Bm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ci() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Cp() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Cr() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Dm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Dp() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Dq() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ek() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Em() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fi() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Fo() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Gm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Hn(AObjectS112S0000000_18 getPublishMvType) {
        Intrinsics.checkNotNullParameter(getPublishMvType, "getPublishMvType");
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int Ho() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final PixelPlasticModel Il() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean In() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int Ip() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Jk() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Jm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ki() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIILLIIL() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJJIJ() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ln() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Mp() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final int Mr() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final GeneralPostMobData Nl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final RecordSegmentStickerModel Nr() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ok() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Pl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int Pm() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qi() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Rl() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String Rn() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Sp() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Sr() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final InfiniShootModel Tl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int Uj() {
        return 1;
    }

    @Override // X.InterfaceC744940T3x
    public final String Vi() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Wl() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final SlideGenericTemplateModel Wq() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int Wr() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final String Xk() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Xl() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String Xo() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String Yl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ym() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String Yo() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Yp() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String ak() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String cl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer co() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean cp() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String cs() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean dj() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String dl() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    /* renamed from: do */
    public final Integer mo14do() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String ek() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean em() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final SlideEffectMusicModel es() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean fn() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final AigcInfoModel getAigcInfoModel() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int getContentCount() {
        return -1;
    }

    @Override // X.InterfaceC744940T3x
    public final String getZipUri() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int hf() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ho() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int hq() {
        return -1;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hr() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean il() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean in() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isFromNotesWithoutSkip() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isSelfTone() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isSingleCreation() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isSlidesBigCover() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean jo() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean js() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean kl() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String lk() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ll() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean lm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int lq(String isDefaultProp) {
        Intrinsics.checkNotNullParameter(isDefaultProp, "isDefaultProp");
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ml() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final void mn() {
    }

    @Override // X.InterfaceC744940T3x
    public final Integer mp() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer mr() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final int ms() {
        return -1;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nn() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nr() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String ns() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String ok() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String on() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final void pl(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.InterfaceC744940T3x
    public final String po() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final List<InfiniAdvanceEditEffectData> pq() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String pr() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qj() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final DynamicTemplateInfo qm() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String qp() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qs() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String ro() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String rr() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean sf() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String sn() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tk() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tm() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final InfiniNativeTextData to() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tp() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final String up() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final VideoQualityParams vl() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean vq() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final int wk() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final String wl() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final RecordInspireModel wo() {
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String wp() {
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final boolean wq() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yk() {
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yl(String effectId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final EnableMode Fk() {
        return EnableMode.ENABLEMOEE_WITH_STATUS;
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
    public final boolean Ai() {
        return this.LIZ.isSignatureStory();
    }

    @Override // X.InterfaceC744940T3x
    public final HashMap<String, String> Aj() {
        return this.LIZ.smartScanMobParams;
    }

    @Override // X.InterfaceC744940T3x
    public final String Al() {
        return VideoPublishEditModelExtKt.LJLZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final LiveModel Ao() {
        return this.LIZ.livePublishModel;
    }

    @Override // X.InterfaceC744940T3x
    public final int Ap() {
        return VideoPublishEditModelExtKt.LJJIJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final AIGCStickerModel Aq() {
        return this.LIZ.aigcStickerModel;
    }

    @Override // X.InterfaceC744940T3x
    public final UnModifyPublishParams Ar() {
        return this.LIZ.unmodifierPublishParams;
    }

    @Override // X.InterfaceC744940T3x
    public final int Bi() {
        return this.LIZ.mMusicStart;
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> Bj() {
        return this.LIZ.getVcVoiceRefIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final RedPacketInfo Bn() {
        return this.LIZ.redPacketInfo;
    }

    @Override // X.InterfaceC744940T3x
    public final String Bo() {
        return this.LIZ.getLocalFinalPath();
    }

    @Override // X.InterfaceC744940T3x
    public final String Bp() {
        return this.LIZ.mShootPreviousPage;
    }

    @Override // X.InterfaceC744940T3x
    public final void Br() {
        C745450T5w.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Cl() {
        return this.LIZ.getMusicPath();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Cm() {
        return this.LIZ.isSmartScan;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Co() {
        return this.LIZ.isVideoForwardStory();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Di() {
        return VideoPublishEditModelExt.LJJJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Dk() {
        return this.LIZ.publishFromLiveScreenCapture();
    }

    @Override // X.InterfaceC744940T3x
    public final int Dl() {
        return this.LIZ.getPropCardPosition();
    }

    @Override // X.InterfaceC744940T3x
    public final String Dn() {
        return this.LIZ.cameraIds;
    }

    @Override // X.InterfaceC744940T3x
    public final BeautifySegmentInfo Dr() {
        return this.LIZ.getBeautifySegmentInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final List<String> Ei() {
        return VideoPublishEditModelExtKt.LJJIFFI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int Ej() {
        return VideoPublishEditModelExtKt.LJIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean El() {
        return this.LIZ.isFromCloudAlbum();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> En() {
        return this.LIZ.arTextList;
    }

    @Override // X.InterfaceC744940T3x
    public final int Eq() {
        return this.LIZ.autoEnhanceType;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Er() {
        return VideoPublishEditModelExtKt.LJJLIIIJLJLI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fj() {
        return VideoPublishEditModelExtKt.LJJZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fl() {
        return this.LIZ.isOriginTextMode();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fm() {
        return this.LIZ.isDynamicRecorder();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fn() {
        return this.LIZ.canvasSupportCut();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Fp() {
        return this.LIZ.hasSubtitle();
    }

    @Override // X.InterfaceC744940T3x
    public final String Fq() {
        return this.LIZ.ccVid;
    }

    @Override // X.InterfaceC744940T3x
    public final String Fr() {
        return this.LIZ.getImageTemplateId();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Gi() {
        return this.LIZ.isOpenForegroundPublish;
    }

    @Override // X.InterfaceC744940T3x
    public final String Gl() {
        return C0T69.LIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int Go() {
        return this.LIZ.publishStage;
    }

    @Override // X.InterfaceC744940T3x
    public final String Gp() {
        return VideoPublishEditModelExt.LJIIZILJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Gq() {
        return this.LIZ.propProvider;
    }

    @Override // X.InterfaceC744940T3x
    public final String Hj() {
        return EditPageModelExtension.LJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<Integer> Hl() {
        return this.LIZ.countDownModes;
    }

    @Override // X.InterfaceC744940T3x
    public final String Hp() {
        return this.LIZ.activityHashTagId;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Hr() {
        return this.LIZ.isEnableOptimizedRatioMask();
    }

    @Override // X.InterfaceC744940T3x
    public final String Ii() {
        return MobUtilsKt.LJJJLIIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final EffectPointModel Ij() {
        return this.LIZ.mTimeEffect;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Im() {
        return this.LIZ.hasRetake();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Io() {
        return this.LIZ.isDyliteTaskVideo();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ji() {
        return this.LIZ.isOwnVideo;
    }

    @Override // X.InterfaceC744940T3x
    public final String Jj() {
        return this.LIZ.textEffectIds;
    }

    @Override // X.InterfaceC744940T3x
    public final MultiEditVideoStatusRecordData Jn() {
        return this.LIZ.multiEditVideoRecordData;
    }

    @Override // X.InterfaceC744940T3x
    public final PublishExternalModel Jo() {
        return this.LIZ.publishExternalModel;
    }

    @Override // X.InterfaceC744940T3x
    public final int Jp() {
        return this.LIZ.screenBrightness;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Jq() {
        return this.LIZ.hasGrootSticker();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ke() {
        return this.LIZ.hasTextSticker();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kj() {
        return CommentUtils.LIZLLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kk() {
        return this.LIZ.isFromPastMemory();
    }

    @Override // X.InterfaceC744940T3x
    public final String Kl() {
        return this.LIZ.fromPropEffectId;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Km() {
        return this.LIZ.isBirthdayBlessMv();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kq() {
        return this.LIZ.isEditAwemeMode();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Kr() {
        return this.LIZ.isForegroundSuccess;
    }

    @Override // X.InterfaceC744940T3x
    public final int LIZ() {
        return MobUtilsKt.LJJJJLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final InteractStickerStruct LJ() {
        return this.LIZ.getFlashMobStruct();
    }

    @Override // X.InterfaceC744940T3x
    public final KtvRecordParam LJI() {
        return this.LIZ.ktvRecordParam;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIIJ() {
        return this.LIZ.isInCoverEditPage();
    }

    @Override // X.InterfaceC744940T3x
    public final int LJIIL() {
        return this.LIZ.mMusicEnd;
    }

    @Override // X.InterfaceC744940T3x
    public final CanvasVideoData LJIILIIL() {
        return this.LIZ.canvasVideoData;
    }

    @Override // X.InterfaceC744940T3x
    public final MvCreateVideoData LJIILJJIL() {
        return this.LIZ.mvCreateVideoData;
    }

    @Override // X.InterfaceC744940T3x
    public final String LJIILL() {
        return this.LIZ.imStoryToUserId;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIJ() {
        return this.LIZ.fromDraft();
    }

    @Override // X.InterfaceC744940T3x
    public final AspectRatioData LJIJI() {
        return this.LIZ.aspectRatioContext;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIJJ() {
        return this.LIZ.isKtvMode();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIJJLI() {
        return this.LIZ.isUseMultiEdit();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJIL() {
        return VideoPublishEditModelExtKt.LJJLIIIJLLLLLLLZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final InteractStickerStruct LJJ() {
        return this.LIZ.getHashtagStruct();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJJI() {
        return this.LIZ.isTextMode;
    }

    @Override // X.InterfaceC744940T3x
    public final CompileProbeResult LJJII() {
        return this.LIZ.compileProbeResult;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJJIIJ() {
        return this.LIZ.isDuet();
    }

    @Override // X.InterfaceC744940T3x
    public final ChallengeCenter LJJIIZ() {
        return this.LIZ.getChallengeCenter();
    }

    @Override // X.InterfaceC744940T3x
    public final InfoStickerModel LJJIIZI() {
        return this.LIZ.infoStickerModel;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJJIJIIJI() {
        return this.LIZ.isStickPointMode();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LLIIIL() {
        return this.LIZ.isVertical;
    }

    @Override // X.InterfaceC744940T3x
    public final String Le() {
        return this.LIZ.plusIconType;
    }

    @Override // X.InterfaceC744940T3x
    public final List<AIEffectCaptionModel> Lj() {
        return this.LIZ.aiEffectCaptionModelList;
    }

    @Override // X.InterfaceC744940T3x
    public final int Lq() {
        return this.LIZ.getRecordBgmDelay();
    }

    @Override // X.InterfaceC744940T3x
    public final String Lr() {
        return this.LIZ.mCurFilterIds;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Mi() {
        return VideoPublishEditModelExt.LJJLIIIIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Mk() {
        return this.LIZ.aiUploadEntrance;
    }

    @Override // X.InterfaceC744940T3x
    public final String Mn() {
        return this.LIZ.getLvPreviousByUpload();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Mo() {
        return this.LIZ.isGreenScreen();
    }

    @Override // X.InterfaceC744940T3x
    public final String Mq() {
        return this.LIZ.getMusicOrigin();
    }

    @Override // X.InterfaceC744940T3x
    public final List<SlideGenericTemplateModel> Nj() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Nk() {
        return this.LIZ.isCropVideo;
    }

    @Override // X.InterfaceC744940T3x
    public final String Nm() {
        return this.LIZ.getLvFunctionByUpload();
    }

    @Override // X.InterfaceC744940T3x
    public final String Nn() {
        return this.LIZ.getPublishMusicId();
    }

    @Override // X.InterfaceC744940T3x
    public final int No() {
        return this.LIZ.mHardEncode;
    }

    @Override // X.InterfaceC744940T3x
    public final String Nq() {
        return this.LIZ.getUploadProductName();
    }

    @Override // X.InterfaceC744940T3x
    public final ExtractFramesModel Oj() {
        return this.LIZ.extractFramesModel;
    }

    @Override // X.InterfaceC744940T3x
    public final String On() {
        return this.LIZ.mId3Author;
    }

    @Override // X.InterfaceC744940T3x
    public final int Oo() {
        return PublishMob.LJIILIIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Op() {
        return this.LIZ.propZipSize;
    }

    @Override // X.InterfaceC744940T3x
    public final String Oq() {
        return this.LIZ.shopDraftId;
    }

    @Override // X.InterfaceC744940T3x
    public final String Or() {
        return C749600TLv.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String Pj() {
        return VideoPublishEditModelExt.LJIJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final EditOriginTextModel Pn() {
        return this.LIZ.getOriginTextModel();
    }

    @Override // X.InterfaceC744940T3x
    public final LivePhotoDraftModel Po() {
        return this.LIZ.getLivePhotoDraftModel();
    }

    @Override // X.InterfaceC744940T3x
    public final float Pr() {
        return this.LIZ.getVideoCoverStartTimeInSeconds();
    }

    @Override // X.InterfaceC744940T3x
    public final String Qj() {
        return this.LIZ.textTypes;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qk() {
        return this.LIZ.isSaveLocalWithWaterMark();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qm() {
        return this.LIZ.isAvatarStory();
    }

    @Override // X.InterfaceC744940T3x
    public final String Qo() {
        return this.LIZ.mId3Album;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qp() {
        return this.LIZ.isAutoUseProp();
    }

    @Override // X.InterfaceC744940T3x
    public final List<TextExtraStruct> Qq() {
        return this.LIZ.getStructList();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qr() {
        return this.LIZ.isDuetSing();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Rj() {
        return this.LIZ.isImportHasSound();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Rk() {
        return VideoPublishEditModelExtKt.LJLJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final Map<String, String> Rm() {
        return this.LIZ.getPublishTrackJson();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Rq() {
        return C719710S4w.LIZIZ(this);
    }

    @Override // X.InterfaceC744940T3x
    public final LowQualityModel Sj() {
        return this.LIZ.lowQualityModel;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Sm() {
        return this.LIZ.isSmartMovieType();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Sq() {
        return this.LIZ.enableMusicSyncMode();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ti() {
        return this.LIZ.hasInfoStickers();
    }

    @Override // X.InterfaceC744940T3x
    public final String Tj() {
        return VideoPublishEditModelExtKt.LJJJJIZL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Tn() {
        return C0TLE.LIZJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final float Tq() {
        return this.LIZ.mRecordVideoSelectedFilterIntensity;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ui() {
        return this.LIZ.formatCameraLensInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Um() {
        return LJFF();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Un() {
        return this.LIZ.autoEnhanceOn;
    }

    @Override // X.InterfaceC744940T3x
    public final int Uq() {
        return this.LIZ.mRecordVideoSelectedFilterIndex;
    }

    @Override // X.InterfaceC744940T3x
    public final CutSameEditData Vj() {
        return this.LIZ.getCutSameEditData();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<ImportVideoInfo> Vk() {
        return this.LIZ.importInfoList;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Vl() {
        return this.LIZ.getShowAnchor();
    }

    @Override // X.InterfaceC744940T3x
    public final int Vn() {
        return this.LIZ.commentSettings();
    }

    @Override // X.InterfaceC744940T3x
    public final Map<String, Object> Vp() {
        return this.LIZ.metadataMap;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Vr() {
        return this.LIZ.isRealDraft();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Wm() {
        return this.LIZ.isOriginUsedMusic;
    }

    @Override // X.InterfaceC744940T3x
    public final String Wn() {
        return VideoPublishEditModelExtKt.LJJIIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Wo() {
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final int Wp() {
        return this.LIZ.getNewVersion();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Xj() {
        return this.LIZ.isUploadVideo();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> Xq() {
        return this.LIZ.getVcVoiceIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final EditBeautifySegmentInfo Xr() {
        return this.LIZ.getEditBeautifySegmentInfo();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Yi() {
        return this.LIZ.isMetaDataUpload();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<MediaModel> Yj() {
        return this.LIZ.smartMovieSelectedMedia;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Yk() {
        return this.LIZ.getHasRecordGrootData();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zi() {
        return this.LIZ.isPhotoMvMusic;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zk() {
        return this.LIZ.shouldUploadOriginalSound();
    }

    @Override // X.InterfaceC744940T3x
    public final Pair<String, Integer> Zl() {
        return C711590Row.LIZIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zn() {
        return this.LIZ.mDurationMode;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Zp() {
        return this.LIZ.isScanObject();
    }

    @Override // X.InterfaceC744940T3x
    public final String Zr() {
        return VideoPublishEditModelExtKt.LJJIJIIJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String al() {
        return this.LIZ.getRemoteVideoScene();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean an() {
        return this.LIZ.isFromDraftRemindDialog;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ap() {
        return VideoPublishEditModelExt.LJJJJJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String aq() {
        return this.LIZ.mId3Title;
    }

    @Override // X.InterfaceC744940T3x
    public final String ar() {
        return VideoPublishEditModelExtKt.LJJIJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final ClientCherEffectParam bl() {
        return this.LIZ.veCherEffectParam;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean bm() {
        return C748080TFz.LJIIL(this.LIZ, false);
    }

    @Override // X.InterfaceC744940T3x
    public final String bn() {
        return this.LIZ.getPropSearchParams();
    }

    @Override // X.InterfaceC744940T3x
    public final String bo() {
        return MobUtilsKt.LJJJJZI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean bq() {
        return VideoPublishEditModelExtKt.LJLIIIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final PublishPitayaResult bs() {
        return this.LIZ.getPublishPitayaResult();
    }

    @Override // X.InterfaceC744940T3x
    public final SlideGenericTemplateModel cj() {
        return this.LIZ.getSlideGenericTemplateModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String cn() {
        return this.LIZ.mCurFilterLabels;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean cq() {
        return this.LIZ.isSyncToDaily;
    }

    @Override // X.InterfaceC744940T3x
    public final SlideImageTemplateModel cr() {
        return this.LIZ.getSlideImageTemplateModel();
    }

    @Override // X.InterfaceC744940T3x
    public final MvMobData dm() {
        return this.LIZ.mvMobData;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean dq() {
        return this.LIZ.isHasModelEdited();
    }

    @Override // X.InterfaceC744940T3x
    public final String dr() {
        return this.LIZ.mTanningLabels;
    }

    @Override // X.InterfaceC744940T3x
    public final String ds() {
        return VideoPublishEditModelExtKt.LJJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void ej() {
        PrivacyPermissionService.LIZIZ.checkPublishPermission(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String el() {
        return this.LIZ.mReshapeLabels;
    }

    @Override // X.InterfaceC744940T3x
    public final int en() {
        return this.LIZ.getCoordinateCount();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean eq() {
        return this.LIZ.useSmartCompile;
    }

    @Override // X.InterfaceC744940T3x
    public final String fj() {
        return VideoPublishEditModelExtKt.LJJIIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<EffectPointModel> fk() {
        return this.LIZ.mEffectList;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean fl() {
        return this.LIZ.hasStickers();
    }

    @Override // X.InterfaceC744940T3x
    public final MultiEditVideoRecordData fo() {
        return this.LIZ.getCurMultiEditVideoRecordData();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean fp() {
        return VideoPublishEditModelExtKt.LJLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String fq() {
        return this.LIZ.mEyesLabels;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean fs() {
        return this.LIZ.musicSyncMode();
    }

    @Override // X.InterfaceC744940T3x
    public final UrlModel getAudioTrack() {
        return this.LIZ.audioTrack;
    }

    @Override // X.InterfaceC744940T3x
    public final String getAwemeId() {
        return this.LIZ.awemeId;
    }

    @Override // X.InterfaceC744940T3x
    public final int getAwemeType() {
        return VideoPublishEditModelExtKt.LJIIZILJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final int getCamera() {
        return this.LIZ.getCamera();
    }

    @Override // X.InterfaceC744940T3x
    public final String getCameraType() {
        return this.LIZ.cameraType;
    }

    @Override // X.InterfaceC744940T3x
    public final String getCity() {
        return this.LIZ.getCity();
    }

    @Override // X.InterfaceC744940T3x
    public final CommentVideoModel getCommentVideoModel() {
        return this.LIZ.commentVideoModel;
    }

    @Override // X.InterfaceC744940T3x
    public final String getContentSource() {
        return VideoPublishEditModelExtKt.LJIJJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getContentType() {
        return VideoPublishEditModelExtKt.LJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getContributionHotSpot() {
        return this.LIZ.contributionHotSpot;
    }

    @Override // X.InterfaceC744940T3x
    public final String getConversationId() {
        return this.LIZ.conversationId;
    }

    @Override // X.InterfaceC744940T3x
    public final Chapter getDraftChapter() {
        return this.LIZ.getDraftChapter();
    }

    @Override // X.InterfaceC744940T3x
    public final String getLatitude() {
        return this.LIZ.latitude;
    }

    @Override // X.InterfaceC744940T3x
    public final String getLongitude() {
        return this.LIZ.getLongitude();
    }

    @Override // X.InterfaceC744940T3x
    public final String getMicroAppId() {
        return this.LIZ.microAppId;
    }

    @Override // X.InterfaceC744940T3x
    public final MicroAppModel getMicroAppModel() {
        return this.LIZ.microAppModel;
    }

    @Override // X.InterfaceC744940T3x
    public final AVMusic getMusic() {
        return this.LIZ.music;
    }

    @Override // X.InterfaceC744940T3x
    public final float getMusicVolume() {
        return this.LIZ.musicVolume;
    }

    @Override // X.InterfaceC744940T3x
    public final NleCoverEditDraftModel getNleCoverEditDraftModel() {
        return this.LIZ.getNleCoverEditDraftModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String getNleData() {
        return this.LIZ.getNleData();
    }

    @Override // X.InterfaceC744940T3x
    public final String getOriginalResolution() {
        return EditPageModelExtension.LJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final PoiIndirect getPoiIndirect() {
        return this.LIZ.poiIndirect;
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
        return this.LIZ.getStickers();
    }

    @Override // X.InterfaceC744940T3x
    public final AVChallenge getRecordChallenge() {
        return this.LIZ.getRecordChallenge();
    }

    @Override // X.InterfaceC744940T3x
    public final String getSentenceId() {
        return this.LIZ.sentenceId;
    }

    @Override // X.InterfaceC744940T3x
    public final String getShareFromKey() {
        return VideoPublishEditModelExtKt.LJJJJL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getShareFromType() {
        return VideoPublishEditModelExtKt.LJJJJLI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final EditShareModel getShareModel() {
        return this.LIZ.getShareModel();
    }

    @Override // X.InterfaceC744940T3x
    public final String getSpeed() {
        return this.LIZ.getSpeed();
    }

    @Override // X.InterfaceC744940T3x
    public final String getStickerType() {
        return VideoPublishEditModelExtKt.LJJJLIIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getTabName() {
        return VideoPublishEditModelExtKt.LJJJLZIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String getTagId() {
        return this.LIZ.tagId;
    }

    @Override // X.InterfaceC744940T3x
    public final String getUploadId() {
        return C0TRM.LJIIJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final AudioEffectParam getVeAudioEffectParam() {
        return this.LIZ.veAudioEffectParam;
    }

    @Override // X.InterfaceC744940T3x
    public final float getVideoCoverStartTimeInMilliseconds() {
        return this.LIZ.getVideoCoverStartTimeInMilliseconds();
    }

    @Override // X.InterfaceC744940T3x
    public final float getVideoCoverStartTimeInSeconds() {
        return this.LIZ.getVideoCoverStartTimeInSeconds();
    }

    @Override // X.InterfaceC744940T3x
    public final int getVideoLength() {
        return this.LIZ.getVideoLength();
    }

    @Override // X.InterfaceC744940T3x
    public final VideoSyncStruct getVideoSyncStruct() {
        return this.LIZ.videoSyncStruct;
    }

    @Override // X.InterfaceC744940T3x
    public final float getVoiceVolume() {
        return this.LIZ.voiceVolume;
    }

    @Override // X.InterfaceC744940T3x
    public final String gj() {
        return VideoPublishEditModelExt.LJJJZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gk() {
        return VideoPublishEditModelExtKt.LLD(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final AnchorNoteModel gl() {
        return this.LIZ.getAnchorNoteModel();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gn() {
        return this.LIZ.shouldHideInMyWorksFromComment();
    }

    @Override // X.InterfaceC744940T3x
    public final ReactionParams gp() {
        return this.LIZ.getReactionParams();
    }

    @Override // X.InterfaceC744940T3x
    public final String gr() {
        return UploadInfoHelper.LJIILJJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean gs() {
        return this.LIZ.isOnlySeeOne;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hasLegalChapter() {
        return this.LIZ.hasLegalChapter();
    }

    @Override // X.InterfaceC744940T3x
    public final String hj() {
        return VideoPublishEditModelExtKt.LJJIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String hn() {
        return this.LIZ.getLocalTempPath();
    }

    @Override // X.InterfaceC744940T3x
    public final String hp() {
        return this.LIZ.getFirstQuickShareToStoryCreationId();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> i9() {
        return this.LIZ.cameraLensInfo;
    }

    @Override // X.InterfaceC744940T3x
    /* renamed from: if */
    public final MainBusinessContext mo15if() {
        return this.LIZ.getMainBusinessContext();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ik() {
        return VideoPublishEditModelExtKt.LJJLJLI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ip() {
        return this.LIZ.isBackgroundStory();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean iq() {
        return this.LIZ.isCommerceShowOffVideo();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ir() {
        return VideoPublishEditModelExtKt.LJII(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isFromCrash() {
        return this.LIZ.isFromCrash();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isImageEditMode() {
        return this.LIZ.isImageEditMode();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isLongVideo() {
        return this.LIZ.isLongVideo();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isMvThemeVideoType() {
        return this.LIZ.isMvThemeVideoType();
    }

    @Override // X.InterfaceC744940T3x
    public final int isPrivate() {
        return this.LIZ.isPrivate();
    }

    @Override // X.InterfaceC744940T3x
    public final GrootStickerModel jf() {
        return this.LIZ.grootStickerModel;
    }

    @Override // X.InterfaceC744940T3x
    public final int jj() {
        return VideoPublishEditModelExtKt.LJJJJLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean jq() {
        return this.LIZ.fromImageEditingActivity();
    }

    @Override // X.InterfaceC744940T3x
    public final String jr() {
        return this.LIZ.getCustomizedPropIds();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean kf() {
        return this.LIZ.isCutSameVideoType();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean kj() {
        return this.LIZ.remoteVideoCanSkipUpload();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean km() {
        return this.LIZ.isQuickShareToStoryPublish();
    }

    @Override // X.InterfaceC744940T3x
    public final String ko() {
        return this.LIZ.mVideoSegmentsDesc;
    }

    @Override // X.InterfaceC744940T3x
    public final int kp() {
        return this.LIZ.getVideoEditorType();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<TimeSpeedModelExtension> kq() {
        return this.LIZ.getAllSegment();
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> kr() {
        return this.LIZ.getTtsVoiceIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final int ks() {
        return SynthesisSettingsResolverKt.LJFF(this);
    }

    @Override // X.InterfaceC744940T3x
    public final HashMap<String, String> ln() {
        return this.LIZ.getEcVideoArgs();
    }

    @Override // X.InterfaceC744940T3x
    public final String lp() {
        return VideoPublishEditModelExtKt.LJJIJIIJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String lr() {
        return this.LIZ.getDynamicRecorderPoiId();
    }

    @Override // X.InterfaceC744940T3x
    public final int ls() {
        return this.LIZ.segmentCounts();
    }

    @Override // X.InterfaceC744940T3x
    public final String mf() {
        return this.LIZ.propProvider;
    }

    @Override // X.InterfaceC744940T3x
    public final String mo() {
        return this.LIZ.fromPropEffectParentId;
    }

    @Override // X.InterfaceC744940T3x
    public final List<AVChallenge> nf() {
        return this.LIZ.getChallenges();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean no() {
        return this.LIZ.isCanvasVideo();
    }

    @Override // X.InterfaceC744940T3x
    public final String np() {
        return VideoPublishEditModelExtKt.LJJIJIIJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nq() {
        return this.LIZ.hasReadTextAudio();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean of() {
        return this.LIZ.isQuickShareToEditPage();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean oj() {
        return this.LIZ.containsHDRVideo;
    }

    @Override // X.InterfaceC744940T3x
    public final AVUploadMiscInfoStruct ol() {
        return this.LIZ.uploadMiscInfoStruct;
    }

    @Override // X.InterfaceC744940T3x
    public final void om() {
        Intrinsics.checkNotNullParameter(this.LIZ, "<this>");
    }

    @Override // X.InterfaceC744940T3x
    public final int or() {
        return this.LIZ.getDraftSaveFrom();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean pj() {
        return this.LIZ.hasEditStickerTime();
    }

    @Override // X.InterfaceC744940T3x
    public final QuestionInfoModel pk() {
        return this.LIZ.questionInfoModel;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean pn() {
        return VideoPublishEditModelExtKt.LJLIIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean pp() {
        return VideoPublishEditModelExtKt.LJJZZI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final GrootModelResultStruct<GrootDetailInfoStruct> ps() {
        return this.LIZ.grootModelResultStructFromSmartScan;
    }

    @Override // X.InterfaceC744940T3x
    public final String qf() {
        return this.LIZ.getMainBusinessData();
    }

    @Override // X.InterfaceC744940T3x
    public final String qk() {
        return this.LIZ.mStickerTabTypes;
    }

    @Override // X.InterfaceC744940T3x
    public final int ql() {
        return this.LIZ.editTextStickerCount();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qn() {
        return this.LIZ.hasFlashMobReadAudio();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qo() {
        return this.LIZ.isQuickSavePrivate();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean qr() {
        return this.LIZ.publishFromLiveHighLight();
    }

    @Override // X.InterfaceC744940T3x
    public final void rj() {
        PrivacyPermissionService.LIZIZ.initAdvanceSettingsIfNeed(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean rk() {
        return this.LIZ.isSyntheticHardEncode;
    }

    @Override // X.InterfaceC744940T3x
    public final EditPageSlideEffectMobModel rl() {
        return this.LIZ.getEditPageSlideEffectMobModel();
    }

    @Override // X.InterfaceC744940T3x
    public final int rn() {
        return C0TRM.LJIIJJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final List<AVMusic> rq() {
        return this.LIZ.musicSyncMusicList;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean sk() {
        return this.LIZ.isCutSamePage();
    }

    @Override // X.InterfaceC744940T3x
    public final ImageTemplateModel sl() {
        return this.LIZ.getImageTemplateModel();
    }

    @Override // X.InterfaceC744940T3x
    public final UploadNewMomentInfo sm() {
        return new UploadNewMomentInfo(0);
    }

    @Override // X.InterfaceC744940T3x
    public final String so() {
        return this.LIZ.poiAwemeTag;
    }

    @Override // X.InterfaceC744940T3x
    public final MultiSegmentPropExtra sq() {
        return this.LIZ.multiSegmentPropClipsInfo;
    }

    @Override // X.InterfaceC744940T3x
    public final Creation sr() {
        return this.LIZ.getCreation();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tf() {
        return this.LIZ.isRetakeVideo();
    }

    @Override // X.InterfaceC744940T3x
    public final String tj() {
        return this.LIZ.getDynamicRecorderLastItemId();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tl() {
        return this.LIZ.publishFromLiveCommerceHighLight();
    }

    @Override // X.InterfaceC744940T3x
    public final void tn() {
        this.LIZ.setMusicPath(null);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean tq() {
        return VideoPublishEditModelExt.LJJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String tr() {
        return this.LIZ.fromCustomizedPropId;
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> uj() {
        return this.LIZ.messageBubbleTexts;
    }

    @Override // X.InterfaceC744940T3x
    public final int ul() {
        return EditPageModelExtension.LIZLLL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String uo() {
        return this.LIZ.getDiyTypes();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean uq() {
        return C0TKQ.LIZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean ur() {
        return this.LIZ.hasOriginalSound();
    }

    @Override // X.InterfaceC744940T3x
    public final int videoHeight() {
        return this.LIZ.videoHeight();
    }

    @Override // X.InterfaceC744940T3x
    public final int videoWidth() {
        return this.LIZ.videoWidth();
    }

    @Override // X.InterfaceC744940T3x
    public final String vj() {
        return this.LIZ.getDescriptionByUpload();
    }

    @Override // X.InterfaceC744940T3x
    public final String vm() {
        return this.LIZ.getEffectFieldInPublishType();
    }

    @Override // X.InterfaceC744940T3x
    public final AppletXiguaPublishSaveInfo vo() {
        return this.LIZ.appletXiguaPublishSaveInfo;
    }

    @Override // X.InterfaceC744940T3x
    public final String vp() {
        return this.LIZ.getVideoRemoteVid();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean wj() {
        return this.LIZ.isSaveLocal();
    }

    @Override // X.InterfaceC744940T3x
    public final int xj() {
        return this.LIZ.mentionEditTextLength;
    }

    @Override // X.InterfaceC744940T3x
    public final ArrayList<String> xk() {
        return this.LIZ.getTtsVoiceRefIDs();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean xm() {
        return VideoPublishEditModelExtKt.LJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean xn() {
        return VideoPublishEditModelExt.LJJJJZ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final Map<String, String> xo() {
        return this.LIZ.getSmartVideoExtra();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean xq() {
        return this.LIZ.isRetryPublish;
    }

    @Override // X.InterfaceC744940T3x
    public final String yj() {
        return this.LIZ.getMetadataSpeed();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yn() {
        return this.LIZ.isHasModelEdited();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yo() {
        return this.LIZ.isBackgroundPublish;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean yq() {
        return this.LIZ.isFromTeenPublish;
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
    public final String zl() {
        return this.LIZ.imEntrance;
    }

    @Override // X.InterfaceC744940T3x
    public final String zn() {
        return this.LIZ.mSmoothSkinLabels;
    }

    @Override // X.InterfaceC744940T3x
    public final int zo() {
        return this.LIZ.editInfoStickerCount();
    }

    @Override // X.InterfaceC744940T3x
    public final void zp() {
        Intrinsics.checkNotNullParameter(this.LIZ, "<this>");
    }

    @Override // X.InterfaceC744940T3x
    public final String Bq() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // X.InterfaceC744940T3x
    public final String Do() {
        XiguaVideoSyncHelper xiguaVideoSyncHelper = XiguaVideoSyncHelper.LIZ;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        xiguaVideoSyncHelper.getClass();
        return XiguaVideoSyncHelper.LJII(videoPublishEditModel);
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Eo() {
        return getPublishModel().getChapterRecommendSource();
    }

    @Override // X.InterfaceC744940T3x
    public final String Gj() {
        return C702660RaX.LIZIZ(this.LIZ.aspectRatioContext.getAspectRatioRatioTag(), this.LIZ);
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
    public final String Iq() {
        return C702660RaX.LIZ(this.LIZ.aspectRatioContext.getAspectRatioRatioTag());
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
    public final void Kn() {
        PrivacyPermissionService.LIZIZ.logPrivacyPermission("Publishing", this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String LJII() {
        String videoResolution = this.LIZ.getVideoResolution();
        Intrinsics.checkNotNullExpressionValue(videoResolution, "getVideoResolution(...)");
        return videoResolution;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer LJIIIZ() {
        return Integer.valueOf(this.LIZ.mWatermarkVideoHeight);
    }

    @Override // X.InterfaceC744940T3x
    public final String LJIIJJI() {
        String stickers = this.LIZ.getStickers();
        if (stickers == null) {
            return "";
        }
        return stickers;
    }

    @Override // X.InterfaceC744940T3x
    public final int LJIIZILJ() {
        EditPreviewInfo previewInfo = this.LIZ.getPreviewInfo();
        if (previewInfo == null) {
            return 0;
        }
        return EditPageModelExtension.LJIILIIL(previewInfo, false);
    }

    @Override // X.InterfaceC744940T3x
    public final EditMusicModel LJJIFFI() {
        EditMusicModel editMusicModel = this.LIZ.getEditMusicModel();
        Intrinsics.checkNotNullExpressionValue(editMusicModel, "getEditMusicModel(...)");
        return editMusicModel;
    }

    @Override // X.InterfaceC744940T3x
    public final String LJJIII() {
        String strVideoPath = this.LIZ.videoPath();
        Intrinsics.checkNotNullExpressionValue(strVideoPath, "videoPath(...)");
        return strVideoPath;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ll() {
        String propSelectFrom = this.LIZ.getPropSelectFrom();
        if (propSelectFrom == null) {
            return "";
        }
        return propSelectFrom;
    }

    @Override // X.InterfaceC744940T3x
    public final String Lm() {
        String ttsLokiIds = this.LIZ.getTtsLokiIds(false);
        Intrinsics.checkNotNullExpressionValue(ttsLokiIds, "getTtsLokiIds(...)");
        return ttsLokiIds;
    }

    @Override // X.InterfaceC744940T3x
    public final String Lo() {
        List<TextExtraStruct> structList = this.LIZ.getStructList();
        if (structList != null) {
            return C413901cU.LIZ(structList);
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ol() {
        String infoStickerFrom = this.LIZ.getInfoStickerFrom();
        Intrinsics.checkNotNullExpressionValue(infoStickerFrom, "getInfoStickerFrom(...)");
        return infoStickerFrom;
    }

    @Override // X.InterfaceC744940T3x
    public final EditImportModel Om() {
        EditImportModel editImportModel = this.LIZ.getEditImportModel();
        Intrinsics.checkNotNullExpressionValue(editImportModel, "getEditImportModel(...)");
        return editImportModel;
    }

    @Override // X.InterfaceC744940T3x
    public final EditDuetModel Pq() {
        EditDuetModel editDuetModel = this.LIZ.getEditDuetModel();
        Intrinsics.checkNotNullExpressionValue(editDuetModel, "getEditDuetModel(...)");
        return editDuetModel;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Qn() {
        Boolean isFromAppletPublish = this.LIZ.isFromAppletPublish;
        Intrinsics.checkNotNullExpressionValue(isFromAppletPublish, "isFromAppletPublish");
        return isFromAppletPublish.booleanValue();
    }

    @Override // X.InterfaceC744940T3x
    public final String Ro() {
        String effectFieldInEditType = this.LIZ.getEffectFieldInEditType();
        Intrinsics.checkNotNullExpressionValue(effectFieldInEditType, "getEffectFieldInEditType(...)");
        return effectFieldInEditType;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer Rp() {
        return getPublishModel().getRecommendChapterApplyStatus();
    }

    @Override // X.InterfaceC744940T3x
    public final List<ScanInteractionStruct> Si() {
        List<ScanInteractionStruct> animalOrPlantScanStickers = this.LIZ.getAnimalOrPlantScanStickers();
        Intrinsics.checkNotNullExpressionValue(animalOrPlantScanStickers, "getAnimalOrPlantScanStickers(...)");
        return animalOrPlantScanStickers;
    }

    @Override // X.InterfaceC744940T3x
    public final String Sn() {
        String autoEnhanceTypeMob = this.LIZ.getAutoEnhanceTypeMob();
        Intrinsics.checkNotNullExpressionValue(autoEnhanceTypeMob, "getAutoEnhanceTypeMob(...)");
        return autoEnhanceTypeMob;
    }

    @Override // X.InterfaceC744940T3x
    public final String Tk() {
        String str = this.LIZ.recordFilterEnterMethod;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final Boolean Tr() {
        return this.LIZ.getCaptionModel().isMandarinTranslation();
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
    public final String Ul() {
        return String.valueOf(this.LIZ.getDraftChapterSize());
    }

    @Override // X.InterfaceC744940T3x
    public final String Uo() {
        String outputFile = this.LIZ.getOutputFile();
        if (outputFile == null) {
            return "";
        }
        return outputFile;
    }

    @Override // X.InterfaceC744940T3x
    public final FilterModel Vm() {
        FilterModel filterModelDataSnapshot = this.LIZ.getFilterModel().dataSnapshot();
        Intrinsics.checkNotNullExpressionValue(filterModelDataSnapshot, "dataSnapshot(...)");
        return filterModelDataSnapshot;
    }

    @Override // X.InterfaceC744940T3x
    public final AdvanceEditorModel Vq() {
        AdvanceEditorModel advanceEditorModel = this.LIZ.getAdvanceEditorModel();
        Intrinsics.checkNotNullExpressionValue(advanceEditorModel, "getAdvanceEditorModel(...)");
        return advanceEditorModel;
    }

    @Override // X.InterfaceC744940T3x
    public final Boolean Wj() {
        return Boolean.valueOf(this.LIZ.isMomentVideo());
    }

    @Override // X.InterfaceC744940T3x
    public final String Yn() {
        VideoPublishEditModel model = this.LIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        return C0RLA.LIZ(model.getAllSegment());
    }

    @Override // X.InterfaceC744940T3x
    public final String Yq() {
        String isDefaultProp = this.LIZ.isDefaultProp;
        Intrinsics.checkNotNullExpressionValue(isDefaultProp, "isDefaultProp");
        return isDefaultProp;
    }

    @Override // X.InterfaceC744940T3x
    public final String Zo() {
        return this.LIZ.getEditReportModel().getMvDetailType();
    }

    @Override // X.InterfaceC744940T3x
    public final String aj() {
        String selectVoiceTab;
        AudioEffectParam audioEffectParam = this.LIZ.veAudioEffectParam;
        if (audioEffectParam == null || (selectVoiceTab = audioEffectParam.getSelectVoiceTab()) == null) {
            return "";
        }
        return selectVoiceTab;
    }

    @Override // X.InterfaceC744940T3x
    public final C0SFV bk() {
        return C2268221DjV.LIZ().LJIIZILJ().LJJIIJZLJL(this.LIZ, false);
    }

    @Override // X.InterfaceC744940T3x
    public final String br() {
        String str = this.LIZ.pic2VideoSource;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final CaptionModel ck() {
        CaptionModel captionModel = this.LIZ.getCaptionModel();
        Intrinsics.checkNotNullExpressionValue(captionModel, "getCaptionModel(...)");
        return captionModel;
    }

    @Override // X.InterfaceC744940T3x
    public final String dn() {
        return this.LIZ.getCaptionModel().getTranslationLanguage();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean er() {
        Pattern pattern = C0TJP.LIZ;
        return C0TJP.LIZJ(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final BeautyModel getBeautyModel() {
        BeautyModel beautyModel = this.LIZ.getBeautyModel();
        Intrinsics.checkNotNullExpressionValue(beautyModel, "getBeautyModel(...)");
        return beautyModel;
    }

    @Override // X.InterfaceC744940T3x
    public final CommerceModel getCommerceModel() {
        CommerceModel commerceModel = this.LIZ.getCommerceModel();
        Intrinsics.checkNotNullExpressionValue(commerceModel, "getCommerceModel(...)");
        return commerceModel;
    }

    @Override // X.InterfaceC744940T3x
    public final CoverPublishModel getCoverPublishModel() {
        CoverPublishModel coverPublishModel = this.LIZ.getCoverPublishModel();
        Intrinsics.checkNotNullExpressionValue(coverPublishModel, "getCoverPublishModel(...)");
        return coverPublishModel;
    }

    @Override // X.InterfaceC744940T3x
    public final EditChallengeModel getEditChallengeModel() {
        EditChallengeModel editChallengeModel = this.LIZ.getEditChallengeModel();
        Intrinsics.checkNotNullExpressionValue(editChallengeModel, "getEditChallengeModel(...)");
        return editChallengeModel;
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
    public final FeatureConfig getFeatureConfig() {
        Creation creation = this.LIZ.getCreation();
        if (creation != null) {
            return creation.getFeatureConfig();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final String getHotSpotSentence() {
        String str = this.LIZ.hotSpotSentence;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final String getHotSpotTag() {
        String str = this.LIZ.hotSpotTag;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final String getInfoStickerList() {
        String infoStickerList = this.LIZ.getInfoStickerList();
        Intrinsics.checkNotNullExpressionValue(infoStickerList, "getInfoStickerList(...)");
        return infoStickerList;
    }

    @Override // X.InterfaceC744940T3x
    public final String getMusicId() {
        String str = this.LIZ.musicId;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final String getPrePage() {
        String performancePrePage = this.LIZ.performancePrePage;
        Intrinsics.checkNotNullExpressionValue(performancePrePage, "performancePrePage");
        return performancePrePage;
    }

    @Override // X.InterfaceC744940T3x
    public final PublishModel getPublishModel() {
        PublishModel publishModel = this.LIZ.getPublishModel();
        Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
        return publishModel;
    }

    @Override // X.InterfaceC744940T3x
    public final QuickStoryModel getQuickStoryModel() {
        QuickStoryModel quickStoryModel = this.LIZ.getQuickStoryModel();
        Intrinsics.checkNotNullExpressionValue(quickStoryModel, "getQuickStoryModel(...)");
        return quickStoryModel;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer getSmartVideoType() {
        return Integer.valueOf(this.LIZ.getSmartVideoType());
    }

    @Override // X.InterfaceC744940T3x
    public final SocialData getSocialData() {
        SocialData socialData = this.LIZ.getSocialData();
        Intrinsics.checkNotNullExpressionValue(socialData, "getSocialData(...)");
        return socialData;
    }

    @Override // X.InterfaceC744940T3x
    public final TranscodingModel go() {
        TranscodingModel transcodingModel = this.LIZ.getTranscodingModel();
        Intrinsics.checkNotNullExpressionValue(transcodingModel, "getTranscodingModel(...)");
        return transcodingModel;
    }

    @Override // X.InterfaceC744940T3x
    public final String gq() {
        String str = this.LIZ.isDefaultContent;
        if (str == null) {
            return "0";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hs() {
        Boolean boolHasThirdPartyTemplate = this.LIZ.hasThirdPartyTemplate();
        Intrinsics.checkNotNullExpressionValue(boolHasThirdPartyTemplate, "hasThirdPartyTemplate(...)");
        return boolHasThirdPartyTemplate.booleanValue();
    }

    @Override // X.InterfaceC744940T3x
    public final EditScanModel is() {
        EditScanModel editScanModel = this.LIZ.getEditScanModel();
        Intrinsics.checkNotNullExpressionValue(editScanModel, "getEditScanModel(...)");
        return editScanModel;
    }

    @Override // X.InterfaceC744940T3x
    public final Boolean isMuted() {
        return Boolean.valueOf(this.LIZ.isMuted);
    }

    @Override // X.InterfaceC744940T3x
    public final String jk() {
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = this.LIZ.uploadMiscInfoStruct;
        if (aVUploadMiscInfoStruct == null) {
            return "";
        }
        String str = aVUploadMiscInfoStruct.mvThemeId;
        Intrinsics.checkNotNull(str);
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final String kk() {
        String strLJJIJIL = VideoPublishEditModelExtKt.LJJIJIL(this.LIZ);
        if (strLJJIJIL == null) {
            return "";
        }
        return strLJJIJIL;
    }

    @Override // X.InterfaceC744940T3x
    public final Integer kn() {
        return Integer.valueOf(this.LIZ.syncToutiaoStatus);
    }

    @Override // X.InterfaceC744940T3x
    public final Integer lf() {
        return Integer.valueOf(this.LIZ.mWatermarkVideoWidth);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean lj() {
        return C2268221DjV.LIZ().LJIIZILJ().LJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String lo() {
        MvMobData mvMobData = this.LIZ.mvMobData;
        if (mvMobData != null) {
            return mvMobData.getMvTab();
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean nl() {
        return !this.LIZ.isImageEditMode();
    }

    @Override // X.InterfaceC744940T3x
    public final String pf() {
        String editEffectList = this.LIZ.getEditEffectList();
        Intrinsics.checkNotNullExpressionValue(editEffectList, "getEditEffectList(...)");
        return editEffectList;
    }

    @Override // X.InterfaceC744940T3x
    public final int pm() {
        VideoPublishEditModel mModel = this.LIZ;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        return PublishMob.LJIJ(mModel.getStickers());
    }

    @Override // X.InterfaceC744940T3x
    public final String rf() {
        return MobUtilsKt.LJJJLZIJ(this.LIZ, "enter_video_edit_page");
    }

    @Override // X.InterfaceC744940T3x
    public final EditGameModel un() {
        EditGameModel editGameModel = this.LIZ.getEditGameModel();
        Intrinsics.checkNotNullExpressionValue(editGameModel, "getEditGameModel(...)");
        return editGameModel;
    }

    @Override // X.InterfaceC744940T3x
    public final String vk() {
        String textToneList = this.LIZ.readTextToneList();
        Intrinsics.checkNotNullExpressionValue(textToneList, "readTextToneList(...)");
        return textToneList;
    }

    @Override // X.InterfaceC744940T3x
    public final String xp() {
        String str = this.LIZ.mvEntrance;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final String zk() {
        String strLJJIJIL = VideoPublishEditModelExtKt.LJJIJIL(this.LIZ);
        if (strLJJIJIL == null) {
            return "";
        }
        return strLJJIJIL;
    }

    @Override // X.InterfaceC744940T3x
    public final String zm() {
        String str = this.LIZ.isFromDiyProp;
        if (str == null) {
            return "0";
        }
        return str;
    }

    @Override // X.InterfaceC744940T3x
    public final void zq() {
        C2268221DjV.LIZ().LJIIZILJ().LJIIJJI(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final String zr() {
        String effectListString = this.LIZ.getEditPageSlideEffectMobModel().getEffectListString();
        if (effectListString == null) {
            return "";
        }
        return effectListString;
    }

    @Override // X.InterfaceC744940T3x
    public final int Jl() {
        List<ImageEditBean> imageAlbumItems;
        ImageAlbumData imageAlbumData = this.LIZ.getImageAlbumData();
        if (imageAlbumData != null && (imageAlbumItems = imageAlbumData.getImageAlbumItems()) != null) {
            return imageAlbumItems.size();
        }
        return 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Jr() {
        String sourcePath;
        List<CanvasSegment> sourceInfo;
        CanvasSegment canvasSegment;
        CanvasVideoData canvasVideoData = this.LIZ.canvasVideoData;
        if (canvasVideoData != null && (sourceInfo = canvasVideoData.getSourceInfo()) != null && (canvasSegment = (CanvasSegment) CollectionsKt___CollectionsKt.firstOrNull((List) sourceInfo)) != null) {
            sourcePath = canvasSegment.getSourcePath();
        } else {
            sourcePath = null;
        }
        return NetworkUtils.LIZJ(sourcePath);
    }

    @Override // X.InterfaceC744940T3x
    public final C0TLA Ko() {
        DynamicLayout dynamicLayoutLJJIIZ = VideoPublishEditModelExtKt.LJJIIZ(this.LIZ);
        if (dynamicLayoutLJJIIZ != null) {
            C0TLA c0tla = new C0TLA();
            c0tla.LIZJ(dynamicLayoutLJJIIZ.getPageID());
            c0tla.LIZLLL(dynamicLayoutLJJIIZ.getUiVersion());
            return c0tla;
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean LJFF() {
        if (!VideoPublishEditModelExtKt.LJLILLLLZI(this.LIZ) && !VideoPublishEditModelExt.LJJJJLI(this.LIZ)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final Triple<Integer, Integer, Integer> LJJIIJZLJL() {
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(this.LIZ);
        return new Triple<>(pairLJJLIIIJ.getFirst(), pairLJJLIIIJ.getSecond(), 0);
    }

    @Override // X.InterfaceC744940T3x
    public final InterfaceC744920T3v Li() {
        if (this.LIZ.getPreviewInfo() != null && !this.LIZ.getPreviewInfo().getVideoList().isEmpty()) {
            return new InterfaceC744920T3v(this) { // from class: X.0T68
                public final EditVideoSegment LIZ;

                @Override // X.InterfaceC744920T3v
                public final String LJJIII() {
                    return this.LIZ.getVideoPath();
                }

                @Override // X.InterfaceC744920T3v
                public final int LJJIIJ() {
                    return this.LIZ.getVideoFileInfo().getWidth();
                }

                @Override // X.InterfaceC744920T3v
                public final int LJJIIJZLJL() {
                    return this.LIZ.getVideoFileInfo().getHeight();
                }

                @Override // X.InterfaceC744920T3v
                public final int LJJIIZI() {
                    return this.LIZ.getVideoFileInfo().getBitrate();
                }

                @Override // X.InterfaceC744920T3v
                public final int fps() {
                    return this.LIZ.getVideoFileInfo().getFps();
                }

                @Override // X.InterfaceC744920T3v
                public final int LJJIIZ() {
                    long duration;
                    if (this.LIZ.getVideoCutInfo() != null) {
                        VideoCutInfo videoCutInfo = this.LIZ.getVideoCutInfo();
                        Intrinsics.checkNotNull(videoCutInfo);
                        long end = videoCutInfo.getEnd();
                        VideoCutInfo videoCutInfo2 = this.LIZ.getVideoCutInfo();
                        Intrinsics.checkNotNull(videoCutInfo2);
                        duration = end - videoCutInfo2.getStart();
                    } else {
                        duration = this.LIZ.getVideoFileInfo().getDuration();
                    }
                    return (int) duration;
                }

                {
                    this.LIZ = this.LIZ.getPreviewInfo().getVideoList().get(0);
                }
            };
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Mm() {
        return Intrinsics.areEqual(this.LIZ.getRecordModel().isFromFragmentRecordPage(), Boolean.TRUE);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Pb() {
        return Intrinsics.areEqual(this.LIZ.getEditReportModel().isPainted(), ProfileManager.VERSION);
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
    public final boolean Sl() {
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (videoPublishEditModel.mTimeEffect == null && !Lists.notEmpty(videoPublishEditModel.mEffectList)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String Vo() {
        String imprPosition;
        StickerInfo stickerInfo = this.LIZ.getStickerInfo();
        if (stickerInfo == null || (imprPosition = stickerInfo.getImprPosition()) == null) {
            return "";
        }
        return imprPosition;
    }

    @Override // X.InterfaceC744940T3x
    public final int fr() {
        LivePhotoDraftModel livePhotoDraftModel = this.LIZ.getLivePhotoDraftModel();
        if (livePhotoDraftModel == null || !C0TWZ.LIZJ(livePhotoDraftModel)) {
            return 0;
        }
        return 1;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean isFromNotes() {
        String str;
        Map<String, String> createAwemeParams;
        CreationModel creationModel = getEditReportModel().getCreationModel();
        if (creationModel != null && (createAwemeParams = creationModel.getCreateAwemeParams()) != null) {
            str = createAwemeParams.get("publish_way");
        } else {
            str = null;
        }
        return Intrinsics.areEqual(str, ProfileManager.VERSION);
    }

    @Override // X.InterfaceC744940T3x
    public final int jn() {
        VideoPublishEditModel mModel = this.LIZ;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        return Intrinsics.areEqual(mModel.getMusicId(), C744890T3s.LIZ) ? 1 : 0;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean mq() {
        if (C719710S4w.LJIIIZ(new C0TEQ(this.LIZ).LIZ()) != 0) {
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
    public final Integer vn() {
        CanvasExtra extra;
        CanvasVideoData canvasVideoData = this.LIZ.canvasVideoData;
        if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
            return Integer.valueOf(extra.getSocialExpressType());
        }
        return null;
    }

    @Override // X.InterfaceC744940T3x
    public final UploadSpeedInfo wr() {
        UploadSpeedInfo uploadSpeedInfo = this.LIZ.uploadSpeedInfo;
        if (uploadSpeedInfo == null) {
            return new UploadSpeedInfo(-6L, "", -6L, -6L, -1);
        }
        return uploadSpeedInfo;
    }

    @Override // X.InterfaceC744940T3x
    public final int Ak() {
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isUploadVideo()) {
            return 0;
        }
        if (!C0TRM.LJIIL(videoPublishEditModel)) {
            if (videoPublishEditModel.isMvThemeVideoType()) {
                if (!videoPublishEditModel.mvCreateVideoData.isUploadSticker) {
                    return 2;
                }
                return 1;
            }
            if (videoPublishEditModel.isCutSameVideoType()) {
                return 3;
            }
            return -1;
        }
        return 1;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Ep() {
        if (!TextUtils.equals(this.LIZ.getEditReportModel().getShootWay(), "lv_sync") && !TextUtils.equals(this.LIZ.getEditReportModel().getShootWay(), "retouch_sync") && !TextUtils.equals(this.LIZ.getEditReportModel().getShootWay(), "beautyme_sync")) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Hk() {
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!Intrinsics.areEqual("search_tag_page", videoPublishEditModel.getEditReportModel().getShootWay()) && !Intrinsics.areEqual("douyin_trending_search", videoPublishEditModel.getEditReportModel().getShootWay())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String Mj() {
        LivePhotoDraftModel livePhotoDraftModel;
        LivePhotoMode livePhotoModeLIZLLL;
        LivePhotoDraftModel livePhotoDraftModel2 = this.LIZ.getLivePhotoDraftModel();
        boolean z = false;
        if (livePhotoDraftModel2 != null && C0TWZ.LIZJ(livePhotoDraftModel2)) {
            z = true;
        }
        if (!z || (livePhotoDraftModel = this.LIZ.getLivePhotoDraftModel()) == null || (livePhotoModeLIZLLL = C0TWZ.LIZLLL(livePhotoDraftModel.getMode())) == null) {
            return null;
        }
        return livePhotoModeLIZLLL.getDesc();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Oi() {
        Integer numValueOf;
        LivePhotoDraftModel livePhotoDraftModelPo = Po();
        if (livePhotoDraftModelPo != null) {
            numValueOf = Integer.valueOf(livePhotoDraftModelPo.getMode());
        } else {
            numValueOf = null;
        }
        int modeValue = LivePhotoMode.LIVE.getModeValue();
        if (numValueOf == null || numValueOf.intValue() != modeValue) {
            int modeValue2 = LivePhotoMode.LOOP.getModeValue();
            if (numValueOf != null && numValueOf.intValue() == modeValue2) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final String Rr() {
        VideoPublishEditModel editModel = this.LIZ;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        try {
            String strLIZJ = C2325508x8.LIZJ(UploadInfoHelper.LJIIL(editModel));
            Intrinsics.checkNotNull(strLIZJ);
            return strLIZJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.upl2", "gupistr2", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C0GHI.LIZIZ, O.C("getUploadInfoStr error: ", e.getMessage()));
            return "";
        }
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Tm() {
        if (!Intrinsics.areEqual("lv", this.LIZ.getUploadProductName()) && !Intrinsics.areEqual("beautyme", this.LIZ.getUploadProductName()) && !Intrinsics.areEqual("retouch", this.LIZ.getUploadProductName())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Up() {
        VideoPublishEditModel model = this.LIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        String shootEnterFrom = model.getEditReportModel().getShootEnterFrom();
        if ((shootEnterFrom != null && C1301950jsM.LIZ.LJII(shootEnterFrom)) || model.isDuet() || model.isDuetSing()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC744940T3x
    public final List<VideoCutInfo> cm() {
        List<EditVideoSegment> videoList;
        ArrayList arrayList = new ArrayList();
        EditPreviewInfo previewInfo = this.LIZ.getPreviewInfo();
        if (previewInfo != null && (videoList = previewInfo.getVideoList()) != null) {
            Iterator<T> it = videoList.iterator();
            while (it.hasNext()) {
                VideoCutInfo videoCutInfo = ((EditVideoSegment) it.next()).getVideoCutInfo();
                if (videoCutInfo != null) {
                    arrayList.add(videoCutInfo);
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC744940T3x
    public final List<VideoFileInfo> ij() {
        List<EditVideoSegment> videoList;
        ArrayList arrayList = new ArrayList();
        EditPreviewInfo previewInfo = this.LIZ.getPreviewInfo();
        if (previewInfo != null && (videoList = previewInfo.getVideoList()) != null) {
            Iterator<T> it = videoList.iterator();
            while (it.hasNext()) {
                arrayList.add(((EditVideoSegment) it.next()).getVideoFileInfo());
            }
        }
        return arrayList;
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
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r2.LIZ
            com.ss.ugc.aweme.creative.PublishModel r0 = r0.getPublishModel()
            r1 = 0
            if (r0 == 0) goto L31
            java.lang.String r0 = r0.getText()
        L13:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L33
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r2.LIZ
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider.oq():java.lang.Boolean");
    }

    @Override // X.InterfaceC744940T3x
    public final String Cn() {
        String str;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) LJIIJJI(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!Intrinsics.areEqual(obj, "") && !Intrinsics.areEqual(obj, "0")) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next(), this.LIZ.getEditPageSlideEffectMobModel().getEffectListString())) {
                str = "video_edit_page";
            } else {
                str = "video_shoot_page";
            }
            arrayList2.add(str);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt___CollectionsKt.toMutableSet(arrayList2), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Cq() {
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isImageEditMode()) {
            for (Object obj : videoPublishEditModel.getImageAlbumData().getImageAlbumItems()) {
                Iterator<ImageStickerItemModel> it = ((ImageEditBean) obj).getStickerInfo().getStickers().iterator();
                while (true) {
                    if (it.hasNext()) {
                        ImageStickerItemModel next = it.next();
                        if (next.getType() != 2) {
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
        return videoPublishEditModel.hasInfoStickers();
    }

    @Override // X.InterfaceC744940T3x
    public final Map<String, String> Gn() {
        HashMap map = new HashMap();
        if (bq()) {
            try {
                map.put("is_lynx_card", ProfileManager.VERSION);
                map.put("lynx_card_type", ProfileManager.VERSION);
                C0TLC c0tlc = new C0TLC();
                C0TLB c0tlb = new C0TLB();
                c0tlb.LIZIZ(this.LIZ.getQuickShareToStoryBGStartColor());
                c0tlb.LIZ(this.LIZ.getQuickShareToStoryBGEndColor());
                c0tlc.LIZ(c0tlb);
                map.put("lynx_params", FormatExtensionKtKt.toJSONString(c0tlc));
                map.put("share_story_ui_info", FormatExtensionKtKt.toJSONString(Ko()));
                if (VideoPublishEditModelExtKt.LJJZ(this.LIZ)) {
                    map.put("is_new_share", "2");
                    String strAl = al();
                    if (strAl != null) {
                        map.put("video_id_reuse_scene", strAl);
                        return map;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.edi6", "gshsto3nearcp", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJI(C0GHI.LIZIZ, e.toString());
            }
        }
        return map;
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
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r6.LIZ     // Catch: java.lang.Throwable -> L27
            com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout r1 = com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt.LJJIIZ(r0)     // Catch: java.lang.Throwable -> L27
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
            java.lang.String r1 = "c.s.a.u.aw.sho.mob.dat4.pro4.edi6"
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider.Np():java.lang.String");
    }

    @Override // X.InterfaceC744940T3x
    public final int Xm() {
        Integer numIsPermissionRefactor;
        if (FriendsDailyStoryPermissionChange.INSTANCE.isOpen() && this.LIZ.getPublishModel().isFromShortCutPublish() && Intrinsics.areEqual(this.LIZ.getQuickStoryModel().is24Story(), Boolean.TRUE) && (numIsPermissionRefactor = this.LIZ.getQuickStoryModel().isPermissionRefactor()) != null && numIsPermissionRefactor.intValue() == 1) {
            C745360T5n c745360T5n = new C745360T5n(AwemePermissionDependScene.OLD_GET_BY_STORE_TYPE, C0TDB.LJIILIIL(this.LIZ).LIZ);
            QuickStoryModel quickStoryModel = this.LIZ.getQuickStoryModel();
            Intrinsics.checkNotNullExpressionValue(quickStoryModel, "getQuickStoryModel(...)");
            Integer numLJFF = C748930TJg.LJFF(c745360T5n, quickStoryModel);
            if (numLJFF != null) {
                return numLJFF.intValue();
            }
            return C0TSO.LIZ(false);
        }
        return Oo();
    }

    @Override // X.InterfaceC744940T3x
    public final String Xn() {
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = new StringBuilder("");
        int size = videoPublishEditModel.getStructList().size();
        for (int i = 0; i < size; i++) {
            TextExtraStruct textExtraStruct = videoPublishEditModel.getStructList().get(i);
            Intrinsics.checkNotNullExpressionValue(textExtraStruct, "get(...)");
            TextExtraStruct textExtraStruct2 = textExtraStruct;
            String hashTagName = textExtraStruct2.getHashTagName();
            if (hashTagName != null && hashTagName.length() != 0) {
                if (i != 0) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                sb.append(textExtraStruct2.getHashTagName());
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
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
        List<String> listLJJIFFI = VideoPublishEditModelExtKt.LJJIFFI(this.LIZ);
        if (listLJJIFFI != null) {
            Iterator<String> it = listLJJIFFI.iterator();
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
    public final boolean hm() {
        ArrayList<TimeSpeedModelExtension> arrayList;
        ArrayList<TimeSpeedModelExtension> arrayListLJLLL;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.LIZ.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null) {
            arrayList = multiEditVideoStatusRecordData.editSegments;
        } else {
            arrayList = null;
        }
        if (Lists.notEmpty(arrayList)) {
            arrayListLJLLL = this.LIZ.multiEditVideoRecordData.editSegments;
        } else {
            arrayListLJLLL = ShortVideoContext.LJLLL(this.LIZ.mVideoSegmentsDesc);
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
        Effect effect = this.LIZ.getEditPageSlideEffectMobModel().getEffect();
        if ((effect != null && effect.isBusiness()) || this.LIZ.getSlideGenericTemplateModel().isBusiness()) {
            return true;
        }
        return false;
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
        if (!this.LIZ.isCutSameVideoType() && !this.LIZ.isBirthdayBlessMv() && ((!this.LIZ.isMvThemeVideoType() || this.LIZ.isKtvMode()) && ((!this.LIZ.isCanvasPhoto() || TextUtils.equals(VideoPublishEditModelExtKt.LJIJJ(this.LIZ), "shoot")) && !this.LIZ.isAvatarStory()))) {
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
    public final Integer os() {
        int videoLength;
        List<EditVideoSegment> videoList;
        CanvasVideoData canvasVideoData = this.LIZ.canvasVideoData;
        if (canvasVideoData != null) {
            CanvasExtra extra = canvasVideoData.getExtra();
            if (extra != null) {
                return Integer.valueOf(extra.getDuration());
            }
            return null;
        }
        if (getVideoLength() != 0) {
            videoLength = getVideoLength();
        } else {
            EditPreviewInfo previewInfo = this.LIZ.getPreviewInfo();
            long duration = 0;
            if (previewInfo != null && (videoList = previewInfo.getVideoList()) != null) {
                Iterator<T> it = videoList.iterator();
                while (it.hasNext()) {
                    duration += ((EditVideoSegment) it.next()).getVideoFileInfo().getDuration();
                }
            }
            videoLength = (int) duration;
        }
        return Integer.valueOf(videoLength);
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
    public final String wn() {
        String strJoin;
        ArrayList<TimeSpeedModelExtension> arrayList;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = this.LIZ.multiEditVideoRecordData;
        if (multiEditVideoStatusRecordData != null && (((arrayList = multiEditVideoStatusRecordData.editSegments) != null || (arrayList = multiEditVideoStatusRecordData.originalSegments) != null) && arrayList.size() > 0)) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<TimeSpeedModelExtension> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                TimeSpeedModelExtension next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                String str = (String) next.getFromRecordExtras("sticker_match_id");
                if (str != null && str.length() != 0) {
                    arrayList2.add(str);
                }
            }
            strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2);
        } else {
            strJoin = "";
        }
        Intrinsics.checkNotNull(strJoin);
        return strJoin;
    }

    @Override // X.InterfaceC744940T3x
    public final int Dj() {
        List<StickerItemModel> list;
        int i;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list2 = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        int i2 = 0;
        if (videoPublishEditModel.isImageEditMode()) {
            Iterator<T> it = videoPublishEditModel.getImageAlbumData().getImageAlbumItems().iterator();
            i2 = 0;
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                if ((stickers instanceof Collection) && stickers.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (it2.next().getType() == 2 && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i2 += i;
            }
        } else {
            InfoStickerModel infoStickerModel = videoPublishEditModel.infoStickerModel;
            if (infoStickerModel != null && (list = infoStickerModel.stickers) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator<T> it3 = list.iterator();
                i2 = 0;
                while (it3.hasNext()) {
                    if (((StickerItemModel) it3.next()).type == 2 && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i2;
    }

    @Override // X.InterfaceC744940T3x
    public final String Ik() {
        CanvasExtra extra;
        CanvasInteractContextV2 interactContextV2;
        CanvasExtra extra2;
        CanvasInteractContextV2 interactContextV22;
        VideoShareInfoStruct videoShareInfo;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        String str = null;
        if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null && (interactContextV2 = extra.getInteractContextV2()) != null && interactContextV2.getVideoShareInfo() != null) {
            CanvasVideoData canvasVideoData2 = videoPublishEditModel.canvasVideoData;
            if (canvasVideoData2 != null && (extra2 = canvasVideoData2.getExtra()) != null && (interactContextV22 = extra2.getInteractContextV2()) != null && (videoShareInfo = interactContextV22.getVideoShareInfo()) != null) {
                str = videoShareInfo.extra;
            }
            return VideoPublishEditModelExtKt.LJLLLLLL(str);
        }
        List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(videoPublishEditModel.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
        if (C410370FwG.LIZ(listLJIIIZ)) {
            return "";
        }
        Intrinsics.checkNotNull(listLJIIIZ);
        for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
            if (interactStickerStruct != null && interactStickerStruct.postShareInfo != null) {
                VideoShareInfoStruct videoShareInfoStruct = interactStickerStruct.postShareInfo;
                if (videoShareInfoStruct != null) {
                    str = videoShareInfoStruct.extra;
                }
                return VideoPublishEditModelExtKt.LJLLLLLL(str);
            }
            VideoShareInfoStruct videoShareInfoStruct2 = interactStickerStruct.videoShareInfo;
            if (videoShareInfoStruct2 != null) {
                return VideoPublishEditModelExtKt.LJLLLLLL(videoShareInfoStruct2.extra);
            }
        }
        return "";
    }

    @Override // X.InterfaceC744940T3x
    public final String Yr() {
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = new StringBuilder();
        if (videoPublishEditModel.isImageEditMode()) {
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
                    it3.next();
                    sb.append("0,");
                }
            }
        } else {
            for (StickerItemModel stickerItemModel : VideoPublishEditModelExtKt.LJZI(videoPublishEditModel)) {
                sb.append(stickerItemModel.endTime - stickerItemModel.startTime);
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
    public final List<TextStickerTextWrap> Zj() {
        List<StickerItemModel> list;
        TextStickerData textStickerData;
        boolean z;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (videoPublishEditModel == null) {
            return new ArrayList();
        }
        InfoStickerModel infoStickerModel = videoPublishEditModel.infoStickerModel;
        if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((StickerItemModel) obj).type == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                try {
                    textStickerData = (TextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(((StickerItemModel) it.next()).extra, TextStickerData.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.edi54", "gtestitewrali", "java/lang/Exception", ProfileManager.VERSION);
                    textStickerData = null;
                }
                arrayList2.add(textStickerData);
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList2);
            if (listFilterNotNull != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = listFilterNotNull.iterator();
                while (it2.hasNext()) {
                    CollectionsKt__MutableCollectionsKt.addAll(arrayList3, ((TextStickerData) it2.next()).getTextWrapList());
                }
                return arrayList3;
            }
        }
        return new ArrayList();
    }

    @Override // X.InterfaceC744940T3x
    public final boolean hk() {
        Object next;
        List<String> textList;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (videoPublishEditModel.isImageEditMode()) {
            List<ImageEditBean> imageAlbumItems = videoPublishEditModel.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            for (Object obj : imageAlbumItems) {
                if (true ^ ((ImageEditBean) obj).getStickerInfo().getStickers().isEmpty()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                ArrayList arrayList3 = new ArrayList();
                Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                while (it2.hasNext()) {
                    ImageStickerItemModel next2 = it2.next();
                    if (next2.getType() == 2) {
                        arrayList3.add(next2);
                    }
                }
                arrayList2.add(arrayList3);
            }
            Iterator it3 = arrayList2.iterator();
            while (true) {
                next = null;
                if (!it3.hasNext()) {
                    break;
                }
                next = it3.next();
                Iterator it4 = ((List) next).iterator();
                while (true) {
                    if (it4.hasNext()) {
                        Object next3 = it4.next();
                        ImageTextStickerParam textParam = ((ImageStickerItemModel) next3).getTextParam();
                        if (textParam != null && (textList = textParam.getTextList()) != null && (!textList.isEmpty())) {
                            if (next3 != null) {
                                break;
                            }
                        }
                    }
                }
            }
            List list2 = (List) next;
            if (list2 != null && !list2.isEmpty()) {
                return true;
            }
            return false;
        }
        return videoPublishEditModel.hasTextSticker();
    }

    @Override // X.InterfaceC744940T3x
    public final String mj() {
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = new StringBuilder();
        if (videoPublishEditModel.isImageEditMode()) {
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
                    it3.next();
                    sb.append("0,");
                }
            }
        } else {
            Iterator<T> it4 = VideoPublishEditModelExtKt.LJZI(videoPublishEditModel).iterator();
            while (it4.hasNext()) {
                sb.append(((StickerItemModel) it4.next()).isPin ? 1 : 0);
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
    public final String mm() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            if (!TextUtils.isEmpty(this.LIZ.getEditReportModel().getActivityExtraJson())) {
                jSONObject = new JSONObject(this.LIZ.getEditReportModel().getActivityExtraJson());
            }
            InterfaceC497690JWy interfaceC497690JWy = C2317371Fga.LJIJI;
            if (interfaceC497690JWy != null) {
                jSONObject.put("e_activity_user", interfaceC497690JWy.isEActivityUser());
            }
            if (this.LIZ.isImageEditMode() && this.LIZ.getImageAlbumData() != null) {
                ImageAlbumData imageAlbumData = this.LIZ.getImageAlbumData();
                Intrinsics.checkNotNullExpressionValue(imageAlbumData, "getImageAlbumData(...)");
                C501920JfX.LIZ(jSONObject, imageAlbumData);
            }
            C1G59.LIZJ(C0GHI.LIZIZ, "CQCQ activity_extra_json: " + jSONObject);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.edi6", "ass2acexj", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LIZJ(C0GHI.LIZIZ, "CQCQ activity_extra_json: " + Log.getStackTraceString(e));
            EditReportModel editReportModel = this.LIZ.getEditReportModel();
            Intrinsics.checkNotNull(editReportModel);
            String activityExtraJson = editReportModel.getActivityExtraJson();
            if (activityExtraJson == null) {
                activityExtraJson = "";
            }
            if (!TextUtils.isEmpty(activityExtraJson)) {
                EditReportModel editReportModel2 = this.LIZ.getEditReportModel();
                Intrinsics.checkNotNull(editReportModel2);
                String activityExtraJson2 = editReportModel2.getActivityExtraJson();
                if (activityExtraJson2 != null) {
                    return activityExtraJson2;
                }
            }
            return "";
        }
    }

    @Override // X.InterfaceC744940T3x
    public final String qq() {
        int customCutoutModelType;
        int customCutoutModelType2;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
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
                    if (mobParams != null && (customCutoutModelType2 = mobParams.getCustomCutoutModelType()) >= 0) {
                        sb.append(SaliencyCutoutConfigHelper.LIZJ(customCutoutModelType2));
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
        } else {
            Iterator<T> it4 = VideoPublishEditModelExtKt.LJZI(videoPublishEditModel).iterator();
            while (it4.hasNext()) {
                StickerMobParams stickerMobParams = ((StickerItemModel) it4.next()).stickerMobParams;
                if (stickerMobParams != null && (customCutoutModelType = stickerMobParams.getCustomCutoutModelType()) >= 0) {
                    sb.append(SaliencyCutoutConfigHelper.LIZJ(customCutoutModelType));
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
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
    public final int yp() {
        List<StickerItemModel> list;
        int i;
        int i2 = 0;
        if (this.LIZ.isImageEditMode() && !this.LIZ.isCanvas()) {
            Iterator<T> it = this.LIZ.getImageAlbumData().getImageAlbumItems().iterator();
            i2 = 0;
            while (it.hasNext()) {
                ArrayList<ImageStickerItemModel> stickers = ((ImageEditBean) it.next()).getStickerInfo().getStickers();
                if ((stickers instanceof Collection) && stickers.isEmpty()) {
                    i = 0;
                } else {
                    Iterator<ImageStickerItemModel> it2 = stickers.iterator();
                    i = 0;
                    while (it2.hasNext()) {
                        if (it2.next().getType() == 2 && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i2 += i;
            }
        } else {
            InfoStickerModel infoStickerModel = this.LIZ.infoStickerModel;
            if (infoStickerModel != null && (list = infoStickerModel.stickers) != null && (!(list instanceof Collection) || !list.isEmpty())) {
                Iterator<T> it3 = list.iterator();
                i2 = 0;
                while (it3.hasNext()) {
                    if (((StickerItemModel) it3.next()).type == 2 && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        return i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final String Tp() {
        String stickerType;
        int iIsCrop;
        String stickerType2;
        int i;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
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
                        stickerType2 = mobParams.getStickerType();
                    } else {
                        stickerType2 = null;
                    }
                    if (TextUtils.equals(stickerType2, "custom")) {
                        StickerMobParams mobParams2 = imageStickerItemModel.getMobParams();
                        if (mobParams2 != null && mobParams2.isCrop()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        sb.append(i);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
        } else {
            for (StickerItemModel stickerItemModel : VideoPublishEditModelExtKt.LJZI(videoPublishEditModel)) {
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
                    } else {
                        iIsCrop = 0;
                    }
                    sb.append(iIsCrop);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
            }
        }
        if (sb.length() > 0) {
            String strSubstring = sb.substring(0, sb.length() - 1);
            Intrinsics.checkNotNull(strSubstring);
            return strSubstring;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final String nj() {
        String stickerType;
        int iIsCutout;
        String stickerType2;
        int i;
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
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
                        stickerType2 = mobParams.getStickerType();
                    } else {
                        stickerType2 = null;
                    }
                    if (TextUtils.equals(stickerType2, "custom")) {
                        StickerMobParams mobParams2 = imageStickerItemModel.getMobParams();
                        if (mobParams2 != null && mobParams2.isCutout()) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        sb.append(i);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    }
                }
            }
        } else {
            for (StickerItemModel stickerItemModel : VideoPublishEditModelExtKt.LJZI(videoPublishEditModel)) {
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
                    } else {
                        iIsCutout = 0;
                    }
                    sb.append(iIsCutout);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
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
    public final String Cj(boolean z) {
        return VideoPublishEditModelExtKt.LJIL(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void Hm(AVMusic aVMusic) {
        this.LIZ.music = aVMusic;
    }

    @Override // X.InterfaceC744940T3x
    public final void LIZIZ(float f) {
        this.LIZ.voiceVolume = f;
    }

    @Override // X.InterfaceC744940T3x
    public final void LIZJ(float f) {
        this.LIZ.musicVolume = f;
    }

    @Override // X.InterfaceC744940T3x
    public final void Ni(Map<String, Object> map) {
        this.LIZ.metadataMap = map;
    }

    @Override // X.InterfaceC744940T3x
    public final void setNleData(String str) {
        this.LIZ.setNleData(str);
    }

    public EditModelDataProvider(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZ = editModel;
    }

    @Override // X.InterfaceC744940T3x
    public final void Am(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        PublicationExamineMob.LIZ(eventMapBuilder, this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void Bk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0RME.LIZJ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void Ck(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0TRM.LJ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final Pair<String, List<TextExtraStruct>> Gk(InterfaceC744940T3x args) {
        Intrinsics.checkNotNullParameter(args, "args");
        Pattern pattern = C0TJP.LIZ;
        return C0TJP.LJFF(this.LIZ);
    }

    @Override // X.InterfaceC744940T3x
    public final void Ml(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        C0TGC.LIZLLL(this.LIZ, fieldmap);
    }

    @Override // X.InterfaceC744940T3x
    public final boolean Pi(String sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        return this.LIZ.hasHashTagSticker(sticker);
    }

    @Override // X.InterfaceC744940T3x
    public final void Pk(PublishPitayaResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ.setPublishPitayaResult(result);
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
    public final void To(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0T5V.LIZIZ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void Wk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0RME.LIZIZ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final List Xi(InteractTrackPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        return C0TMS.LJIIJ(this.LIZ, InteractTrackPage.TRACK_PAGE_EDIT);
    }

    @Override // X.InterfaceC744940T3x
    public final void am(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        VideoPublishEditModelExtKt.LJLLLL(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void bp(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C711590Row.LIZ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void dk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        MobUtilsKt.LJJIJLIJ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void ep(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0TRM.LIZ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void nk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        MobUtilsKt.LJIIL(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void op(EventMapBuilder uploadParam) {
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
        SynthesisSettingsResolverKt.LIZ(uploadParam, this);
    }

    @Override // X.InterfaceC744940T3x
    public final void rp(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        MobUtilsKt.LJJIIZI(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void uk(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0T4C.LJFF(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void vr(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C0T78.LIZ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void wm(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C755990TeM.LIZIZ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void xl(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C739690StA.LIZIZ(this.LIZ, eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final Collection<InteractStickerStruct> Lk(InteractTrackPage vararg) {
        Intrinsics.checkNotNullParameter(vararg, "vararg");
        return C0TMS.LJIIIIZZ(this.LIZ, InteractTrackPage.TRACK_PAGE_EDIT);
    }

    @Override // X.InterfaceC744940T3x
    public final void eo(int i) throws JSONException {
        String descriptionByUpload = this.LIZ.getDescriptionByUpload();
        HashMap<String, List<String>> map = C0TXK.LIZ;
        this.LIZ.setShowAnchor(C0TXK.LIZJ(descriptionByUpload, mo15if()), i);
    }

    @Override // X.InterfaceC744940T3x
    public final void im(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        VideoPublishEditModel model = this.LIZ;
        Intrinsics.checkNotNullParameter(model, "model");
        C424650GeC.LIZIZ(model.getCameraIds(), String.valueOf(model.mCameraPosition), eventMapBuilder);
    }

    @Override // X.InterfaceC744940T3x
    public final void jp(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        C2268221DjV.LIZ().LJLIIIL().LJIIJJI(this.LIZ, fieldmap);
    }

    @Override // X.InterfaceC744940T3x
    public final void mk(JSONArray stickerTextArray) {
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
        C2268221DjV.LIZ().LJIIZILJ().LJJIJIIJIL(this.LIZ, stickerTextArray);
    }

    @Override // X.InterfaceC744940T3x
    public final void Wi(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        if (!TextUtils.isEmpty(videoPublishEditModel.getRemoteVideoScene())) {
            eventMapBuilder.appendParam("reuse_video_scene", videoPublishEditModel.getRemoteVideoScene());
        }
        if (!TextUtils.isEmpty(videoPublishEditModel.getRemoteVideoResourceId())) {
            eventMapBuilder.appendParam("reuse_video_id", videoPublishEditModel.getRemoteVideoResourceId());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final void Zq(LinkedHashMap<String, String> fieldmap) {
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct;
        Object objFirstOrNull;
        String welfareActivityId;
        List listSplit$default;
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        StickerInfo stickerInfoZi = zi();
        if ((stickerInfoZi != null && (welfareActivityId = stickerInfoZi.getWelfareActivityId()) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) welfareActivityId, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) listSplit$default)) != null) || ((aVUploadMiscInfoStruct = this.LIZ.uploadMiscInfoStruct) != null && (objFirstOrNull = aVUploadMiscInfoStruct.welfareActivityId) != null)) {
            fieldmap.put("welfare_activity_id", objFirstOrNull);
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void bj(EventMapBuilder eventMapBuilder) {
        String str;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        MobUtilsKt.LJJIFFI(eventMapBuilder, this.LIZ.getCutSameEditData());
        CutSameEditData cutSameEditData = this.LIZ.getCutSameEditData();
        if (cutSameEditData != null && cutSameEditData.isMusicBeatTemplate()) {
            if (this.LIZ.music == null) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("is_sync_change_music", str);
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void dp(LinkedHashMap<String, String> fieldMap) {
        boolean[] zArrLIZ;
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        InfoStickerModel infoStickerModel = this.LIZ.infoStickerModel;
        if (infoStickerModel != null) {
            zArrLIZ = C0TL8.LIZ(infoStickerModel);
        } else {
            zArrLIZ = new boolean[]{false, false};
        }
        fieldMap.put("is_diy_prop", String.valueOf(zArrLIZ[0] ? 1 : 0));
        fieldMap.put("remove_background", String.valueOf(zArrLIZ[1] ? 1 : 0));
    }

    @Override // X.InterfaceC744940T3x
    public final void jm(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        try {
            C755990TeM.LIZ(this.LIZ, eventMapBuilder);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mob.dat4.pro4.edi6", "aimadjm", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void as(LinkedHashMap<String, String> fieldMap) {
        int imageCurrentIndex;
        CoverPublishModel coverPublishModel;
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ.getVideoCoverStartTimeInSeconds());
        sb.append("");
        fieldMap.put("cover_tsp", StringBuilderCache.release(sb));
        if (this.LIZ.isImageEditMode()) {
            VideoPublishEditModel videoPublishEditModel = this.LIZ;
            if (videoPublishEditModel != null && (coverPublishModel = videoPublishEditModel.getCoverPublishModel()) != null) {
                imageCurrentIndex = coverPublishModel.getImageCurrentIndex();
            } else {
                imageCurrentIndex = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(imageCurrentIndex);
            sb2.append("");
            fieldMap.put("images_spf_cover_index", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void rm(EventMapBuilder eventMapBuilder) {
        int i;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        List<StickerItemModel> listLJZI = VideoPublishEditModelExtKt.LJZI(this.LIZ);
        if ((listLJZI instanceof Collection) && listLJZI.isEmpty()) {
            i = 0;
        } else {
            Iterator<T> it = listLJZI.iterator();
            while (it.hasNext()) {
                if (((StickerItemModel) it.next()).isTextTemplateSticker()) {
                    i = 1;
                    break;
                }
            }
            i = 0;
        }
        Triple<Boolean, Boolean, Boolean> textStickerInput = this.LIZ.getEditReportModel().getTextStickerInput();
        boolean zBooleanValue = textStickerInput.getFirst().booleanValue();
        boolean zBooleanValue2 = textStickerInput.getSecond().booleanValue();
        boolean zBooleanValue3 = textStickerInput.getThird().booleanValue();
        eventMapBuilder.appendParam("is_text_template_used", i);
        eventMapBuilder.appendParam("is_text_font_changed", zBooleanValue ? 1 : 0);
        eventMapBuilder.appendParam("is_text_style_changed", zBooleanValue2 ? 1 : 0);
        eventMapBuilder.appendParam("is_text_scale_changed", zBooleanValue3 ? 1 : 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // X.InterfaceC744940T3x
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ym(com.ss.android.ugc.aweme.app.event.EventMapBuilder r5) {
        /*
            r4 = this;
            java.lang.String r0 = "uploadParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r3 = r4.LIZ
            java.lang.String r0 = "editModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r0 = r3.uploadSpeedInfo
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult r0 = r3.compileProbeResult
            if (r0 == 0) goto L23
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$ResultStatus r0 = r0.getStatus()
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$State r1 = r0.getState()
            com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult$State r0 = com.ss.android.ugc.aweme.shortvideo.edit.CompileProbeResult.State.SUCCESS
            if (r1 == r0) goto L2a
        L23:
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r1 = r3.uploadSpeedInfo
            java.lang.String r0 = "uploadSpeedInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L2a:
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r0 = r3.uploadSpeedInfo
            long r1 = r0.getSpeed()
            java.lang.String r0 = "upload_probe_speed"
            r5.appendParam(r0, r1)
            java.lang.String r1 = r3.smartCompileResult
            if (r1 != 0) goto L3b
            java.lang.String r1 = ""
        L3b:
            java.lang.String r0 = "model_enc_result"
            r5.appendParam(r0, r1)
            com.ss.android.ugc.aweme.shortvideo.upload.UploadSpeedInfo r0 = r3.uploadSpeedInfo
            int r1 = r0.getUsedCompilerSettingGroup()
            java.lang.String r0 = "used_compiler_setting_group"
            r5.appendParam(r0, r1)
        L4b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.EditModelDataProvider.ym(com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    @Override // X.InterfaceC744940T3x
    public final void zj(LinkedHashMap<String, String> fieldmap) {
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (videoPublishEditModel.isTextMode) {
            fieldmap.put("anchor_check_item_type", String.valueOf(ICommonFeedService.ItemTypeForAnchor.TEXT.getRpcValue()));
        } else if (videoPublishEditModel.isImageEditMode() && this.LIZ.getImageAlbumData().getImageAlbumItems().size() > 1) {
            fieldmap.put("anchor_check_item_type", String.valueOf(ICommonFeedService.ItemTypeForAnchor.IMAGE.getRpcValue()));
        } else {
            fieldmap.put("anchor_check_item_type", String.valueOf(ICommonFeedService.ItemTypeForAnchor.VIDEO.getRpcValue()));
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void Lp(LinkedHashMap<String, String> fieldMap) {
        Integer douyinNearbyPublishMode;
        Boolean syncToNearbyFeed;
        Boolean distributedInNearbyFeed;
        String str;
        NearbyModel nearbyModel;
        String nearbyPublishDesc;
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        VideoPublishEditModel editModel = this.LIZ;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (!editModel.getPublishModel().isFromShortCutPublish() && (nearbyModel = editModel.nearbyModel) != null && (nearbyPublishDesc = nearbyModel.getNearbyPublishDesc()) != null && nearbyPublishDesc.length() != 0 && nearbyPublishDesc != null) {
            fieldMap.put("text", nearbyPublishDesc);
        }
        NearbyModel nearbyModel2 = editModel.nearbyModel;
        String str2 = "0";
        if (nearbyModel2 != null && (distributedInNearbyFeed = nearbyModel2.getDistributedInNearbyFeed()) != null) {
            distributedInNearbyFeed.booleanValue();
            NearbyModel nearbyModel3 = editModel.nearbyModel;
            if (nearbyModel3 == null || !Intrinsics.areEqual(nearbyModel3.getDistributedInNearbyFeed(), Boolean.TRUE)) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            fieldMap.put("distributed_in_nearby_feed", str);
        }
        NearbyModel nearbyModel4 = editModel.nearbyModel;
        if (nearbyModel4 != null && (syncToNearbyFeed = nearbyModel4.getSyncToNearbyFeed()) != null) {
            syncToNearbyFeed.booleanValue();
            NearbyModel nearbyModel5 = editModel.nearbyModel;
            if (nearbyModel5 != null && Intrinsics.areEqual(nearbyModel5.getSyncToNearbyFeed(), Boolean.TRUE)) {
                str2 = ProfileManager.VERSION;
            }
            fieldMap.put("sync_to_nearby_feed", str2);
        }
        NearbyModel nearbyModel6 = editModel.nearbyModel;
        if (nearbyModel6 != null && (douyinNearbyPublishMode = nearbyModel6.getDouyinNearbyPublishMode()) != null) {
            fieldMap.put("sync_to_nearby_feed", String.valueOf(douyinNearbyPublishMode.intValue()));
        }
        if (C0TII.LIZLLL(editModel)) {
            fieldMap.put("sync_to_nearby_feed", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void Ur(JSONArray stickerTextArray) throws JSONException {
        String[] strArr;
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        List<String> list = VideoPublishEditModelExtKt.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        MvCreateVideoData mvCreateVideoData = videoPublishEditModel.mvCreateVideoData;
        if (mvCreateVideoData != null && (strArr = mvCreateVideoData.mvExtraInfo) != null && strArr.length > 0) {
            JSONArray jSONArray = new JSONArray();
            Iterator it = ArrayIteratorKt.iterator(videoPublishEditModel.mvCreateVideoData.mvExtraInfo);
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        Iterator<String> itKeys = jSONObject.keys();
                        if (itKeys != null && itKeys.hasNext()) {
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!TextUtils.isEmpty(next)) {
                                    String strOptString = jSONObject.optString(next);
                                    if (!TextUtils.isEmpty(strOptString)) {
                                        jSONArray.put(strOptString);
                                    }
                                }
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.vid6", "atemvtemtej", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
            if (jSONArray.length() > 0) {
                try {
                    JSONObject jSONObjectPut = new JSONObject().put("type", 25).put("data", jSONArray);
                    Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "put(...)");
                    stickerTextArray.put(jSONObjectPut);
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.vid6", "atemvtemtej", "org/json/JSONException", ProfileManager.VERSION);
                    C1G59.LJIIIZ(C0GHI.LIZIZ, e2);
                }
            }
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void Pp(LinkedHashMap<String, String> fieldMap) {
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        CommentVideoModel commentVideoModel = this.LIZ.commentVideoModel;
        if (commentVideoModel != null) {
            fieldMap.put("reply_id", commentVideoModel.getReplyId());
            fieldMap.put("reply_to_reply_id", this.LIZ.commentVideoModel.getReplyToReplyId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.commentVideoModel.getChannelId());
            sb.append("");
            fieldMap.put("channel_id", StringBuilderCache.release(sb));
            if (this.LIZ.commentVideoModel.getReplyToCommentSource() == 1 && !TextUtils.isEmpty(this.LIZ.commentVideoModel.getReplyAwemeId())) {
                fieldMap.put("reply_aweme_id", this.LIZ.commentVideoModel.getReplyAwemeId());
            } else if (!TextUtils.isEmpty(this.LIZ.commentVideoModel.getAwemeId())) {
                fieldMap.put("reply_aweme_id", this.LIZ.commentVideoModel.getAwemeId());
            }
            if (2 == this.LIZ.commentVideoModel.getReplyAwemeVersion() || 3 == this.LIZ.commentVideoModel.getReplyAwemeVersion() || 4 == this.LIZ.commentVideoModel.getReplyAwemeVersion()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LIZ.commentVideoModel.getReplyAwemeVersion());
                sb2.append("");
                fieldMap.put("reply_aweme_version", StringBuilderCache.release(sb2));
                fieldMap.put("is_long_text", ProfileManager.VERSION);
            }
            fieldMap.put("reply_user_id", this.LIZ.commentVideoModel.getUserId());
            if (this.LIZ.commentVideoModel.getCommentContent() != null) {
                fieldMap.put("comment_text", this.LIZ.commentVideoModel.getCommentContent());
                fieldMap.put("text", this.LIZ.commentVideoModel.getCommentContent());
            }
            ArrayList<TextExtraStruct> commentTextExtraList = this.LIZ.commentVideoModel.getCommentTextExtraList();
            if (commentTextExtraList != null) {
                fieldMap.put("comment_text_extra", GsonProtectorUtils.toJson(C2317371Fga.LIZIZ, commentTextExtraList));
            }
            fieldMap.put("reply_to_comment_source", String.valueOf(this.LIZ.commentVideoModel.getReplyToCommentSource()));
            String clusterID = this.LIZ.commentVideoModel.getClusterID();
            if (clusterID != null) {
                fieldMap.put("channel_obj_id", clusterID);
            }
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void fm(LinkedHashMap<String, String> fieldMap) {
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        try {
            if (!this.LIZ.hasReadTextAudio()) {
                fieldMap.put("is_text_reading", "0");
            } else {
                fieldMap.put("tone_list", this.LIZ.readTextToneList());
                fieldMap.put("is_text_reading", ProfileManager.VERSION);
            }
            String ttsLokiIds = this.LIZ.getTtsLokiIds(true);
            Intrinsics.checkNotNullExpressionValue(ttsLokiIds, "getTtsLokiIds(...)");
            if (!TextUtils.isEmpty(ttsLokiIds)) {
                fieldMap.put("tts_id_list", "[" + ttsLokiIds + ']');
            }
            VideoPublishEditModel videoPublishEditModel = this.LIZ;
            String strLJJLIIIJILLIZJL = VideoPublishEditModelExt.LJJLIIIJILLIZJL(videoPublishEditModel, videoPublishEditModel.getTtsVoiceIDs());
            String strConcat = "";
            if (TextUtils.isEmpty(strLJJLIIIJILLIZJL)) {
                strLJJLIIIJILLIZJL = "";
            }
            VideoPublishEditModel videoPublishEditModel2 = this.LIZ;
            String strLJJLIIIJILLIZJL2 = VideoPublishEditModelExt.LJJLIIIJILLIZJL(videoPublishEditModel2, videoPublishEditModel2.getTtsVoiceRefIDs());
            if (!TextUtils.isEmpty(strLJJLIIIJILLIZJL2)) {
                if (!TextUtils.isEmpty(strLJJLIIIJILLIZJL)) {
                    strLJJLIIIJILLIZJL = strLJJLIIIJILLIZJL + ',' + strLJJLIIIJILLIZJL2;
                } else {
                    strLJJLIIIJILLIZJL = strLJJLIIIJILLIZJL.concat(strLJJLIIIJILLIZJL2);
                }
            }
            if (!TextUtils.isEmpty(strLJJLIIIJILLIZJL)) {
                fieldMap.put("ref_tts_id_list", "[" + strLJJLIIIJILLIZJL + ']');
            }
            VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
            String strLJJLIIIJILLIZJL3 = VideoPublishEditModelExt.LJJLIIIJILLIZJL(videoPublishEditModel3, videoPublishEditModel3.getVcVoiceIDs());
            if (!TextUtils.isEmpty(strLJJLIIIJILLIZJL3)) {
                strConcat = strLJJLIIIJILLIZJL3;
            }
            VideoPublishEditModel videoPublishEditModel4 = this.LIZ;
            String strLJJLIIIJILLIZJL4 = VideoPublishEditModelExt.LJJLIIIJILLIZJL(videoPublishEditModel4, videoPublishEditModel4.getVcVoiceRefIDs());
            if (!TextUtils.isEmpty(strLJJLIIIJILLIZJL4)) {
                if (!TextUtils.isEmpty(strConcat)) {
                    strConcat = strConcat + ',' + strLJJLIIIJILLIZJL4;
                } else {
                    strConcat = strConcat.concat(strLJJLIIIJILLIZJL4);
                }
            }
            if (!TextUtils.isEmpty(strConcat)) {
                fieldMap.put("ref_voice_modify_id_list", "[" + strConcat + ']');
            }
            String uploadId = getUploadId();
            if (!TextUtils.isEmpty(uploadId)) {
                fieldMap.put("voice_modify_id_list", "[\"" + uploadId + "\"]");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.edi6", "set3reatei", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C0GHI.LIZIZ, "setupReadTextInfo failed: " + e.getMessage());
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void jl(List<InteractStickerStruct> stickerStructList) {
        List<NormalTrackTimeStamp> list;
        Intrinsics.checkNotNullParameter(stickerStructList, "stickerStructList");
        if (this.LIZ != null && !CollectionUtils.isEmpty(stickerStructList)) {
            VideoPublishEditModel videoPublishEditModel = this.LIZ;
            int outputWidth = videoPublishEditModel.getTranscodingModel().getOutputWidth();
            int outputHeight = this.LIZ.getTranscodingModel().getOutputHeight();
            if (!stickerStructList.isEmpty()) {
                if (videoPublishEditModel.mVideoCanvasWidth != outputWidth || videoPublishEditModel.mVideoCanvasHeight != outputHeight) {
                    for (InteractStickerStruct interactStickerStruct : stickerStructList) {
                        try {
                            list = (List) CreativeNetworkFactory.LIZLLL().fromJson(interactStickerStruct.getTrackList(), new TypeToken<List<? extends NormalTrackTimeStamp>>() { // from class: X.0TL9
                            }.getType());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.inf.st.int32", "prcoo2", "java/lang/Exception", ProfileManager.VERSION);
                            list = null;
                        }
                        if (Lists.notEmpty(list)) {
                            Intrinsics.checkNotNull(list);
                            for (NormalTrackTimeStamp normalTrackTimeStamp : list) {
                                if (normalTrackTimeStamp != null) {
                                    float[] fArrLIZ = C719730S4y.LIZ(normalTrackTimeStamp.getX(), normalTrackTimeStamp.getY(), videoPublishEditModel.mVideoCanvasWidth, videoPublishEditModel.mVideoCanvasHeight, outputWidth, outputHeight);
                                    if (!Double.isInfinite(fArrLIZ[0]) && !Double.isNaN(fArrLIZ[0]) && !Double.isInfinite(fArrLIZ[1]) && !Double.isNaN(fArrLIZ[1])) {
                                        normalTrackTimeStamp.setX(C0TRM.LJIIIZ(fArrLIZ[0]));
                                        normalTrackTimeStamp.setY(C0TRM.LJIIIZ(fArrLIZ[1]));
                                    } else {
                                        C0GHI c0ghi = C0GHI.LIZIZ;
                                        String str = String.format(Locale.getDefault(), "processCoordinates crash, x: %f, y: %f, cW: %d, cH: %d, vW: %d, vH: %d", Arrays.copyOf(new Object[]{Float.valueOf(normalTrackTimeStamp.getX()), Float.valueOf(normalTrackTimeStamp.getY()), Integer.valueOf(videoPublishEditModel.mVideoCanvasWidth), Integer.valueOf(videoPublishEditModel.mVideoCanvasHeight), Integer.valueOf(outputWidth), Integer.valueOf(outputHeight)}, 6));
                                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                                        C1G59.LJI(c0ghi, str);
                                    }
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
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void sp(EventMapBuilder eventMapBuilder) {
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (this.LIZ.isImageEditMode()) {
            List<ImageEditBean> imageAlbumItems = this.LIZ.getImageAlbumData().getImageAlbumItems();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = imageAlbumItems.iterator();
            while (it.hasNext()) {
                CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((ImageEditBean) it.next()).getStickerInfo().getStickers());
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (((ImageStickerItemModel) next).getTextParam() != null) {
                    arrayList2.add(next);
                }
            }
            eventMapBuilder.appendParam("text_font_titles", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(52), 30, null));
            eventMapBuilder.appendParam("text_colors", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(53), 30, null));
            eventMapBuilder.appendParam("text_modes", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(54), 30, null));
            eventMapBuilder.appendParam("text_aligns", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(55), 30, null));
            return;
        }
        try {
            InfoStickerModel infoStickerModel = this.LIZ.infoStickerModel;
            if (infoStickerModel != null && (list = infoStickerModel.stickers) != null) {
                ArrayList arrayList3 = new ArrayList();
                for (Object obj : list) {
                    if (((StickerItemModel) obj).type == 2) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add((TextStickerData) CukaieManifest.LJ().fromJson(((StickerItemModel) it3.next()).extra, TextStickerData.class));
                }
                eventMapBuilder.appendParam("text_font_titles", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS373S0000000_17.get$arr$(56), 30, null));
                eventMapBuilder.appendParam("text_colors", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(64), 30, null));
                eventMapBuilder.appendParam("text_modes", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(65), 30, null));
                eventMapBuilder.appendParam("text_aligns", CollectionsKt___CollectionsKt.joinToString$default(arrayList4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS375S0000000_18.get$arr$(66), 30, null));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.dat4.pro4.edi6", "aptestip", "java/lang/Exception", ProfileManager.VERSION);
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appendParams");
            sb.append(e.getMessage());
            ToolsLogUtil.e(c418520GMl, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC744940T3x
    public final void oo(AnchorStage type, C0TKL c0tkl) {
        Intrinsics.checkNotNullParameter(type, "type");
        C0TKI.LIZIZ(this.LIZ, type, "lose", c0tkl);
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

    @Override // X.InterfaceC744940T3x
    public final void Xp(LinkedHashMap<String, String> fieldmap, List<CreateAnchorInfo> anchors) throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        List<ImageEditBean> imageAlbumItems;
        String passthoughEffectId;
        String strLIZIZ;
        String stickers;
        String stickers2;
        Intrinsics.checkNotNullParameter(fieldmap, "fieldmap");
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        VideoPublishEditModel args = this.LIZ;
        Intrinsics.checkNotNullParameter(args, "args");
        SlideImageTemplateModel slideImageTemplateModel = args.getSlideImageTemplateModel();
        boolean z4 = false;
        if (VideoPublishEditModelExt.LJIL(args) && ((stickers2 = args.getStickers()) == null || StringsKt__StringsKt.isBlank(stickers2))) {
            String templateId = slideImageTemplateModel.getTemplateId();
            if (templateId != null && templateId.length() != 0) {
                fieldmap.put("image_template_id", templateId);
                SlideImageTemplateModel slideImageTemplateModel2 = args.getSlideImageTemplateModel();
                if (slideImageTemplateModel2 != null) {
                    CommerceModel commerceModelImageTemplateConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().imageTemplateConvert2CommerceData(args.getCommerceModel(), slideImageTemplateModel2.getTemplateId());
                    Intrinsics.checkNotNullExpressionValue(commerceModelImageTemplateConvert2CommerceData, "imageTemplateConvert2CommerceData(...)");
                    args.setCommerceModel(commerceModelImageTemplateConvert2CommerceData);
                }
                ((ArrayList) anchors).add(new CreateAnchorInfo(13013, "", "", "", ""));
            } else {
                C1G59.LJI(C20845416av.LIZIZ, "image_template_id is nullOrEmpty");
            }
        }
        String str = "";
        if (TextUtils.isEmpty(args.getStickers()) || (stickers = args.getStickers()) == null || StringsKt__StringsKt.isBlank(stickers) || (!args.isAIGCCreation() && ((VideoPublishEditModelExtKt.LJJLIIIJJIZ(args) || args.isMvThemeVideoType()) && Intrinsics.areEqual(args.getStickers(), args.getEditPageSlideEffectMobModel().getEffectListString())))) {
            fieldmap.put("stickers", UploadInfoHelper.LJIILJJIL(args));
        } else {
            fieldmap.put("stickers", args.getStickers());
            if (!args.isAIGCCreation() && !TextUtils.isEmpty(args.getEditPageSlideEffectMobModel().getEffectListString())) {
                String effectListString = args.getEditPageSlideEffectMobModel().getEffectListString();
                if (effectListString == null) {
                    effectListString = "";
                }
                fieldmap.put("edit_page_stickers", effectListString);
            }
            if (!TextUtils.isEmpty(args.getPropSelectFrom())) {
                fieldmap.put("prop_selected_from", args.getPropSelectFrom());
            }
            if (!TextUtils.isEmpty(args.getPropGradeKey())) {
                fieldmap.put("grade_prop_list", args.getPropGradeKey());
            }
        }
        CreationModel creationModel = args.getEditReportModel().getCreationModel();
        if (creationModel != null && (passthoughEffectId = creationModel.getPassthoughEffectId()) != null && !StringsKt__StringsKt.isBlank(passthoughEffectId) && (strLIZIZ = C0TLE.LIZIZ(fieldmap.get("stickers"), creationModel.getPassthoughEffectId())) != null) {
            fieldmap.put("stickers", strLIZIZ);
        }
        C0TLE.LIZ(fieldmap, args.mCustomizedPropInfo);
        ImageAlbumData imageAlbumData = args.getImageAlbumData();
        if (imageAlbumData == null || (imageAlbumItems = imageAlbumData.getImageAlbumItems()) == null || ((imageAlbumItems instanceof Collection) && imageAlbumItems.isEmpty())) {
            z = false;
        } else {
            Iterator<T> it = imageAlbumItems.iterator();
            while (it.hasNext()) {
                if (!TextUtils.isEmpty(((ImageEditBean) it.next()).getFilterInfo().getFilterId())) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        String str2 = fieldmap.get("stickers");
        if (str2 != null && !Intrinsics.areEqual(str2, "") && !Intrinsics.areEqual(str2, "0")) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z && ((args.isImageEditMode() || C0TLE.LIZJ(args)) && C2268221DjV.LIZ().LIZLLL().enableImageFilterAnchor() && z2)) {
            CommerceModel commerceModelImageFilterConvert2CommerceData = C2268221DjV.LIZ().getCommerceService().imageFilterConvert2CommerceData(args.getCommerceModel(), args.getImageAlbumData().getImageAlbumItems());
            Intrinsics.checkNotNullExpressionValue(commerceModelImageFilterConvert2CommerceData, "imageFilterConvert2CommerceData(...)");
            args.setCommerceModel(commerceModelImageFilterConvert2CommerceData);
            ((ArrayList) anchors).add(new CreateAnchorInfo(13022, "", "", "", ""));
        }
        CutSameEditData cutSameEditData = args.getCutSameEditData();
        if (cutSameEditData != null && cutSameEditData.isMusicBeatTemplate()) {
            if (args.music != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (cutSameEditData.getMusicBeatTemplateMaterialCnt() != cutSameEditData.getMusicBeatTemplateMaterialUse()) {
                z4 = true;
            }
            if (!z3 && !z4) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 13037);
                jSONObject.put("source", 10);
                String cutSameMvId = args.getCutSameEditData().getCutSameMvId();
                if (cutSameMvId != null) {
                    str = cutSameMvId;
                }
                jSONObject.put("id", str);
                fieldmap.put("anchor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                return;
            }
            String cutSameMvId2 = args.getCutSameEditData().getCutSameMvId();
            if (cutSameMvId2 != null) {
                str = cutSameMvId2;
            }
            fieldmap.put("parent_video_generate_template_id", str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC744940T3x
    public final void hl(EventMapBuilder uploadParam, PublishConfigModel publishConfigModel, boolean z, C0TL7 c0tl7) {
        int iLJJLIIIJLJLI;
        Intrinsics.checkNotNullParameter(uploadParam, "uploadParam");
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobNoPublish: remoteConfigResult:");
        sb.append(publishConfigModel);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        String remoteVideoResourceId = videoPublishEditModel.getRemoteVideoResourceId();
        String str = "";
        if (remoteVideoResourceId == null) {
            remoteVideoResourceId = "";
        }
        uploadParam.appendParam("reuse_video_id", remoteVideoResourceId);
        String remoteVideoScene = videoPublishEditModel.getRemoteVideoScene();
        if (remoteVideoScene != null) {
            str = remoteVideoScene;
        }
        uploadParam.appendParam("reuse_video_scene", str);
        uploadParam.appendParam("is_edited", videoPublishEditModel.isHasModelEdited() ? 1 : 0);
        if (publishConfigModel != null) {
            iLJJLIIIJLJLI = publishConfigModel.LJJLIIIJLJLI();
        } else {
            iLJJLIIIJLJLI = 0;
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
