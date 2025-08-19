package kotlin.jvm.internal;

import X.AbstractC1628680sNL;
import X.AbstractC1722650uou;
import X.AbstractC2274651Dts;
import X.C0GU1;
import X.C0GW1;
import X.C0HW1;
import X.C0KA4;
import X.C0KDE;
import X.C0KKS;
import X.C0KL2;
import X.C0KLR;
import X.C0KPX;
import X.C0KSE;
import X.C0L0B;
import X.C0L2K;
import X.C0L2M;
import X.C0L2O;
import X.C0L46;
import X.C0L47;
import X.C0L48;
import X.C0L7W;
import X.C0L8H;
import X.C0L8Y;
import X.C0LFF;
import X.C0LKZ;
import X.C0LL5;
import X.C0R9T;
import X.C1088560eKB;
import X.C1754270vdu;
import X.C20722815wF;
import X.C2201271Ayo;
import X.C2226908hE;
import X.C2239081Cdb;
import X.C2239721Ced;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C2333271GEw;
import X.C501180JeL;
import X.C503100JhR;
import X.C503710JiQ;
import X.C520480KMp;
import X.C520490KMq;
import X.C528930Ki0;
import X.C533330Kp6;
import X.C533360Kp9;
import X.C535890KtE;
import X.C535900KtF;
import X.C567980M9h;
import X.C701360RWh;
import X.C701690RXo;
import X.C702560RaN;
import X.InterfaceC1745160vPD;
import X.InterfaceC20725015wb;
import X.InterfaceC2239111Cde;
import X.InterfaceC519960KKp;
import X.InterfaceC520450KMm;
import X.InterfaceC534120KqN;
import X.InterfaceC544500LGz;
import X.InterfaceC570150MHq;
import X.InterfaceC755700Tdt;
import Y.AConsumerS99S0100000_12;
import Y.AOSubscribeS68S0400000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.WindowManager;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import bolts.TaskCompletionSource;
import cn.ever.cloud.sdk.entity.EcAlbum;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.MomentAlbumLauncherConfig;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.android.ec.store.api.IECStoreService;
import com.bytedance.android.gamecp.host_api.cloudgame.PublishListener;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.viewModel.MvLyricViewModel;
import com.bytedance.classroom.hostapi.dependency.filepicker.CameraParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.classroom_host_impl.platform.ClassroomHostFilePicker;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.im.platform.PlatformAbility;
import com.relax.relaxframework.TapEvent;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.MomentAlbumLauncher;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import com.ss.android.ugc.aweme.album.als.recommend.AlbumRecommendLogicComponent;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.campaign_impl.cross_diversion.capcut.CrossDiversionDeeplinkRouter;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.closefriends.moment.utils.MomentMemoryManager;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.crossplatform.CrossPlatformServiceImpl;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.discover.model.TaskMentionedUser;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ecom.CommodityShareVideoComposerKt;
import com.ss.android.ugc.aweme.familiar.IPageCallback;
import com.ss.android.ugc.aweme.familiar.canvas.StorySourceType;
import com.ss.android.ugc.aweme.familiar.presenter.AvatarStoryPublishClickPresenter;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.FaceFeatureData;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.ShootTogetherResponse;
import com.ss.android.ugc.aweme.im.business.chat.foundation.dynamicarea.views.NewWorkAreaView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.net.IMFacialRequestViewModel;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseAnswerGetResponse;
import com.ss.android.ugc.aweme.im.business.mangguo.answer.response.RecognizeSenseExerciseGetResponse;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.OpenGroupStickerPublishRoute;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.ShootTogetherHelper;
import com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic.PictureMockViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListLiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.SessionListState;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.subtabs.HighIntentionTabSessionListLogic;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.model.CheckFloatingBarResponse;
import com.ss.android.ugc.aweme.im.service.model.GeneralFloatingBarExtModel;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.interaction.clonex.service.CloneXServiceBridgeImpl;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.memories.cloudalbum.albumdetail.EcAlbumDetailActivity;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.CloudAlbumServiceImpl;
import com.ss.android.ugc.aweme.memories.cloudalbum.mediachoose.EcMediaChooseActivity;
import com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.LunaShareDailyViewModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.openplatform.share.ShareDataWrapService;
import com.ss.android.ugc.aweme.openplatform.share.ShareException;
import com.ss.android.ugc.aweme.openplatform.share.ShareStage;
import com.ss.android.ugc.aweme.openplatform.share.Utils;
import com.ss.android.ugc.aweme.openplatform.share.share.SharePipeline;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.playlet.playfailed.PlayletPlayFailedUtils;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeCreationAssetMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationEditMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCreationPublishMethod;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPublishCommentPostMethod;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.CropActivity;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerSchemaService;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CallbackDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditCallbackDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDsl;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerDslFunctionsKt;
import com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.InfoStickerConfigCompatPoll;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.services.composer.flow.result.AwemeClassroomAlbumFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.ImShootTogetherFlowResult;
import com.ss.android.ugc.aweme.services.composer.flow.result.ResultHandler;
import com.ss.android.ugc.aweme.services.composer.publish.SilentPublishCallbackDsl;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.external.AuthConfig;
import com.ss.android.ugc.aweme.services.external.IECommerceIMService;
import com.ss.android.ugc.aweme.services.external.IStickPointVideoService;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.services.external.ui.BlackAreaDetectResultWrapper;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleInputParam;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.IVideoComposerService;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.services.social.VideoEditGenerateInfo;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InteractInfo;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.ICloudAlbumService;
import com.ss.android.ugc.aweme.services.social.memories.cloudalbum.model.EcAlbumDetailConfig;
import com.ss.android.ugc.aweme.services.video.ImVideoCompileService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.PublishNoLandingStack;
import com.ss.android.ugc.aweme.shortvideo.duet.switchmain.DuetSwitchMainUIComponent;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditChallengeModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.camera.sub.record.RecordUIFrameLogComponents;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.bottombar.group.child.PublishChildComponent;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.ComposerServiceImpl;
import com.ss.android.ugc.aweme.social.camera.config.SocialCameraConfig;
import com.ss.android.ugc.aweme.social.camera.service.SocialCameraRouterService;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.channel.download.DownloadCallback;
import com.ss.android.ugc.aweme.tools.draft.service.DraftToRecordNavigator;
import com.ss.android.ugc.aweme.tools.external.api.forward.ShareFromType;
import com.ss.android.ugc.aweme.tools.external.forward.VideoSharePresenter;
import com.ss.android.ugc.aweme.tools.external.forward.photos.PhotosSharePresenter;
import com.ss.android.ugc.aweme.tools.external.mpf.startrecord.HomePageStartRecordHelper;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponentV2;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorEffectPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorFullScreenComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverPanelRootComponent;
import com.ss.android.ugc.aweme.tools.infini.cover.FusionRenderBorderComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideUIComponent;
import com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.InfiniPublishMusicEntranceComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleViewComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleViewComponentV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptComponent;
import com.ss.android.ugc.gamora.recorder.commerce.RecordCommerceComponent;
import com.ss.android.vesdk.VEUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorResource;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.Mission;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.ss.ugc.aweme.sharetostory.ShareVideoToStoryModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS286S0300000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS90S0400000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class ALambdaS235S0300000_12 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, MvChoosePhotoScene mvChoosePhotoScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = mvChoosePhotoScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, EditRootScene editRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = editRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C0KA4 c0ka4, JSONObject jSONObject, JSONObject jSONObject2, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0ka4;
        this.l2 = jSONObject;
        this.l0 = jSONObject2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C0KDE c0kde, C0KDE c0kde2, CompletionBlock<C0KDE> completionBlock, Activity activity) {
        super(1);
        this.$t = activity;
        this.l2 = c0kde;
        this.l1 = c0kde2;
        this.l0 = completionBlock;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C0KKS c0kks, C0KKS c0kks2, List<? extends EditorResource> list, XPoiCreationEditMethod xPoiCreationEditMethod) {
        super(1);
        this.$t = xPoiCreationEditMethod;
        this.l1 = c0kks;
        this.l0 = c0kks2;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(InterfaceC519960KKp interfaceC519960KKp, InterfaceC519960KKp interfaceC519960KKp2, XPoiCreationPublishMethod xPoiCreationPublishMethod, List<? extends EditorResource> list) {
        super(1);
        this.$t = list;
        this.l1 = interfaceC519960KKp;
        this.l2 = interfaceC519960KKp2;
        this.l0 = xPoiCreationPublishMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C0KL2 c0kl2, LifeCreationAssetMethod lifeCreationAssetMethod, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0kl2;
        this.l2 = lifeCreationAssetMethod;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(InterfaceC520450KMm interfaceC520450KMm, AVPublishInfo aVPublishInfo, AVMusic aVMusic, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC520450KMm;
        this.l2 = aVPublishInfo;
        this.l0 = aVMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C528930Ki0 c528930Ki0, C528930Ki0 c528930Ki02, Map<String, Object> map, PublishListener publishListener) {
        super(1);
        this.$t = publishListener;
        this.l1 = c528930Ki0;
        this.l0 = c528930Ki02;
        this.l2 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C533330Kp6 c533330Kp6, C533330Kp6 c533330Kp62, IMFacialRequestViewModel iMFacialRequestViewModel, Function1<? super RecognizeSenseExerciseGetResponse, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c533330Kp6;
        this.l2 = c533330Kp62;
        this.l0 = iMFacialRequestViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C533360Kp9 c533360Kp9, C533360Kp9 c533360Kp92, IMFacialRequestViewModel iMFacialRequestViewModel, Function1<? super RecognizeSenseAnswerGetResponse, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c533360Kp9;
        this.l2 = c533360Kp92;
        this.l0 = iMFacialRequestViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C0L0B c0l0b, RouteIntent routeIntent, Context context, int i) {
        super(1);
        this.$t = i;
        this.l2 = c0l0b;
        this.l1 = routeIntent;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C0L46 c0l46, C0L46 c0l462, Function2<? super C0L46, ? super C0L47, Unit> function2, C0L47 c0l47) {
        super(1);
        this.$t = c0l47;
        this.l2 = c0l46;
        this.l1 = c0l462;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C0L7W c0l7w, C0L7W c0l7w2, Context context, Ref.ObjectRef<Pair<Integer, Integer>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = c0l7w;
        this.l0 = c0l7w2;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(InterfaceC544500LGz interfaceC544500LGz, InterfaceC544500LGz interfaceC544500LGz2, ShareDataWrapService shareDataWrapService, AbstractC1628680sNL<C0LFF> abstractC1628680sNL) {
        super(1);
        this.$t = abstractC1628680sNL;
        this.l1 = interfaceC544500LGz;
        this.l2 = interfaceC544500LGz2;
        this.l0 = shareDataWrapService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C0R9T c0r9t, EditComposerCompat editComposerCompat, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0r9t;
        this.l0 = editComposerCompat;
        this.l2 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Activity activity, Activity activity2, C0L48 c0l48, Function1<? super VideoComposer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = activity;
        this.l1 = activity2;
        this.l0 = c0l48;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Activity activity, Activity activity2, Bundle bundle, Function1<Object, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(Activity activity, Fragment fragment, FaceFeaturePickMessage faceFeaturePickMessage, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = fragment;
        this.l2 = faceFeaturePickMessage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Activity activity, Activity activity2, ShootTogetherEntryData shootTogetherEntryData, Function1<? super STShootResult, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = activity;
        this.l1 = activity2;
        this.l2 = shootTogetherEntryData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(Activity activity, CloudAlbumServiceImpl cloudAlbumServiceImpl, EcAlbumDetailConfig ecAlbumDetailConfig, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = cloudAlbumServiceImpl;
        this.l1 = ecAlbumDetailConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(Activity activity, StoryPublishInfo storyPublishInfo, Ref.IntRef intRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = storyPublishInfo;
        this.l1 = intRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Activity activity, Activity activity2, Function1<? super STShootResult, Unit> function1, ShootTogetherEntryData shootTogetherEntryData) {
        super(1);
        this.$t = shootTogetherEntryData;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Context context, Context context2, C0L46 c0l46, Function2<? super C0L46, ? super C0L47, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = context;
        this.l2 = context2;
        this.l1 = c0l46;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Context context, Context context2, Uri uri, Continuation<? super String> continuation) {
        super(1);
        this.$t = continuation;
        this.l1 = context;
        this.l2 = context2;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Context context, Context context2, Uri uri, Ref.ObjectRef<File> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = context;
        this.l2 = context2;
        this.l1 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(Context context, CrossDiversionDeeplinkRouter crossDiversionDeeplinkRouter, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = crossDiversionDeeplinkRouter;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Context context, Context context2, DraftToRecordNavigator draftToRecordNavigator, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l0 = context;
        this.l2 = context2;
        this.l1 = draftToRecordNavigator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(Context context, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l2 = intRef;
        this.l1 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(Uri uri, SocialCameraConfig socialCameraConfig, Activity activity, int i) {
        super(1);
        this.$t = i;
        this.l2 = uri;
        this.l1 = socialCameraConfig;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Bundle bundle, Bundle bundle2, Creation creation, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = bundle;
        this.l1 = bundle2;
        this.l2 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(FragmentActivity fragmentActivity, ClassroomHostFilePicker classroomHostFilePicker, CameraParam cameraParam, int i) {
        super(1);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l2 = classroomHostFilePicker;
        this.l1 = cameraParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Conversation conversation, Conversation conversation2, SessionInfo sessionInfo, Function2<? super AbstractC1722650uou, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = conversation;
        this.l2 = conversation2;
        this.l0 = sessionInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Message message, Message message2, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
        super(1);
        this.$t = map2;
        this.l0 = message;
        this.l2 = message2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(IMGuessFacialFragment iMGuessFacialFragment, IMGuessFacialFragment iMGuessFacialFragment2, Pair<String, String> pair, Map<String, ? extends List<Integer>> map) {
        super(1);
        this.$t = map;
        this.l2 = iMGuessFacialFragment;
        this.l1 = iMGuessFacialFragment2;
        this.l0 = pair;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(CubeConfig cubeConfig, CubeConfig cubeConfig2, CubeInternalSchemaModel cubeInternalSchemaModel, Ref.ObjectRef<Throwable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l0 = cubeConfig;
        this.l2 = cubeConfig2;
        this.l1 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(MomentMemoryManager momentMemoryManager, MomentMemoryManager momentMemoryManager2, List<String> list, Activity activity) {
        super(1);
        this.$t = activity;
        this.l2 = momentMemoryManager;
        this.l1 = momentMemoryManager2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(AVPublishInfo aVPublishInfo, AVPublishInfo aVPublishInfo2, C0KLR c0klr, List<PoiCommentImage> list) {
        super(1);
        this.$t = list;
        this.l1 = aVPublishInfo;
        this.l2 = aVPublishInfo2;
        this.l0 = c0klr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(AVPublishInfo aVPublishInfo, XPoiPublishCommentPostMethod xPoiPublishCommentPostMethod, InterfaceC520450KMm interfaceC520450KMm, int i) {
        super(1);
        this.$t = i;
        this.l1 = aVPublishInfo;
        this.l2 = xPoiPublishCommentPostMethod;
        this.l0 = interfaceC520450KMm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(OpenGroupStickerPublishRoute openGroupStickerPublishRoute, Context context, Conversation conversation, int i) {
        super(1);
        this.$t = i;
        this.l2 = openGroupStickerPublishRoute;
        this.l0 = context;
        this.l1 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(RipsSessionListLiveViewModel ripsSessionListLiveViewModel, RipsSessionListLiveViewModel ripsSessionListLiveViewModel2, Conversation conversation, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = ripsSessionListLiveViewModel;
        this.l1 = ripsSessionListLiveViewModel2;
        this.l0 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(HighIntentionTabSessionListLogic highIntentionTabSessionListLogic, Ref.BooleanRef booleanRef, TraceLog traceLog, int i) {
        super(1);
        this.$t = i;
        this.l2 = highIntentionTabSessionListLogic;
        this.l0 = booleanRef;
        this.l1 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(LunaShareDailyViewModel lunaShareDailyViewModel, LunaShareDailyViewModel lunaShareDailyViewModel2, WeakReference<FragmentActivity> weakReference, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l2 = lunaShareDailyViewModel;
        this.l1 = lunaShareDailyViewModel2;
        this.l0 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(SharePipeline sharePipeline, ShareDataWrapService shareDataWrapService, ShareDataWrapService shareDataWrapService2, int i) {
        super(1);
        this.$t = i;
        this.l2 = sharePipeline;
        this.l1 = shareDataWrapService;
        this.l0 = shareDataWrapService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(PropDetailFeedPanel propDetailFeedPanel, PropDetailFeedPanel propDetailFeedPanel2, TaskCompletionSource<C0GU1> taskCompletionSource, bolts.Continuation<C0GU1, Void> continuation) {
        super(1);
        this.$t = continuation;
        this.l2 = propDetailFeedPanel;
        this.l1 = propDetailFeedPanel2;
        this.l0 = taskCompletionSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(BizDataCompat bizDataCompat, DataConfigCompat dataConfigCompat, CameraComposer cameraComposer, int i) {
        super(1);
        this.$t = i;
        this.l0 = bizDataCompat;
        this.l2 = dataConfigCompat;
        this.l1 = cameraComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(Creation creation, Activity activity, ComposerServiceImpl composerServiceImpl, int i) {
        super(1);
        this.$t = i;
        this.l1 = creation;
        this.l0 = activity;
        this.l2 = composerServiceImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Creation creation, Creation creation2, Bundle bundle, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = creation;
        this.l0 = creation2;
        this.l2 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(IAVProcessService.CompileResult compileResult, IAVProcessService.CompiledCallBack compiledCallBack, ImVideoCompileService imVideoCompileService, int i) {
        super(1);
        this.$t = i;
        this.l1 = compileResult;
        this.l0 = compiledCallBack;
        this.l2 = imVideoCompileService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(IVideoComposerService iVideoComposerService, CropActivity cropActivity, AvatarStoryPublishClickPresenter avatarStoryPublishClickPresenter, int i) {
        super(1);
        this.$t = i;
        this.l1 = iVideoComposerService;
        this.l0 = cropActivity;
        this.l2 = avatarStoryPublishClickPresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(StoryPublishInfo storyPublishInfo, StoryPublishInfo storyPublishInfo2, ISocialVideoEditGenerator iSocialVideoEditGenerator, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l1 = storyPublishInfo;
        this.l0 = storyPublishInfo2;
        this.l2 = iSocialVideoEditGenerator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(DownloadCallback downloadCallback, Bundle bundle, File file, int i) {
        super(1);
        this.$t = i;
        this.l0 = downloadCallback;
        this.l2 = bundle;
        this.l1 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(VideoSharePresenter videoSharePresenter, BlackAreaDetectResultWrapper blackAreaDetectResultWrapper, CanvasNewStyleConfig canvasNewStyleConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = videoSharePresenter;
        this.l0 = blackAreaDetectResultWrapper;
        this.l1 = canvasNewStyleConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(PhotosSharePresenter photosSharePresenter, C2226908hE c2226908hE, CanvasNewStyleInputParam canvasNewStyleInputParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = photosSharePresenter;
        this.l1 = c2226908hE;
        this.l0 = canvasNewStyleInputParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(ShareVideoToStoryModel shareVideoToStoryModel, C0L8H c0l8h, Integer num, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareVideoToStoryModel;
        this.l2 = c0l8h;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(List list, List<String> list2, C567980M9h c567980M9h, Function2<? super String, ? super String, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = c567980M9h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(List list, List<PoiCommentImage> list2, AVPublishInfo aVPublishInfo, C0KLR c0klr) {
        super(1);
        this.$t = c0klr;
        this.l0 = list;
        this.l1 = list2;
        this.l2 = aVPublishInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Continuation continuation, Continuation<? super Unit> continuation2, InfoStickerConfigCompat infoStickerConfigCompat, C0GU1 c0gu1) {
        super(1);
        this.$t = c0gu1;
        this.l1 = continuation;
        this.l0 = continuation2;
        this.l2 = infoStickerConfigCompat;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Function0 function0, Function0<Unit> function02, EcMediaChooseActivity ecMediaChooseActivity, Function0<Unit> function03) {
        super(1);
        this.$t = function03;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = ecMediaChooseActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Function0 function0, Function0<Boolean> function02, Function0<Unit> function03, Function0<Unit> function04) {
        super(1);
        this.$t = function04;
        this.l2 = function0;
        this.l1 = function02;
        this.l0 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Function1 function1, Function1<? super C520480KMp, Unit> function12, C520480KMp c520480KMp, Event event) {
        super(1);
        this.$t = event;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = c520480KMp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Function1 function1, Function1<? super Boolean, Unit> function12, Activity activity, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Function2 function2, Function2<? super String, ? super WindowManager, Unit> function22, Function2<? super String, ? super Integer, Unit> function23, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = function2;
        this.l2 = function22;
        this.l0 = function23;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Ref.IntRef intRef, Ref.IntRef intRef2, InterfaceC20725015wb interfaceC20725015wb, Ref.ObjectRef<WeakReference<Activity>> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = intRef;
        this.l1 = intRef2;
        this.l0 = interfaceC20725015wb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Ref.IntRef intRef, Ref.IntRef intRef2, MvLyricViewModel mvLyricViewModel, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = intRef;
        this.l2 = intRef2;
        this.l0 = mvLyricViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(Ref.ObjectRef objectRef, Ref.ObjectRef<List<String>> objectRef2, List<Pair<String, Aweme>> list, Ref.BooleanRef booleanRef) {
        super(1);
        this.$t = booleanRef;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(JSONObject jSONObject, JSONObject jSONObject2, Function3<? super String, ? super Boolean, ? super String, Unit> function3, InterfaceC2239111Cde interfaceC2239111Cde) {
        super(1);
        this.$t = interfaceC2239111Cde;
        this.l1 = jSONObject;
        this.l0 = jSONObject2;
        this.l2 = function3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            case 58:
                return invoke$58(this, obj);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this, obj);
            case 60:
                return invoke$60(this, obj);
            case 61:
                return invoke$61(this, obj);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this, obj);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this, obj);
            case 64:
                return invoke$64(this, obj);
            case 65:
                return invoke$65(this, obj);
            case 66:
                return invoke$66(this, obj);
            case 67:
                return invoke$67(this, obj);
            case 68:
                return invoke$68(this, obj);
            case 69:
                return invoke$69(this, obj);
            case 70:
                return invoke$70(this, obj);
            case 71:
                return invoke$71(this, obj);
            case 72:
                return invoke$72(this, obj);
            case 73:
                return invoke$73(this, obj);
            case 74:
                return invoke$74(this, obj);
            case 75:
                return invoke$75(this, obj);
            case 76:
                return invoke$76(this, obj);
            case 77:
                return invoke$77(this, obj);
            case 78:
                return invoke$78(this, obj);
            case 79:
                return invoke$79(this, obj);
            case 80:
                return invoke$80(this, obj);
            case 81:
                return invoke$81(this, obj);
            case 82:
                return invoke$82(this, obj);
            case 83:
                return invoke$83(this, obj);
            case 84:
                return invoke$84(this, obj);
            case 85:
                return invoke$85(this, obj);
            case 86:
                return invoke$86(this, obj);
            case 87:
                return invoke$87(this, obj);
            case 88:
                return invoke$88(this, obj);
            case 89:
                return invoke$89(this, obj);
            case 90:
                return invoke$90(this, obj);
            case 91:
                return invoke$91(this, obj);
            case 92:
                return invoke$92(this, obj);
            case 93:
                return invoke$93(this, obj);
            case 94:
                return invoke$94(this, obj);
            case 95:
                return invoke$95(this, obj);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this, obj);
            case 97:
                return invoke$97(this, obj);
            case 98:
                return invoke$98(this, obj);
            case 99:
                return invoke$99(this, obj);
            case 100:
                return invoke$100(this, obj);
            case 101:
                return invoke$101(this, obj);
            case 102:
                return invoke$102(this, obj);
            case 103:
                return invoke$103(this, obj);
            case 104:
                return invoke$104(this, obj);
            case 105:
                return invoke$105(this, obj);
            case 106:
                return invoke$106(this, obj);
            case 107:
                return invoke$107(this, obj);
            case 108:
                return invoke$108(this, obj);
            case 109:
                return invoke$109(this, obj);
            case 110:
                return invoke$110(this, obj);
            case 111:
                return invoke$111(this, obj);
            case 112:
                return invoke$112(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AIImageExpandUIComponent aIImageExpandUIComponent = new AIImageExpandUIComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        aIImageExpandUIComponent.afterInit$als_release(jUptimeMillis);
        return aIImageExpandUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        FusionRenderBorderComponent fusionRenderBorderComponent = new FusionRenderBorderComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        fusionRenderBorderComponent.afterInit$als_release(jUptimeMillis);
        return fusionRenderBorderComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        CoverPanelRootComponent coverPanelRootComponent = new CoverPanelRootComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        coverPanelRootComponent.afterInit$als_release(jUptimeMillis);
        return coverPanelRootComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSlideUIComponent infiniSlideUIComponent = new InfiniSlideUIComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        infiniSlideUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniSlideUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMomentEditBottomBarComponent infiniMomentEditBottomBarComponent = new InfiniMomentEditBottomBarComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        infiniMomentEditBottomBarComponent.afterInit$als_release(jUptimeMillis);
        return infiniMomentEditBottomBarComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSubtitleViewComponent infiniSubtitleViewComponent = new InfiniSubtitleViewComponent(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        infiniSubtitleViewComponent.afterInit$als_release(jUptimeMillis);
        return infiniSubtitleViewComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSubtitleViewComponentV2 infiniSubtitleViewComponentV2 = new InfiniSubtitleViewComponentV2(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        infiniSubtitleViewComponentV2.afterInit$als_release(jUptimeMillis);
        return infiniSubtitleViewComponentV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity activity = (Activity) aLambdaS235S0300000_12.l0;
        final Fragment fragment = (Fragment) aLambdaS235S0300000_12.l1;
        final FaceFeaturePickMessage faceFeaturePickMessage = (FaceFeaturePickMessage) aLambdaS235S0300000_12.l2;
        execute.asyncService(activity, "startShootTogether", new IExternalService.ServiceLoadCallback() { // from class: X.0JcI
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                try {
                    execute.imService().preloadAvEnv();
                    service.uiService().storyService().sendMsgToEffect(fragment, faceFeaturePickMessage);
                } catch (AbstractMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ToolsServiceHelper$sendMsgToEffect$1$1", "olo", "java/lang/AbstractMethodError", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS235S0300000_12.l0;
        final ShootTogetherEntryData shootTogetherEntryData = (ShootTogetherEntryData) aLambdaS235S0300000_12.l1;
        final Function1 function1 = (Function1) aLambdaS235S0300000_12.l2;
        execute.asyncService(activity, "startShootTogether", new IExternalService.ServiceLoadCallback() { // from class: X.0JcJ
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                ShootTogetherHelper.LJIILLIIL("start camera: " + shootTogetherEntryData);
                try {
                    service.uiService().storyService().startShootTogether(activity, shootTogetherEntryData, function1);
                } catch (AbstractMethodError e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.ToolsServiceHelper$startShootTogether$1$1", "olo", "java/lang/AbstractMethodError", ProfileManager.VERSION);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditStickerAdaptComponent editStickerAdaptComponent = new EditStickerAdaptComponent((EditRootScene) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        editStickerAdaptComponent.afterInit$als_release(jUptimeMillis);
        return editStickerAdaptComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ((C0L0B) aLambdaS235S0300000_12.l2).LIZ((RouteIntent) aLambdaS235S0300000_12.l1, (Context) aLambdaS235S0300000_12.l0, execute);
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService call = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(call, "$this$call");
        call.shareCommodityService().getVideoPublishModelBySilent((Activity) aLambdaS235S0300000_12.l0, (Bundle) aLambdaS235S0300000_12.l2, (Function1) aLambdaS235S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IECStoreService iECStoreService = (IECStoreService) obj;
        if (iECStoreService != null) {
            iECStoreService.addBrandMallFractionListener((Function2) aLambdaS235S0300000_12.l1, (Function2) aLambdaS235S0300000_12.l2, (Function1) aLambdaS235S0300000_12.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        CommodityShareVideoComposerKt.LIZIZ((Context) aLambdaS235S0300000_12.l0, (C0L46) aLambdaS235S0300000_12.l2, (BlackAreaDetectResultWrapper) obj, (Function2) aLambdaS235S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CloneXServiceBridgeImpl) aLambdaS235S0300000_12.l2).LJFF((Context) aLambdaS235S0300000_12.l0, (User) aLambdaS235S0300000_12.l1, "friends_avatar_detail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CloneXServiceBridgeImpl) aLambdaS235S0300000_12.l2).LJFF((Context) aLambdaS235S0300000_12.l0, (User) aLambdaS235S0300000_12.l1, "friends_avatar_detail");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ShareDataWrapService it = (ShareDataWrapService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((SharePipeline) aLambdaS235S0300000_12.l2).LJFF.LIZ(((ShareDataWrapService) aLambdaS235S0300000_12.l1).LIZIZ, "checkShare");
        return ((ShareDataWrapService) aLambdaS235S0300000_12.l0).LIZIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        InterfaceC534120KqN it = (InterfaceC534120KqN) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.onGetModifyPropertyMsg((Message) aLambdaS235S0300000_12.l0, (Map) aLambdaS235S0300000_12.l2, (Map) aLambdaS235S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ((Boolean) obj).booleanValue();
        PoiImageDownloadHelper.LJIIJJI((AVPublishInfo) aLambdaS235S0300000_12.l1, C0KPX.LIZ(((C0KLR) aLambdaS235S0300000_12.l2).getContextProviderFactory()), (List) aLambdaS235S0300000_12.l0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        SilentPublishCallbackDsl silentPublishCallback = (SilentPublishCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(silentPublishCallback, "$this$silentPublishCallback");
        silentPublishCallback.onPublish(new ALambdaS235S0300000_12((AVPublishInfo) aLambdaS235S0300000_12.l1, (XPoiPublishCommentPostMethod) aLambdaS235S0300000_12.l2, (InterfaceC520450KMm) aLambdaS235S0300000_12.l0, 54));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.silentPublishCallback(new ALambdaS235S0300000_12((AVPublishInfo) aLambdaS235S0300000_12.l1, (XPoiPublishCommentPostMethod) aLambdaS235S0300000_12.l2, (InterfaceC520450KMm) aLambdaS235S0300000_12.l0, 55));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordUIFrameLogComponents recordUIFrameLogComponents = new RecordUIFrameLogComponents(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        recordUIFrameLogComponents.afterInit$als_release(jUptimeMillis);
        return recordUIFrameLogComponents;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        RecordCommerceComponent recordCommerceComponent = new RecordCommerceComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        recordCommerceComponent.afterInit$als_release(jUptimeMillis);
        return recordCommerceComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS235S0300000_12.l0;
        final ClassroomHostFilePicker classroomHostFilePicker = (ClassroomHostFilePicker) aLambdaS235S0300000_12.l2;
        String str = classroomHostFilePicker.LIZJ;
        final CameraParam cameraParam = (CameraParam) aLambdaS235S0300000_12.l1;
        execute.asyncService(fragmentActivity, str, new SimpleServiceLoadCallback() { // from class: X.0K5C
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final ClassroomHostFilePicker classroomHostFilePicker2 = classroomHostFilePicker;
                final FragmentActivity fragmentActivity2 = fragmentActivity;
                final CameraParam cameraParam2 = cameraParam;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0K5F
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return classroomHostFilePicker2.LIZJ;
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str2, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        List<String> second;
                        List<String> first;
                        List<MediaModel> mediaModelList;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        ClassroomHostFilePicker classroomHostFilePicker3 = classroomHostFilePicker2;
                        FragmentActivity fragmentActivity3 = fragmentActivity2;
                        CameraParam cameraParam3 = cameraParam2;
                        String str3 = cameraParam3.LIZLLL;
                        C0K5G c0k5g = cameraParam3.LIZ;
                        classroomHostFilePicker3.getClass();
                        if (z) {
                            ArrayList arrayList = new ArrayList();
                            if (flowPage == FlowPage.ALBUM && Intrinsics.areEqual(actionTag, classroomHostFilePicker3.LIZIZ) && (iFlowResult instanceof AwemeClassroomAlbumFlowResult) && (mediaModelList = ((AwemeClassroomAlbumFlowResult) iFlowResult).getMediaModelList()) != null) {
                                Iterator<T> it = mediaModelList.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(ClassroomHostFilePicker.LIZ(fragmentActivity3, (MediaModel) it.next()));
                                }
                            }
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, classroomHostFilePicker3.LIZ) && (iFlowResult instanceof EditorCompileFlowResult)) {
                                EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                                Pair<List<String>, List<String>> result = editorCompileFlowResult.getResult();
                                if (result != null && (first = result.getFirst()) != null) {
                                    Iterator<T> it2 = first.iterator();
                                    while (it2.hasNext()) {
                                        arrayList.add(ClassroomHostFilePicker.LIZIZ(2, (String) it2.next(), str3));
                                    }
                                }
                                Pair<List<String>, List<String>> result2 = editorCompileFlowResult.getResult();
                                if (result2 != null && (second = result2.getSecond()) != null) {
                                    Iterator<T> it3 = second.iterator();
                                    while (it3.hasNext()) {
                                        File file = new File((String) it3.next());
                                        if (FilesKt__UtilsKt.getExtension(file).length() == 0) {
                                            File parentFile = file.getParentFile();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(file.getName());
                                            sb.append(".mp4");
                                            File file2 = new File(parentFile, StringBuilderCache.release(sb));
                                            file.renameTo(file2);
                                            file = file2;
                                        }
                                        String absolutePath = file.getAbsolutePath();
                                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                                        arrayList.add(ClassroomHostFilePicker.LIZIZ(1, absolutePath, str3));
                                    }
                                }
                            }
                            if (c0k5g != null) {
                                c0k5g.LIZ(arrayList);
                            }
                        }
                    }
                });
                ClassroomHostFilePicker classroomHostFilePicker3 = classroomHostFilePicker;
                CameraParam cameraParam3 = cameraParam;
                classroomHostFilePicker3.getClass();
                Creation creation = CreationDslKt.creation(new ALambdaS485S0200000_12(classroomHostFilePicker3, cameraParam3, 10));
                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, fragmentActivity, new CameraComposer(null, null, null, null, null, null, null, null), new EditComposerCompat(), creation.getPublish(), creation.getBizData(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 384, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        DuetSwitchMainUIComponent duetSwitchMainUIComponent = new DuetSwitchMainUIComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        duetSwitchMainUIComponent.afterInit$als_release(jUptimeMillis);
        return duetSwitchMainUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0L2K c0l2k = new C0L2K((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        c0l2k.afterInit$als_release(jUptimeMillis);
        return c0l2k;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0L2M c0l2m = new C0L2M((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        c0l2m.afterInit$als_release(jUptimeMillis);
        return c0l2m;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0L2O c0l2o = new C0L2O((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        c0l2o.afterInit$als_release(jUptimeMillis);
        return c0l2o;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        PublishChildComponent publishChildComponent = new PublishChildComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        publishChildComponent.afterInit$als_release(jUptimeMillis);
        return publishChildComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniPublishMusicEntranceComponent infiniPublishMusicEntranceComponent = new InfiniPublishMusicEntranceComponent(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        infiniPublishMusicEntranceComponent.afterInit$als_release(jUptimeMillis);
        return infiniPublishMusicEntranceComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onIntentTransient(new ALambdaS235S0300000_12((Creation) aLambdaS235S0300000_12.l1, (Creation) aLambdaS235S0300000_12.l0, (Bundle) aLambdaS235S0300000_12.l2, (Function1<? super Boolean, Unit>) 70));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS235S0300000_12((Creation) aLambdaS235S0300000_12.l1, (Creation) aLambdaS235S0300000_12.l0, (Bundle) aLambdaS235S0300000_12.l2, (Function1<? super Boolean, Unit>) 71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        EditCallbackDsl editCallback = (EditCallbackDsl) obj;
        Intrinsics.checkNotNullParameter(editCallback, "$this$editCallback");
        editCallback.onIntentTransient(new ALambdaS235S0300000_12((Bundle) aLambdaS235S0300000_12.l0, (Bundle) aLambdaS235S0300000_12.l1, (Creation) aLambdaS235S0300000_12.l2, (Function1<? super Boolean, Unit>) 75));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        CallbackDsl callback = (CallbackDsl) obj;
        Intrinsics.checkNotNullParameter(callback, "$this$callback");
        callback.editCallback(new ALambdaS235S0300000_12((Bundle) aLambdaS235S0300000_12.l0, (Bundle) aLambdaS235S0300000_12.l1, (Creation) aLambdaS235S0300000_12.l2, (Function1<? super Boolean, Unit>) 76));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        List infoStickerConfig = (List) obj;
        Intrinsics.checkNotNullParameter(infoStickerConfig, "infoStickerConfig");
        return Observable.create(new AOSubscribeS68S0400000_12((Activity) aLambdaS235S0300000_12.l0, infoStickerConfig, (StoryPublishInfo) aLambdaS235S0300000_12.l2, (Ref.IntRef) aLambdaS235S0300000_12.l1, 2));
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS235S0300000_12.l0;
        final Function1 function1 = (Function1) aLambdaS235S0300000_12.l2;
        final ShootTogetherEntryData shootTogetherEntryData = (ShootTogetherEntryData) aLambdaS235S0300000_12.l1;
        execute.asyncService(activity, "", new IExternalService.ServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMShootTogetherUtil$startShootTogether$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                final IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final Function1<STShootResult, Unit> function12 = function1;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMShootTogetherUtil$createCallback2$1
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "IMShootTogetherFlowControlCallback";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, final IFlowResult iFlowResult, String mediaSource) {
                        Function1<STShootResult, Unit> function13;
                        Integer first;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (z && flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "IMShootTogetherFlowControl") && (iFlowResult instanceof ImShootTogetherFlowResult) && (function13 = function12) != null) {
                            ImShootTogetherFlowResult imShootTogetherFlowResult = (ImShootTogetherFlowResult) iFlowResult;
                            UrlModel urlModel = imShootTogetherFlowResult.getUrlModel();
                            Pair<Integer, Integer> sizePair = imShootTogetherFlowResult.getSizePair();
                            Integer second = null;
                            if (sizePair != null) {
                                first = sizePair.getFirst();
                            } else {
                                first = null;
                            }
                            Pair<Integer, Integer> sizePair2 = imShootTogetherFlowResult.getSizePair();
                            if (sizePair2 != null) {
                                second = sizePair2.getSecond();
                            }
                            final IComposerService iComposerService = iComposerServiceComposerService;
                            function13.invoke(new STShootResult(urlModel, first, second, new InterfaceC570150MHq() { // from class: com.ss.android.ugc.aweme.story.shootvideo.edit.IMShootTogetherUtil$createCallback2$1$onResult$1
                                @Override // X.InterfaceC570150MHq
                                public final void onApiError(Throwable e) {
                                    ResultHandler resultHandler;
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    ImShootTogetherFlowResult imShootTogetherFlowResult2 = (ImShootTogetherFlowResult) iFlowResult;
                                    if (imShootTogetherFlowResult2 != null && (resultHandler = imShootTogetherFlowResult2.getResultHandler()) != null) {
                                        resultHandler.onApiError(e);
                                    }
                                }

                                @Override // X.InterfaceC570150MHq
                                public final void onNext(ShootTogetherResponse shootTogetherResponse) {
                                    ResultHandler resultHandler;
                                    ImShootTogetherFlowResult imShootTogetherFlowResult2 = (ImShootTogetherFlowResult) iFlowResult;
                                    if (imShootTogetherFlowResult2 != null && (resultHandler = imShootTogetherFlowResult2.getResultHandler()) != null) {
                                        resultHandler.onNext(shootTogetherResponse);
                                    }
                                    MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS843S0100000_12(iComposerService, 329));
                                }
                            }));
                        }
                    }
                });
                Creation creation = CreationDslKt.creation(new ALambdaS896S0100000_12(shootTogetherEntryData, 954));
                Activity activity2 = activity;
                CameraComposer camera = creation.getCamera();
                Intrinsics.checkNotNull(camera);
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                iComposerServiceComposerService.startCamera(activity2, camera, infiniEditor, creation.getPublish(), creation.getBizData(), (DataConfig) null, creation.getFeatureConfig(), creation.getFlowConfig(), (AlbumComposer) null, creation.getCallback());
                CreativeMonitorExperiment.LJII("im_shoot", new ALambdaS896S0100000_12(shootTogetherEntryData, 955));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        VideoSharePresenter videoSharePresenter = (VideoSharePresenter) aLambdaS235S0300000_12.l2;
        videoSharePresenter.LJI.invoke(videoSharePresenter.LJIIIIZZ, (BlackAreaDetectResultWrapper) aLambdaS235S0300000_12.l0, (CanvasNewStyleConfig) aLambdaS235S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ADVEditorPreviewComponent aDVEditorPreviewComponent = new ADVEditorPreviewComponent(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        aDVEditorPreviewComponent.afterInit$als_release(jUptimeMillis);
        return aDVEditorPreviewComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ADVEditorBottomBarComponentV2 aDVEditorBottomBarComponentV2 = new ADVEditorBottomBarComponentV2(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        aDVEditorBottomBarComponentV2.afterInit$als_release(jUptimeMillis);
        return aDVEditorBottomBarComponentV2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ADVEditorFullScreenComponent aDVEditorFullScreenComponent = new ADVEditorFullScreenComponent(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        aDVEditorFullScreenComponent.afterInit$als_release(jUptimeMillis);
        return aDVEditorFullScreenComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ADVEditorMusicPanelComponent aDVEditorMusicPanelComponent = new ADVEditorMusicPanelComponent(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        aDVEditorMusicPanelComponent.afterInit$als_release(jUptimeMillis);
        return aDVEditorMusicPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ADVEditorEffectPanelComponent aDVEditorEffectPanelComponent = new ADVEditorEffectPanelComponent(it, (AbstractC2274651Dts) aLambdaS235S0300000_12.l1);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        aDVEditorEffectPanelComponent.afterInit$als_release(jUptimeMillis);
        return aDVEditorEffectPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AIImageExpandUIComponent aIImageExpandUIComponent = new AIImageExpandUIComponent((AbstractC2274651Dts) aLambdaS235S0300000_12.l1, it);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        aIImageExpandUIComponent.afterInit$als_release(jUptimeMillis);
        return aIImageExpandUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Intrinsics.checkNotNullParameter((TapEvent) obj, "<unused var>");
        if (((Boolean) ((Function0) aLambdaS235S0300000_12.l2).invoke()).booleanValue()) {
            ((Function0) aLambdaS235S0300000_12.l1).invoke();
        } else {
            ((Function0) aLambdaS235S0300000_12.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C2239081Cdb c2239081Cdb = C2239081Cdb.LIZ;
        JSONObject jSONObject = (JSONObject) aLambdaS235S0300000_12.l1;
        c2239081Cdb.LIZIZ(jSONObject, new ALambdaS82S1300000_12((Function3) aLambdaS235S0300000_12.l0, (Function3<? super String, ? super Boolean, ? super String, Unit>) aLambdaS235S0300000_12.l2, (InterfaceC2239111Cde) jSONObject, (JSONObject) it, (String) 0));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ?? it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload error ");
        sb.append(((CubeConfig) aLambdaS235S0300000_12.l0).getScene());
        sb.append(", ");
        sb.append(((CubeInternalSchemaModel) aLambdaS235S0300000_12.l2).getSchema());
        C2333271GEw.LIZJ(StringBuilderCache.release(sb), it);
        ((Ref.ObjectRef) aLambdaS235S0300000_12.l1).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        final Continuation continuation = (Continuation) obj;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        IAVEffectService iAVEffectService = (IAVEffectService) aLambdaS235S0300000_12.l2;
        Context applicationContext = ((Context) aLambdaS235S0300000_12.l0).getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        iAVEffectService.buildEffectPlatform(applicationContext, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0KpQ
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
            public final void finish(C0GU1 c0gu1) {
                Continuation<C0GU1> continuation2 = continuation;
                Result.m1866constructorimpl(c0gu1);
                continuation2.resumeWith(c0gu1);
            }
        }, (Function1) aLambdaS235S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ((C0KDE) aLambdaS235S0300000_12.l2).setBusinessCode(1);
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aLambdaS235S0300000_12.l1, (C0KDE) aLambdaS235S0300000_12.l2, null, 2, null);
        LargeFontModeService.LIZ().restartApp((Activity) aLambdaS235S0300000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ((C0KDE) aLambdaS235S0300000_12.l2).setBusinessCode(2);
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) aLambdaS235S0300000_12.l1, (C0KDE) aLambdaS235S0300000_12.l2, null, 2, null);
        DuxToast.showText((Activity) aLambdaS235S0300000_12.l0, "网络请求失败，请稍后再试");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AlbumRecommendLogicComponent albumRecommendLogicComponent = new AlbumRecommendLogicComponent(it);
        ((MvChoosePhotoScene) aLambdaS235S0300000_12.l1).setAlbumRecommendApi(albumRecommendLogicComponent);
        ((AlsComponentBuilder) aLambdaS235S0300000_12.l2).getClass();
        albumRecommendLogicComponent.afterInit$als_release(jUptimeMillis);
        return albumRecommendLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String str;
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Context context = (Context) aLambdaS235S0300000_12.l0;
        HashMap<String, String> map = ((CrossDiversionDeeplinkRouter) aLambdaS235S0300000_12.l2).logExtraMap;
        if (map == null || (str = map.get("shoot_way")) == null) {
            str = "lv_sync";
        }
        final Creation creation = (Creation) aLambdaS235S0300000_12.l1;
        final Context context2 = (Context) aLambdaS235S0300000_12.l0;
        execute.asyncService(context, str, new SimpleServiceLoadCallback() { // from class: X.0Glj
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                EditorComposer infiniEditor = creation.getInfiniEditor();
                if (infiniEditor != null) {
                    Context context3 = context2;
                    Creation creation2 = creation;
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type android.app.Activity");
                    IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, (Activity) context3, infiniEditor, creation2.getPublish(), creation2.getBizData(), creation2.getDataConfig(), creation2.getFeatureConfig(), creation2.getFlowConfig(), null, null, 384, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService call = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(call, "$this$call");
        IStickPointVideoService iStickPointVideoServiceStickPointService = call.stickPointService();
        List<String> list = (List) aLambdaS235S0300000_12.l1;
        final Function2 function2 = (Function2) aLambdaS235S0300000_12.l2;
        iStickPointVideoServiceStickPointService.synthesisVideo(list, new IStickPointVideoService.SynthesisVideoCallback() { // from class: X.0JXX
            @Override // com.ss.android.ugc.aweme.services.external.IStickPointVideoService.SynthesisVideoCallback
            public final void onComplete(IStickPointVideoService.SynthesisVideoResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function2.invoke(CrossPlatformServiceImpl.LIZIZ().LIZ(result.getPath()), result.getMusicId());
            }

            @Override // com.ss.android.ugc.aweme.services.external.IStickPointVideoService.SynthesisVideoCallback
            public final void onError(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                function2.invoke(null, null);
            }
        }, (C567980M9h) aLambdaS235S0300000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        Pair<Integer, Integer> pairCalculateScreenSize = ((IExternalService) then.getService(IExternalService.class)).storyService().calculateScreenSize((Context) aLambdaS235S0300000_12.l0);
        ((Ref.IntRef) aLambdaS235S0300000_12.l2).element = pairCalculateScreenSize.getFirst().intValue();
        ((Ref.IntRef) aLambdaS235S0300000_12.l1).element = pairCalculateScreenSize.getSecond().intValue();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Pair<Integer, Integer> pair = (Pair) obj;
        C0L46 c0l46 = (C0L46) aLambdaS235S0300000_12.l2;
        Intrinsics.checkNotNull(pair);
        c0l46.getClass();
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        c0l46.LJIIIIZZ = pair;
        ((Function2) aLambdaS235S0300000_12.l1).invoke((C0L46) aLambdaS235S0300000_12.l2, (C0L47) aLambdaS235S0300000_12.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        VideoComposer videoComposer = (VideoComposer) obj;
        if (videoComposer != null) {
            IVideoComposerService iVideoComposerService = (IVideoComposerService) aLambdaS235S0300000_12.l1;
            CropActivity cropActivity = (CropActivity) aLambdaS235S0300000_12.l0;
            IVideoComposerService.DefaultImpls.preview$default(iVideoComposerService, cropActivity, videoComposer, new ALambdaS485S0200000_12((AvatarStoryPublishClickPresenter) aLambdaS235S0300000_12.l2, cropActivity, 104), null, 8, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue >= 98) {
            iIntValue = 98;
        }
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS235S0300000_12.l2;
        if (iIntValue > intRef.element) {
            intRef.element = iIntValue;
            InterfaceC20725015wb interfaceC20725015wb = (InterfaceC20725015wb) aLambdaS235S0300000_12.l1;
            if (interfaceC20725015wb != null) {
                ((Reference) ((Ref.ObjectRef) aLambdaS235S0300000_12.l0).element).get();
                interfaceC20725015wb.onProgress(iIntValue / 100.0f);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        RecognizeSenseExerciseGetResponse it = (RecognizeSenseExerciseGetResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = ((C533330Kp6) aLambdaS235S0300000_12.l1).LIZIZ;
        if (str != null) {
            ((IMFacialRequestViewModel) aLambdaS235S0300000_12.l2).c.put(str, new Pair<>(Long.valueOf(System.currentTimeMillis()), it));
        }
        ((Function1) aLambdaS235S0300000_12.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        ICloudAlbumService iCloudAlbumServiceCloudAlbumService = execute.cloudAlbumService();
        if (iCloudAlbumServiceCloudAlbumService.isUploadPermissionGranted()) {
            ((Function0) aLambdaS235S0300000_12.l0).invoke();
        } else {
            iCloudAlbumServiceCloudAlbumService.requestUploadPermission((EcMediaChooseActivity) aLambdaS235S0300000_12.l2, "media_choose_page", new ALambdaS477S0200000_4((Function0) aLambdaS235S0300000_12.l0, (Function0<Unit>) aLambdaS235S0300000_12.l1, (Function0<Unit>) 94));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS235S0300000_12.l1;
        int i = intRef.element;
        if (i <= 0) {
            Disposable disposable = ((MvLyricViewModel) aLambdaS235S0300000_12.l2).h;
            if (disposable != null) {
                disposable.dispose();
            }
        } else {
            int i2 = i - 1;
            intRef.element = i2;
            ((Function1) aLambdaS235S0300000_12.l0).invoke(Integer.valueOf(i2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final MusicModel musicModelConvertToMusicModel = ((MusicBuzModel) it.getFirst()).getMusic().convertToMusicModel();
        final LunaShareDailyViewModel lunaShareDailyViewModel = (LunaShareDailyViewModel) aLambdaS235S0300000_12.l2;
        final WeakReference weakReference = (WeakReference) aLambdaS235S0300000_12.l1;
        Intrinsics.checkNotNull(musicModelConvertToMusicModel);
        final Bundle bundle = (Bundle) aLambdaS235S0300000_12.l0;
        lunaShareDailyViewModel.getClass();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.minilunaplayer.views.infos.share.LunaShareDailyViewModel$composeMusicVideo$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                lunaShareDailyViewModel.getClass();
                asyncServiceAsyncSpi.withDialog(AppContextManager.INSTANCE.getApplicationContext());
                asyncServiceAsyncSpi.execute(new ALambdaS90S0400000_12((WeakReference) weakReference, (WeakReference<FragmentActivity>) emitter, (ObservableEmitter<Boolean>) musicModelConvertToMusicModel, (MusicModel) bundle, (Bundle) 8));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IAVEffectService iAVEffectServiceEffectService = execute.abilityService().effectService();
        Context applicationContext = ((PropDetailFeedPanel) aLambdaS235S0300000_12.l2).getActivity().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        final PropDetailFeedPanel propDetailFeedPanel = (PropDetailFeedPanel) aLambdaS235S0300000_12.l2;
        final TaskCompletionSource taskCompletionSource = (TaskCompletionSource) aLambdaS235S0300000_12.l1;
        final bolts.Continuation continuation = (bolts.Continuation) aLambdaS235S0300000_12.l0;
        iAVEffectServiceEffectService.buildEffectPlatform(applicationContext, new IAVEffectService.IAVEffectReadyCallback<C0GU1>() { // from class: X.0LLy
            @Override // com.ss.android.ugc.aweme.services.external.ability.IAVEffectService.IAVEffectReadyCallback
            public final void finish(C0GU1 c0gu1) {
                C0GU1 c0gu12 = c0gu1;
                propDetailFeedPanel.s4 = c0gu12;
                taskCompletionSource.trySetResult(c0gu12);
                taskCompletionSource.getTask().continueWith(continuation);
            }
        }, AFLambdaS386S0000000_28.get$arr$(98));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        PlayletPlayFailedUtils.LJ(0, (List) ((Ref.ObjectRef) aLambdaS235S0300000_12.l1).element);
        PlayletPlayFailedUtils.LJFF(0, (List) aLambdaS235S0300000_12.l2);
        if (!((Ref.BooleanRef) aLambdaS235S0300000_12.l0).element) {
            EventBusWrapper.post(new C503100JhR());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        FeatureConfigDSL featureConfig = (FeatureConfigDSL) obj;
        Intrinsics.checkNotNullParameter(featureConfig, "$this$featureConfig");
        featureConfig.album(new ALambdaS511S0200000_38((C0KL2) aLambdaS235S0300000_12.l0, (LifeCreationAssetMethod) aLambdaS235S0300000_12.l2, 97));
        featureConfig.camera(new ALambdaS261S0300000_38((LifeCreationAssetMethod) aLambdaS235S0300000_12.l2, (C0KL2) aLambdaS235S0300000_12.l0, (Creation) aLambdaS235S0300000_12.l1, 22));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.music(new ALambdaS485S0200000_12((InterfaceC519960KKp) aLambdaS235S0300000_12.l1, (XPoiCreationPublishMethod) aLambdaS235S0300000_12.l2, 244));
        editor.images(new ALambdaS896S0100000_12((List) aLambdaS235S0300000_12.l0, (List<String>) 696));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        EditComposerDsl editor = (EditComposerDsl) obj;
        Intrinsics.checkNotNullParameter(editor, "$this$editor");
        editor.basic(new ALambdaS485S0200000_12((InterfaceC520450KMm) aLambdaS235S0300000_12.l1, (AVPublishInfo) aLambdaS235S0300000_12.l2, 249));
        editor.music(new ALambdaS485S0200000_12((AVPublishInfo) aLambdaS235S0300000_12.l2, (AVMusic) aLambdaS235S0300000_12.l0, 250));
        editor.images(new ALambdaS896S0100000_12((AVPublishInfo) aLambdaS235S0300000_12.l2, 707));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ArrayList) XPoiPublishCommentPostMethod.d).remove(((AVPublishInfo) aLambdaS235S0300000_12.l1).getCreationId());
        XPoiPublishCommentPostMethod xPoiPublishCommentPostMethod = (XPoiPublishCommentPostMethod) aLambdaS235S0300000_12.l2;
        String toCommentID = ((InterfaceC520450KMm) aLambdaS235S0300000_12.l0).getToCommentID();
        if (toCommentID == null) {
            xPoiPublishCommentPostMethod.getClass();
        } else {
            Context context = xPoiPublishCommentPostMethod.getContext();
            if (context != null) {
                Lazy lazy = PoiCommentDraftHelper.LIZ;
                PoiCommentDraftHelper.LIZJ(context, PoiImageDownloadHelper.LJFF(toCommentID));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((IAVProcessService.CompileResult) aLambdaS235S0300000_12.l1).setThumbnailPath((String) it.getFirst());
        ((IAVProcessService.CompileResult) aLambdaS235S0300000_12.l1).setCheckPic((String) it.getSecond());
        IAVProcessService.CompiledCallBack compiledCallBack = (IAVProcessService.CompiledCallBack) aLambdaS235S0300000_12.l0;
        if (compiledCallBack != null) {
            compiledCallBack.onCompiledVideoCover((String) it.getSecond());
        }
        final ImVideoCompileService imVideoCompileService = (ImVideoCompileService) aLambdaS235S0300000_12.l2;
        return Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.video.ImVideoCompileService$compileVideo$checkPicObservable$1$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Boolean> emiter) {
                Intrinsics.checkNotNullParameter(emiter, "emiter");
                imVideoCompileService.safeOnNext(emiter, Boolean.TRUE);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        final FaceFeaturePickMessage response = (FaceFeaturePickMessage) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        final IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aLambdaS235S0300000_12.l2;
        Object second = ((Pair) aLambdaS235S0300000_12.l1).getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
        final String str = (String) second;
        final Map map = (Map) aLambdaS235S0300000_12.l0;
        iMGuessFacialFragment.getClass();
        Observable observableSubscribeOn = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.im.mangguo.answer.IMGuessFacialFragment$continueRunNleEffect$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<String> emitter) {
                String status;
                String status2;
                String status3;
                Integer errorCode;
                FaceFeatureData data;
                FaceFeatureData data2;
                Integer errorCode2;
                Integer errorCode3;
                Integer errorCode4;
                FaceFeatureData data3;
                FaceFeatureData data4;
                FaceFeatureData data5;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                IMModuleTag iMModuleTag = IMModuleTag.RECOGNIZE_SENSE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("continueRunNleEffect, imgPath: ");
                sb.append(str);
                sb.append(", status: ");
                FaceFeaturePickMessage faceFeaturePickMessage = response;
                String status4 = null;
                String status5 = null;
                String status6 = null;
                Integer errorCode5 = null;
                status4 = null;
                if (faceFeaturePickMessage != null && (data5 = faceFeaturePickMessage.getData()) != null) {
                    status = data5.getStatus();
                } else {
                    status = null;
                }
                sb.append(status);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                FaceFeaturePickMessage faceFeaturePickMessage2 = response;
                if (faceFeaturePickMessage2 != null && (data4 = faceFeaturePickMessage2.getData()) != null) {
                    status2 = data4.getStatus();
                } else {
                    status2 = null;
                }
                if (Intrinsics.areEqual(status2, "mergeFacialFeaturesReady")) {
                    FaceFeaturePickMessage faceFeaturePickMessage3 = new FaceFeaturePickMessage("messageExchange", "NewYearFeaturePicking", new FaceFeatureData("splitOptionCollection", null, str, "", null, null, ""));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("sendMsgToEffect split small pic, message = ");
                    sb2.append(FormatExtensionKtKt.toJSONString(faceFeaturePickMessage3));
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                    InterfaceC1745160vPD avTools = PlatformAbility.LIZIZ.getAvTools();
                    FragmentActivity fragmentActivityRequireActivity = iMGuessFacialFragment.requireActivity();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                    avTools.LJJJ(fragmentActivityRequireActivity, iMGuessFacialFragment, faceFeaturePickMessage3);
                    FaceFeatureData data6 = response.getData();
                    if (data6 != null) {
                        status5 = data6.getStatus();
                    }
                    Intrinsics.checkNotNull(status5);
                    emitter.onNext(status5);
                    return;
                }
                FaceFeaturePickMessage faceFeaturePickMessage4 = response;
                if (faceFeaturePickMessage4 != null && (data3 = faceFeaturePickMessage4.getData()) != null) {
                    status3 = data3.getStatus();
                } else {
                    status3 = null;
                }
                if (Intrinsics.areEqual(status3, "splitOptionCollection")) {
                    FaceFeatureData data7 = response.getData();
                    if (data7 != null && (errorCode3 = data7.getErrorCode()) != null && errorCode3.intValue() == 0) {
                        IMGuessFacialFragment iMGuessFacialFragment2 = iMGuessFacialFragment;
                        MapModeKtxKt.runOnUiThread(iMGuessFacialFragment2, 0L, new ALambdaS286S0300000_12(iMGuessFacialFragment2, (IMGuessFacialFragment) response, (FaceFeaturePickMessage) map, (Map<String, ? extends List<Integer>>) 1));
                        CopyOnWriteArrayList<Long> copyOnWriteArrayList = C2201271Ayo.LIZ;
                        FaceFeatureData data8 = response.getData();
                        if (data8 != null) {
                            errorCode4 = data8.getErrorCode();
                        } else {
                            errorCode4 = null;
                        }
                        C2201271Ayo.LIZJ("split_collection_image", "before_answering", "success", null, errorCode4, Long.valueOf(System.currentTimeMillis() - iMGuessFacialFragment.b4), 8);
                        FaceFeatureData data9 = response.getData();
                        if (data9 != null) {
                            status6 = data9.getStatus();
                        }
                        Intrinsics.checkNotNull(status6);
                        emitter.onNext(status6);
                        return;
                    }
                    CopyOnWriteArrayList<Long> copyOnWriteArrayList2 = C2201271Ayo.LIZ;
                    FaceFeatureData data10 = response.getData();
                    if (data10 != null) {
                        errorCode2 = data10.getErrorCode();
                    } else {
                        errorCode2 = null;
                    }
                    C2201271Ayo.LIZJ("split_collection_image", "before_answering", "fail", null, errorCode2, Long.valueOf(System.currentTimeMillis() - iMGuessFacialFragment.b4), 8);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("receive data error, error code: ");
                    FaceFeatureData data11 = response.getData();
                    if (data11 != null) {
                        errorCode5 = data11.getErrorCode();
                    }
                    sb3.append(errorCode5);
                    emitter.onError(new IllegalStateException(StringBuilderCache.release(sb3)));
                    return;
                }
                CopyOnWriteArrayList<Long> copyOnWriteArrayList3 = C2201271Ayo.LIZ;
                FaceFeaturePickMessage faceFeaturePickMessage5 = response;
                if (faceFeaturePickMessage5 != null && (data2 = faceFeaturePickMessage5.getData()) != null) {
                    errorCode = data2.getErrorCode();
                } else {
                    errorCode = null;
                }
                C2201271Ayo.LIZJ("split_collection_image", "before_answering", "fail", null, errorCode, Long.valueOf(System.currentTimeMillis() - iMGuessFacialFragment.b4), 8);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("receive status error, status: ");
                FaceFeaturePickMessage faceFeaturePickMessage6 = response;
                if (faceFeaturePickMessage6 != null && (data = faceFeaturePickMessage6.getData()) != null) {
                    status4 = data.getStatus();
                }
                sb4.append(status4);
                emitter.onError(new IllegalStateException(StringBuilderCache.release(sb4)));
            }
        }).subscribeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        final VideoComposer videoComposer = (VideoComposer) obj;
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            final Function1 function1 = (Function1) aLambdaS235S0300000_12.l2;
            final Activity activity = (Activity) aLambdaS235S0300000_12.l0;
            final Bundle bundle = (Bundle) aLambdaS235S0300000_12.l1;
            iExternalService.asyncService("share_music", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$startMusicStareCompose$2$1$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (videoComposer == null) {
                        function1.invoke(Boolean.FALSE);
                    } else {
                        IVideoComposerService.DefaultImpls.preview$default(iExternalService.videoComposerService(), activity, videoComposer, new ALambdaS485S0200000_12(bundle, (Bundle) function1, (Function1<? super Boolean, Unit>) 288), null, 8, null);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        final VideoComposer videoComposer = (VideoComposer) obj;
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            final Function1 function1 = (Function1) aLambdaS235S0300000_12.l2;
            final Activity activity = (Activity) aLambdaS235S0300000_12.l0;
            final Bundle bundle = (Bundle) aLambdaS235S0300000_12.l1;
            iExternalService.asyncService("share_music", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$startMusicStareCompose$3$1$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (videoComposer == null) {
                        function1.invoke(Boolean.FALSE);
                    } else {
                        IVideoComposerService.DefaultImpls.preview$default(iExternalService.videoComposerService(), activity, videoComposer, new ALambdaS485S0200000_12(bundle, (Bundle) function1, (Function1<? super Boolean, Unit>) 289), null, 8, null);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String contentType;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle bundle = (Bundle) aLambdaS235S0300000_12.l0;
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        BizData bizData = ((Creation) aLambdaS235S0300000_12.l1).getBizData();
        if (bizData != null) {
            contentType = bizData.getContentType();
        } else {
            contentType = null;
        }
        intent.putExtra("content_type", contentType);
        intent.putExtra("music_origin", "music_share");
        intent.putExtra("key_share_from_key", "music_share");
        ((Function1) aLambdaS235S0300000_12.l2).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String schema;
        ?? it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getOrCreateDelegate error ");
        sb.append(((CubeConfig) aLambdaS235S0300000_12.l0).getScene());
        sb.append(", ");
        CubeInternalSchemaModel cubeInternalSchemaModel = (CubeInternalSchemaModel) aLambdaS235S0300000_12.l2;
        if (cubeInternalSchemaModel != null) {
            schema = cubeInternalSchemaModel.getSchema();
        } else {
            schema = null;
        }
        sb.append(schema);
        C2333271GEw.LIZJ(StringBuilderCache.release(sb), it);
        ((Ref.ObjectRef) aLambdaS235S0300000_12.l1).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        C0LKZ c0lkz = (C0LKZ) obj;
        String str = c0lkz.LIZ.LIZLLL;
        if (str != null) {
            CreativeStyleToastFactory.LIZJ((Context) aLambdaS235S0300000_12.l0, str);
        } else {
            String str2 = c0lkz.LIZIZ.LIZIZ;
            if (str2 != null) {
                CreativeStyleToastFactory.LIZJ((Context) aLambdaS235S0300000_12.l0, str2);
            }
        }
        ((DraftToRecordNavigator) aLambdaS235S0300000_12.l2).LIZJ((Context) aLambdaS235S0300000_12.l0, c0lkz, (Map) aLambdaS235S0300000_12.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Pair<Integer, Integer> pair = (Pair) obj;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).storyService().avPerformanceLog(1, "stream-edit", "finishCalculateBackgroundColor");
        C0L8H c0l8h = ((VideoSharePresenter) aLambdaS235S0300000_12.l2).LJIIIIZZ;
        Intrinsics.checkNotNull(pair);
        c0l8h.getClass();
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        c0l8h.LIZJ = pair;
        VideoSharePresenter videoSharePresenter = (VideoSharePresenter) aLambdaS235S0300000_12.l2;
        videoSharePresenter.LJI.invoke(videoSharePresenter.LJIIIIZZ, (BlackAreaDetectResultWrapper) aLambdaS235S0300000_12.l0, (CanvasNewStyleConfig) aLambdaS235S0300000_12.l1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [T, java.lang.Object, java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        ?? it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload error ");
        sb.append(((CubeConfig) aLambdaS235S0300000_12.l0).getScene());
        sb.append(", ");
        sb.append(((CubeInternalSchemaModel) aLambdaS235S0300000_12.l2).getSchema());
        C2333271GEw.LIZJ(StringBuilderCache.release(sb), it);
        ((Ref.ObjectRef) aLambdaS235S0300000_12.l1).element = it;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        final String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        final AIImageExpandUIComponent aIImageExpandUIComponent = (AIImageExpandUIComponent) aLambdaS235S0300000_12.l2;
        final File file = (File) aLambdaS235S0300000_12.l0;
        final Pair pair = (Pair) aLambdaS235S0300000_12.l1;
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.tools.infini.aiediting.AIImageExpandUIComponent$onImageExpand$3$disposable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Bitmap> embit) {
                Intrinsics.checkNotNullParameter(embit, "embit");
                CompositeDisposable compositeDisposable = aIImageExpandUIComponent.n;
                InterfaceC755700Tdt interfaceC755700TdtLJIIL = C2268221DjV.LIZ().LJIIL();
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                String str = it;
                Intrinsics.checkNotNull(str);
                compositeDisposable.add(interfaceC755700TdtLJIIL.LJFF(absolutePath, str, pair).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(aIImageExpandUIComponent, (AIImageExpandUIComponent) embit, (ObservableEmitter<Bitmap>) 369), 108), new AConsumerS99S0100000_12((Function1) new ALambdaS485S0200000_12(aIImageExpandUIComponent, (AIImageExpandUIComponent) embit, (ObservableEmitter<Bitmap>) 370), 108)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        execute.closeFriendsExternalService().getMomentComponentService().LIZ();
        Disposable disposableSubscribe = MomentPublishManager.LIZ.observePublishFakeSuccess().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new ALambdaS896S0100000_12((MomentAlbumLauncher) aLambdaS235S0300000_12.l2, 104), 10));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((MomentAlbumLauncher) aLambdaS235S0300000_12.l2).d.add(disposableSubscribe);
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS235S0300000_12.l0;
        String shootWay = ((MomentAlbumLauncherConfig) aLambdaS235S0300000_12.l1).getShootWay();
        final MomentAlbumLauncher momentAlbumLauncher = (MomentAlbumLauncher) aLambdaS235S0300000_12.l2;
        final FragmentActivity fragmentActivity2 = (FragmentActivity) aLambdaS235S0300000_12.l0;
        final MomentAlbumLauncherConfig momentAlbumLauncherConfig = (MomentAlbumLauncherConfig) aLambdaS235S0300000_12.l1;
        execute.asyncService(fragmentActivity, shootWay, new IExternalService.ServiceLoadCallback() { // from class: X.0KgT
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                service.uiService().recordService().setAllowCameraReopen(true);
                momentAlbumLauncher.b = service.uiService().composerService();
                MomentAlbumLauncher momentAlbumLauncher2 = momentAlbumLauncher;
                FragmentActivity fragmentActivity3 = fragmentActivity2;
                IComposerService iComposerService = momentAlbumLauncher2.b;
                MomentAlbumLauncherConfig momentAlbumLauncherConfig2 = momentAlbumLauncherConfig;
                momentAlbumLauncher2.getClass();
                if (iComposerService != null) {
                    iComposerService.registerFlowControlCallback(momentAlbumLauncher2);
                    Creation creation = CreationDslKt.creation(new ALambdaS896S0100000_12(momentAlbumLauncherConfig2, 106));
                    AlbumComposer album = creation.getAlbum();
                    if (album == null) {
                        album = new AlbumComposer(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
                    }
                    IComposerService.DefaultImpls.startAlbum$default(iComposerService, fragmentActivity3, album, new EditComposerCompat(), creation.getPublish(), creation.getBizData(), creation.getFeatureConfig(), creation.getFlowConfig(), null, 128, null);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IECommerceIMService iECommerceIMServiceEcommerceIMService = execute.ecommerceIMService();
        C0KSE c0kse = (C0KSE) aLambdaS235S0300000_12.l2;
        iECommerceIMServiceEcommerceIMService.uploadImage(c0kse.b, c0kse.d, (AuthConfig) aLambdaS235S0300000_12.l0, new ALambdaS485S0200000_12((List) aLambdaS235S0300000_12.l1, (List<Pair<String, String>>) c0kse, (C0KSE) 70), new ALambdaS896S0100000_12((C0KSE) aLambdaS235S0300000_12.l2, 201), new ALambdaS485S0200000_12((List) aLambdaS235S0300000_12.l1, (List<Pair<String, String>>) aLambdaS235S0300000_12.l2, (C0KSE) 71));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setCamera(CreationDslKt.camera(new ALambdaS896S0100000_12((C0KA4) aLambdaS235S0300000_12.l1, 23)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(AFLambdaS365S0000000_12.get$arr$(13)));
        creation.setPublish(CreationDslKt.publish(AFLambdaS365S0000000_12.get$arr$(15)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS485S0200000_12((JSONObject) aLambdaS235S0300000_12.l2, (JSONObject) aLambdaS235S0300000_12.l0, 5)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS896S0100000_12((C0KA4) aLambdaS235S0300000_12.l1, 24)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        VideoComposer it = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Activity context = (Activity) aLambdaS235S0300000_12.l2;
        C0L48 canvasInfo = (C0L48) aLambdaS235S0300000_12.l1;
        Lazy lazy = CommodityShareVideoComposerKt.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(canvasInfo, "canvasInfo");
        it.uiConfig(AFLambdaS413S0000000_53.get$arr$(283));
        CommodityShareVideoComposerKt.LIZ(it, (C0L48) aLambdaS235S0300000_12.l1);
        Mob mob = it.getMob();
        if (mob != null) {
            mob.setShootWay("comment_success_page_commerce_share");
        }
        com.ss.android.ugc.aweme.services.social.composer.slabs.BizData bizData = it.getBizData();
        if (bizData != null) {
            StorySourceType.Companion.getClass();
            bizData.setStorySourceType(Integer.valueOf(StorySourceType.SHARE_COMMODITY_TYPE.getType()));
        }
        com.ss.android.ugc.aweme.services.social.composer.slabs.BizData bizData2 = it.getBizData();
        if (bizData2 != null) {
            bizData2.setSocialExpress(12);
        }
        ((Function1) aLambdaS235S0300000_12.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IStickPointVideoService.SynthesisVideoResult result = (IStickPointVideoService.SynthesisVideoResult) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        VEUtils.VEVideoFileInfo vEVideoFileInfo = VEUtils.getVEVideoFileInfo(result.getPath());
        if (vEVideoFileInfo != null) {
            Activity activity = (Activity) aLambdaS235S0300000_12.l2;
            C0L46 c0l46 = new C0L46((C0L48) aLambdaS235S0300000_12.l1);
            c0l46.LIZIZ = true;
            String path = result.getPath();
            Intrinsics.checkNotNullParameter(path, "<set-?>");
            c0l46.LIZJ = path;
            String musicId = result.getMusicId();
            Intrinsics.checkNotNullParameter(musicId, "<set-?>");
            c0l46.LJI = musicId;
            c0l46.LIZLLL = vEVideoFileInfo.width;
            c0l46.LJ = vEVideoFileInfo.height;
            c0l46.LJIIL = result.getCutVideoSegmentList();
            StorySourceType.Companion.getClass();
            c0l46.LJIIIZ = StorySourceType.SHARE_COMMODITY_TYPE.getType();
            CommodityShareVideoComposerKt.LIZJ(activity, c0l46, new ALambdaS332S0300000_12((Activity) aLambdaS235S0300000_12.l2, (Activity) aLambdaS235S0300000_12.l1, (C0L48) aLambdaS235S0300000_12.l0, (Function1<? super VideoComposer, Unit>) 4));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        RecognizeSenseAnswerGetResponse recognizeSenseAnswerGetResponse = (RecognizeSenseAnswerGetResponse) obj;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("queryAnswerInfo response = ");
        sb.append(recognizeSenseAnswerGetResponse);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        String strLJI = ((C533360Kp9) aLambdaS235S0300000_12.l1).LJI();
        if (strLJI != null) {
            ((IMFacialRequestViewModel) aLambdaS235S0300000_12.l2).b.put(strLJI, new Pair<>(Long.valueOf(System.currentTimeMillis()), recognizeSenseAnswerGetResponse));
        }
        Function1 function1 = (Function1) aLambdaS235S0300000_12.l0;
        Intrinsics.checkNotNull(recognizeSenseAnswerGetResponse);
        function1.invoke(recognizeSenseAnswerGetResponse);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((C528930Ki0) aLambdaS235S0300000_12.l1, (C528930Ki0) aLambdaS235S0300000_12.l0, (Map<String, Object>) 6)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS896S0100000_12((Map) aLambdaS235S0300000_12.l0, (Map<String, Object>) 30)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS485S0200000_12((C528930Ki0) aLambdaS235S0300000_12.l1, (C528930Ki0) aLambdaS235S0300000_12.l0, (Map<String, Object>) 7)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS896S0100000_12((PublishListener) aLambdaS235S0300000_12.l2, 31)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        NewWorkAreaView newWorkAreaView;
        List list = (List) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the aidsValid is ");
        sb.append(list);
        IMLog.i(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(list);
        if (!list.isEmpty()) {
            if (list.size() <= 20) {
                newWorkAreaView = new NewWorkAreaView((Conversation) aLambdaS235S0300000_12.l1, list, (SessionInfo) aLambdaS235S0300000_12.l2);
            } else {
                IMLog.LIZJ("the aidsValid size >20");
                newWorkAreaView = new NewWorkAreaView((Conversation) aLambdaS235S0300000_12.l1, list.subList(0, 20), (SessionInfo) aLambdaS235S0300000_12.l2);
            }
            ((Function2) aLambdaS235S0300000_12.l0).invoke(newWorkAreaView, Boolean.FALSE);
        } else {
            ((Function2) aLambdaS235S0300000_12.l0).invoke(null, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        CameraComposer cameraComposerGenerateCameraComposer$im_douyin_only_impl_release = ((OpenGroupStickerPublishRoute) aLambdaS235S0300000_12.l2).generateCameraComposer$im_douyin_only_impl_release((Context) aLambdaS235S0300000_12.l0);
        EditComposerCompat editComposerCompatGenerateVideoComposer$im_douyin_only_impl_release = ((OpenGroupStickerPublishRoute) aLambdaS235S0300000_12.l2).generateVideoComposer$im_douyin_only_impl_release();
        Callback callbackGenerateCameraCallback$im_douyin_only_impl_release = ((OpenGroupStickerPublishRoute) aLambdaS235S0300000_12.l2).generateCameraCallback$im_douyin_only_impl_release();
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog((Context) aLambdaS235S0300000_12.l0);
        return asyncServiceAsyncSpi.execute(new ALambdaS25S0500000_12(cameraComposerGenerateCameraComposer$im_douyin_only_impl_release, editComposerCompatGenerateVideoComposer$im_douyin_only_impl_release, (OpenGroupStickerPublishRoute) aLambdaS235S0300000_12.l2, callbackGenerateCameraCallback$im_douyin_only_impl_release, (Conversation) aLambdaS235S0300000_12.l1, 1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Message message = (Message) obj;
        if (message == null) {
            ((Function1) aLambdaS235S0300000_12.l0).invoke(null);
        } else {
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
            if (baseContentLJLIL != null) {
                PictureMockViewModel pictureMockViewModel = (PictureMockViewModel) aLambdaS235S0300000_12.l2;
                Message message2 = (Message) aLambdaS235S0300000_12.l1;
                Function1 function1 = (Function1) aLambdaS235S0300000_12.l0;
                if (baseContentLJLIL instanceof StoryPictureContent) {
                    pictureMockViewModel.bl1((StoryPictureContent) baseContentLJLIL, message2, true, new ALambdaS485S0200000_12(pictureMockViewModel, (PictureMockViewModel) function1, (Function1<? super List<C2239721Ced>, Unit>) NitaOptAB.OPEN_ALL));
                } else if (baseContentLJLIL instanceof EmojiContent) {
                    UrlModel url = ((EmojiContent) baseContentLJLIL).getUrl();
                    Intrinsics.checkNotNull(url);
                    pictureMockViewModel.Zk1(url, null, false, "anim", new ALambdaS485S0200000_12(pictureMockViewModel, (PictureMockViewModel) function1, (Function1<? super List<C2239721Ced>, Unit>) 128));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        C503710JiQ c503710JiQ;
        SessionListState setState = (SessionListState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        List<SessionInteract> readSortedSessionList = ((HighIntentionTabSessionListLogic) aLambdaS235S0300000_12.l2).getReadSortedSessionList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(readSortedSessionList, 10));
        Iterator<T> it = readSortedSessionList.iterator();
        while (it.hasNext()) {
            arrayList.add(((SessionInteract) it.next()).LJIIJ());
        }
        boolean z = ((Ref.BooleanRef) aLambdaS235S0300000_12.l0).element;
        HighIntentionTabSessionListLogic highIntentionTabSessionListLogic = (HighIntentionTabSessionListLogic) aLambdaS235S0300000_12.l2;
        if (highIntentionTabSessionListLogic.enterpriseRecommendModel != null && highIntentionTabSessionListLogic.getConversationHasMore()) {
            c503710JiQ = new C503710JiQ(0);
        } else {
            c503710JiQ = null;
        }
        return SessionListState.LIZ(setState, arrayList, null, null, z, null, null, c503710JiQ, (TraceLog) aLambdaS235S0300000_12.l1, 54);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        EcAlbum it = (EcAlbum) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isDeleted()) {
            C501180JeL.LIZ("startAlbumDetail getAlbumInfo is not valid: album deleted");
            Activity activity = (Activity) aLambdaS235S0300000_12.l0;
            CreativeStyleToastFactory.LIZJ(activity, activity.getString(R.string.__res_0x7f111504));
        } else {
            C501180JeL.LIZ("startAlbumDetail getAlbumInfo is valid");
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - ((CloudAlbumServiceImpl) aLambdaS235S0300000_12.l2).LJ > 300) {
                Activity activity2 = (Activity) aLambdaS235S0300000_12.l0;
                EcAlbumDetailConfig config = (EcAlbumDetailConfig) aLambdaS235S0300000_12.l1;
                Intrinsics.checkNotNullParameter(activity2, "activity");
                Intrinsics.checkNotNullParameter(config, "config");
                Intent intent = new Intent();
                intent.setClass(activity2, EcAlbumDetailActivity.class);
                intent.putExtra("album_config", (Parcelable) config);
                intent.addFlags(67108864);
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity2, intent);
                activity2.overridePendingTransition(-1, -1);
                ((CloudAlbumServiceImpl) aLambdaS235S0300000_12.l2).LJ = jCurrentTimeMillis;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String strLIZJ;
        IExternalService it = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<String> list = Utils.LIZ;
        String localPath = Utils.LJI(it);
        Context context = (Context) aLambdaS235S0300000_12.l1;
        Uri uri = (Uri) aLambdaS235S0300000_12.l2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        if (StringsKt__StringsJVMKt.equals(MiPushMessage.KEY_CONTENT, uri.getScheme(), true)) {
            strLIZJ = C535890KtE.LIZJ(uri, localPath, context, true);
        } else {
            strLIZJ = C535890KtE.LIZJ(uri, localPath, context, false);
        }
        Continuation continuation = (Continuation) aLambdaS235S0300000_12.l0;
        Result.m1866constructorimpl(strLIZJ);
        continuation.resumeWith(strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) throws ShareException {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC544500LGz interfaceC544500LGz = (InterfaceC544500LGz) aLambdaS235S0300000_12.l1;
        if (interfaceC544500LGz != null) {
            interfaceC544500LGz.LIZ(((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ, "checkStoragePermission");
        }
        if (!it.booleanValue()) {
            C535900KtF.LIZJ("SHARE_ShareCheck", "has not storage permission", null);
            C0LFF c0lff = ((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ;
            c0lff.LJJIZ = c0lff.LIZ.getString(R.string.__res_0x7f1166c4);
            ((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ.LJJIL = 20005;
            if (!((AbstractC1628680sNL) aLambdaS235S0300000_12.l0).isDisposed()) {
                throw new ShareException(10, ((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ);
            }
        }
        return (ShareDataWrapService) aLambdaS235S0300000_12.l2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) throws ShareException {
        Boolean it = (Boolean) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC544500LGz interfaceC544500LGz = (InterfaceC544500LGz) aLambdaS235S0300000_12.l1;
        if (interfaceC544500LGz != null) {
            interfaceC544500LGz.LIZ(((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ, "checkoutUri");
        }
        if (!it.booleanValue()) {
            C535900KtF.LJ("SHARE_ShareCheck", "校验 URI 不通过");
            C0LFF c0lff = ((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ;
            c0lff.LJJIZ = "文件路径校验不通过";
            c0lff.LJJIL = 20010;
            if (!((AbstractC1628680sNL) aLambdaS235S0300000_12.l0).isDisposed()) {
                throw new ShareException(5, ((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ);
            }
        }
        ((ShareDataWrapService) aLambdaS235S0300000_12.l2).LIZIZ.LJIILLIIL(ShareStage.CHECKOUT_URI, 100);
        return (ShareDataWrapService) aLambdaS235S0300000_12.l2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, java.io.File] */
    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        List<String> list = Utils.LIZ;
        String strLJI = C535890KtE.LJI((Context) aLambdaS235S0300000_12.l0, (Uri) aLambdaS235S0300000_12.l2, Utils.LJI(execute));
        if (strLJI != null) {
            ?? file = new File(strLJI);
            if (file.exists()) {
                ((Ref.ObjectRef) aLambdaS235S0300000_12.l1).element = file;
                try {
                    Fresco.getImagePipelineFactory().getImagePipeline().evictFromCache(Uri.fromFile((File) ((Ref.ObjectRef) aLambdaS235S0300000_12.l1).element));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.ChooseMediaHelper$handleCropActivityResult$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    ALog.e("ChooseMediaHelper", "handleCropActivityResult fail " + e);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        boolean zBooleanValue;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        Boolean hideEditToolbar = ((C0KKS) aLambdaS235S0300000_12.l1).getHideEditToolbar();
        if (hideEditToolbar != null) {
            zBooleanValue = hideEditToolbar.booleanValue();
        } else {
            zBooleanValue = false;
        }
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS485S0200000_12((List) aLambdaS235S0300000_12.l0, (List<? extends EditorResource>) aLambdaS235S0300000_12.l1, (C0KKS) 243)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS896S0100000_12((C0KKS) aLambdaS235S0300000_12.l1, 691)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS21S0310000_12(creation, (XPoiCreationEditMethod) aLambdaS235S0300000_12.l2, (C0KKS) aLambdaS235S0300000_12.l1, zBooleanValue, 5)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        List<C520490KMq> imageList = ((AVPublishInfo) aLambdaS235S0300000_12.l1).getImageList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
        Iterator<T> it = imageList.iterator();
        while (it.hasNext()) {
            arrayList.add(((C520490KMq) it.next()).LIZIZ);
        }
        execute.localLifeService().createNewDraft(((C0KLR) aLambdaS235S0300000_12.l2).LIZJ(), arrayList, ((AVPublishInfo) aLambdaS235S0300000_12.l1).getCreationId(), new ALambdaS235S0300000_12((List) aLambdaS235S0300000_12.l0, (List<PoiCommentImage>) aLambdaS235S0300000_12.l1, (AVPublishInfo) aLambdaS235S0300000_12.l2, (C0KLR) 51));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.CharSequence, java.lang.String] */
    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        C1088560eKB c1088560eKB = (C1088560eKB) aLambdaS235S0300000_12.l2;
        final Context context = (Context) aLambdaS235S0300000_12.l0;
        SharePackage sharePackage = (SharePackage) aLambdaS235S0300000_12.l1;
        c1088560eKB.getClass();
        C20722815wF.LIZIZ.LJIIIZ(c1088560eKB.a, c1088560eKB.b);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? string = sharePackage.getExtras().getString("shoot_way", "");
        objectRef.element = string;
        if (TextUtils.isEmpty(string)) {
            objectRef.element = "duet";
        }
        String string2 = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        final Creation creation = CreationDslKt.creation(new ALambdaS2S2201000_12(c1088560eKB, (C1088560eKB) sharePackage.getExtras().getInt("pic_location", c1088560eKB.a.photosCurPos), (int) objectRef, (Ref.ObjectRef<String>) string2, sharePackage.getExtras().getString("enter_method", ""), (String) 2));
        IExternalService.Companion.ensureReady().asyncService("ChallengeDetail", new IExternalService.ServiceLoadCallback() { // from class: X.0JcG
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                Activity activityLIZIZ = C1280360jJX.LIZIZ(context);
                CameraComposer camera = creation.getCamera();
                Intrinsics.checkNotNull(camera);
                EditorComposer infiniEditor = creation.getInfiniEditor();
                PublishComposer publish = creation.getPublish();
                Intrinsics.checkNotNull(publish);
                BizData bizData = creation.getBizData();
                Intrinsics.checkNotNull(bizData);
                IComposerService.DefaultImpls.startDuet$default(iComposerServiceComposerService, activityLIZIZ, camera, null, infiniEditor, publish, null, bizData, null, null, null, 932, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        IComposerService iComposerServiceComposerService = execute.composerService();
        FragmentActivity fragmentActivity = ((C0R9T) aLambdaS235S0300000_12.l1).LIZ;
        EditComposerCompat editComposerCompat = (EditComposerCompat) aLambdaS235S0300000_12.l0;
        PublishComposer publish = ((Creation) aLambdaS235S0300000_12.l2).getPublish();
        BizData bizData = ((Creation) aLambdaS235S0300000_12.l2).getBizData();
        FeatureConfig featureConfig = ((Creation) aLambdaS235S0300000_12.l2).getFeatureConfig();
        FlowConfig flowConfig = ((Creation) aLambdaS235S0300000_12.l2).getFlowConfig();
        Callback callback = ((Creation) aLambdaS235S0300000_12.l2).getCallback();
        if (callback == null) {
            callback = new Callback();
        }
        callback.setEditCallback(EditComposerDslFunctionsKt.editCallback(new ALambdaS896S0100000_12((C0R9T) aLambdaS235S0300000_12.l1, 792)));
        iComposerServiceComposerService.startEditor(fragmentActivity, editComposerCompat, publish, bizData, featureConfig, flowConfig, callback);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String contentType;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        BizData bizData = ((Creation) aLambdaS235S0300000_12.l1).getBizData();
        if (bizData != null) {
            contentType = bizData.getContentType();
        } else {
            contentType = null;
        }
        intent.putExtra("content_type", contentType);
        Bundle bundle = (Bundle) aLambdaS235S0300000_12.l0;
        if (bundle != null) {
            intent.putExtras(bundle);
            String string = bundle.getString("candidate_similar_music_id");
            if (string != null) {
                EditMusicModel editMusicModelLJIIJJI = C702560RaN.LJIIJJI(intent);
                editMusicModelLJIIJJI.setSimilarMusicId(string);
                C702560RaN.LJJIFFI(intent, editMusicModelLJIIJJI);
            }
        }
        intent.putExtra("key_share_from_key", "music_share");
        intent.putExtra("music_origin", "music_share");
        ((Function1) aLambdaS235S0300000_12.l2).invoke(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        AsyncAVService service = (AsyncAVService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        Pair<Creation, CommonData> pairUriToCreation = service.composerSchemaService().uriToCreation((Uri) aLambdaS235S0300000_12.l2);
        if (pairUriToCreation != null) {
            Creation first = pairUriToCreation.getFirst();
            CommonData second = pairUriToCreation.getSecond();
            SocialCameraRouterService socialCameraRouterService = SocialCameraRouterService.LIZ;
            SocialCameraRouterService.LJIJI("openSocialCameraByScheme", first);
            IComposerSchemaService iComposerSchemaServiceComposerSchemaService = service.composerSchemaService();
            socialCameraRouterService.LJII(first, (SocialCameraConfig) aLambdaS235S0300000_12.l1, null);
            iComposerSchemaServiceComposerSchemaService.schemaParser((Activity) aLambdaS235S0300000_12.l0, (Uri) aLambdaS235S0300000_12.l2, first, second);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        boolean z;
        Effect effect = (Effect) obj;
        if (effect == null) {
            Continuation continuation = (Continuation) aLambdaS235S0300000_12.l1;
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation.resumeWith(unit);
        } else {
            ((InfoStickerConfigCompat) aLambdaS235S0300000_12.l0).setEffect(effect);
            final C0GU1 effectPlatform = (C0GU1) aLambdaS235S0300000_12.l2;
            final InfoStickerConfigCompat compat = (InfoStickerConfigCompat) aLambdaS235S0300000_12.l0;
            final ALambdaS843S0100000_12 aLambdaS843S0100000_12 = new ALambdaS843S0100000_12((Continuation) aLambdaS235S0300000_12.l1, (Continuation<? super Unit>) 321);
            Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
            Intrinsics.checkNotNullParameter(compat, "compat");
            String animIdentifer = compat.getAnimIdentifer();
            if (animIdentifer != null && !StringsKt__StringsKt.isBlank(animIdentifer)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                Map<String, Pair<Effect, Effect>> compatEffectMap = InfoStickerConfigCompatPoll.INSTANCE.getCompatEffectMap();
                String effectIdentifer = compat.getEffectIdentifer();
                Effect effect2 = compat.getEffect();
                Intrinsics.checkNotNull(effect2);
                compatEffectMap.put(effectIdentifer, new Pair<>(effect2, null));
                aLambdaS843S0100000_12.invoke();
            } else {
                String animIdentifer2 = compat.getAnimIdentifer();
                Intrinsics.checkNotNull(animIdentifer2);
                effectPlatform.LJIIJJI(animIdentifer2, null, new IFetchEffectListener() { // from class: X.0LEK
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect3) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect3) {
                        Effect effect4 = effect3;
                        if (effect4 == null) {
                            Map<String, Pair<Effect, Effect>> compatEffectMap2 = InfoStickerConfigCompatPoll.INSTANCE.getCompatEffectMap();
                            String effectIdentifer2 = compat.getEffectIdentifer();
                            Effect effect5 = compat.getEffect();
                            Intrinsics.checkNotNull(effect5);
                            compatEffectMap2.put(effectIdentifer2, new Pair<>(effect5, null));
                            aLambdaS843S0100000_12.invoke();
                            return;
                        }
                        SourceUtils.LIZ(effectPlatform, effect4, new ALambdaS485S0200000_12(compat, (InfoStickerConfigCompat) aLambdaS843S0100000_12, (Function0<Unit>) 311));
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect3, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        aLambdaS843S0100000_12.invoke();
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        DownloadCallback downloadCallback;
        Integer num = (Integer) obj;
        if (num.intValue() < 0) {
            DownloadCallback downloadCallback2 = (DownloadCallback) aLambdaS235S0300000_12.l0;
            if (downloadCallback2 != null) {
                downloadCallback2.onFailed(new RuntimeException("download file failed"), (Bundle) aLambdaS235S0300000_12.l2);
            }
        } else if (ABManager.getInstance().getBooleanValue(true, "fix_effect_download_success_callback", 31744, true)) {
            DownloadCallback downloadCallback3 = (DownloadCallback) aLambdaS235S0300000_12.l0;
            if (downloadCallback3 != null) {
                Intrinsics.checkNotNull(num);
                downloadCallback3.onProgress(num.intValue());
            }
            if (num.intValue() == 100 && (downloadCallback = (DownloadCallback) aLambdaS235S0300000_12.l0) != null) {
                String absolutePath = ((File) aLambdaS235S0300000_12.l1).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                downloadCallback.onSuccess(absolutePath, (Bundle) aLambdaS235S0300000_12.l2);
            }
        } else {
            DownloadCallback downloadCallback4 = (DownloadCallback) aLambdaS235S0300000_12.l0;
            if (downloadCallback4 != null) {
                String absolutePath2 = ((File) aLambdaS235S0300000_12.l1).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                downloadCallback4.onSuccess(absolutePath2, (Bundle) aLambdaS235S0300000_12.l2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        DownloadCallback downloadCallback;
        Integer num = (Integer) obj;
        if (num.intValue() < 0) {
            DownloadCallback downloadCallback2 = (DownloadCallback) aLambdaS235S0300000_12.l0;
            if (downloadCallback2 != null) {
                downloadCallback2.onFailed(new RuntimeException("download file failed"), (Bundle) aLambdaS235S0300000_12.l2);
            }
        } else if (ABManager.getInstance().getBooleanValue(true, "fix_effect_download_success_callback", 31744, true)) {
            DownloadCallback downloadCallback3 = (DownloadCallback) aLambdaS235S0300000_12.l0;
            if (downloadCallback3 != null) {
                Intrinsics.checkNotNull(num);
                downloadCallback3.onProgress(num.intValue());
            }
            if (num.intValue() == 100 && (downloadCallback = (DownloadCallback) aLambdaS235S0300000_12.l0) != null) {
                String absolutePath = ((File) aLambdaS235S0300000_12.l1).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                downloadCallback.onSuccess(absolutePath, (Bundle) aLambdaS235S0300000_12.l2);
            }
        } else {
            DownloadCallback downloadCallback4 = (DownloadCallback) aLambdaS235S0300000_12.l0;
            if (downloadCallback4 != null) {
                String absolutePath2 = ((File) aLambdaS235S0300000_12.l1).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                downloadCallback4.onSuccess(absolutePath2, (Bundle) aLambdaS235S0300000_12.l2);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData((BizDataCompat) aLambdaS235S0300000_12.l0);
        creation.setDataConfig((DataConfigCompat) aLambdaS235S0300000_12.l2);
        creation.setCamera((CameraComposer) aLambdaS235S0300000_12.l1);
        boolean z = HomePageStartRecordHelper.LIZIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        creation.setFeatureConfig((FeatureConfig) callScope.getCallResult().value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String str;
        VideoComposer videoComposer = (VideoComposer) obj;
        Intrinsics.checkNotNullParameter(videoComposer, "$this$videoComposer");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        videoComposer.setCreationId(string);
        videoComposer.setStory(false);
        C0L7W c0l7w = (C0L7W) aLambdaS235S0300000_12.l1;
        if (c0l7w.LIZJ) {
            str = c0l7w.LJ;
        } else {
            str = null;
        }
        videoComposer.setCover(str);
        videoComposer.setLandingBack(false);
        videoComposer.canvas(new ALambdaS896S0100000_12((C0L7W) aLambdaS235S0300000_12.l1, 325));
        videoComposer.textSticker(new ALambdaS896S0100000_12((Context) aLambdaS235S0300000_12.l0, 326));
        videoComposer.textSticker(new ALambdaS896S0100000_12((Context) aLambdaS235S0300000_12.l0, 327));
        videoComposer.hashTagSticker(new ALambdaS896S0100000_12((Context) aLambdaS235S0300000_12.l0, 328));
        videoComposer.infoSticker(new ALambdaS896S0100000_12((C0L7W) aLambdaS235S0300000_12.l1, 329));
        videoComposer.infoSticker(new ALambdaS896S0100000_12((C0L7W) aLambdaS235S0300000_12.l1, 330));
        videoComposer.customSticker(new ALambdaS485S0200000_12((C0L7W) aLambdaS235S0300000_12.l1, (C0L7W) aLambdaS235S0300000_12.l2, (Ref.ObjectRef<Pair<Integer, Integer>>) 108));
        videoComposer.music(AFLambdaS365S0000000_12.get$arr$(263));
        videoComposer.bizData(new ALambdaS896S0100000_12((C0L7W) aLambdaS235S0300000_12.l1, 331));
        videoComposer.mob(AFLambdaS365S0000000_12.get$arr$(262));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        Map result = (Map) obj;
        Intrinsics.checkNotNullParameter(result, "result");
        Boolean bool = (Boolean) result.get(4);
        Boolean bool2 = (Boolean) result.get(5);
        ((RipsSessionListLiveViewModel) aLambdaS235S0300000_12.l2).Yk1((Conversation) aLambdaS235S0300000_12.l1, bool, bool2);
        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBarSessionList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSessionInteractList:groupName=");
        Conversation conversation = (Conversation) aLambdaS235S0300000_12.l1;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_verify_group_name");
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("\ncid=");
        sb.append(((Conversation) aLambdaS235S0300000_12.l1).getConversationId());
        sb.append(",conv.updateLiveStatus(");
        sb.append(bool);
        sb.append(',');
        sb.append(bool2);
        sb.append(')');
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ((Function0) aLambdaS235S0300000_12.l0).invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.ALambdaS235S0300000_12 r8, java.lang.Object r9) {
        /*
            double[] r9 = (double[]) r9
            r6 = 0
            if (r9 == 0) goto L98
            java.lang.Double r0 = kotlin.collections.ArraysKt.firstOrNull(r9)
            if (r0 == 0) goto L98
            double r4 = r0.doubleValue()
        L10:
            java.lang.Double r0 = kotlin.collections.ArraysKt.lastOrNull(r9)
            if (r0 == 0) goto L1a
            double r6 = r0.doubleValue()
        L1a:
            java.lang.Double r1 = java.lang.Double.valueOf(r4)
            java.lang.Double r0 = java.lang.Double.valueOf(r6)
            boolean r0 = X.C15MR.LIZ(r1, r0)
            if (r0 != 0) goto L38
            java.lang.Object r1 = r8.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L35
            java.lang.Object r0 = r8.l2
            X.0KMp r0 = (X.C520480KMp) r0
            r1.invoke(r0)
        L35:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L38:
            java.lang.Object r1 = r8.l2
            X.0KMp r1 = (X.C520480KMp) r1
            java.lang.Double r0 = java.lang.Double.valueOf(r4)
            r1.LJIIIIZZ = r0
            java.lang.Object r1 = r8.l2
            X.0KMp r1 = (X.C520480KMp) r1
            java.lang.Double r0 = java.lang.Double.valueOf(r6)
            r1.LJIIIZ = r0
            java.lang.Object r1 = r8.l0
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L59
            java.lang.Object r0 = r8.l2
            X.0KMp r0 = (X.C520480KMp) r0
            r1.invoke(r0)
        L59:
            java.lang.Object r2 = r8.l1
            com.bytedance.ies.xbridge.event.Event r2 = (com.bytedance.ies.xbridge.event.Event) r2
            r0 = 3
            kotlin.Pair[] r3 = new kotlin.Pair[r0]
            java.lang.Object r0 = r8.l2
            X.0KMp r0 = (X.C520480KMp) r0
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = "id"
            kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
            r0 = 0
            r3[r0] = r1
            java.lang.String r1 = "longitude"
            java.lang.Double r0 = java.lang.Double.valueOf(r6)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 1
            r3[r0] = r1
            java.lang.String r1 = "latitude"
            java.lang.Double r0 = java.lang.Double.valueOf(r4)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 2
            r3[r0] = r1
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r3)
            r2.setMapParams(r0)
            java.lang.Object r0 = r8.l1
            com.bytedance.ies.xbridge.event.Event r0 = (com.bytedance.ies.xbridge.event.Event) r0
            com.bytedance.ies.xbridge.event.EventCenter.enqueueEvent(r0)
            goto L35
        L98:
            r4 = 0
            if (r9 == 0) goto L1a
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS235S0300000_12.invoke$57(kotlin.jvm.internal.ALambdaS235S0300000_12, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        AVChallenge aVChallengeTranformMusicModelToChallenge;
        VideoEditGenerateInfo it = (VideoEditGenerateInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String creationId = ((StoryPublishInfo) aLambdaS235S0300000_12.l1).getCreationId();
        ISocialVideoEditGenerator iSocialVideoEditGenerator = (ISocialVideoEditGenerator) aLambdaS235S0300000_12.l0;
        String originImgUri = ((StoryPublishInfo) aLambdaS235S0300000_12.l1).getOriginImgUri();
        if (originImgUri == null) {
            originImgUri = "";
        }
        Intent intentLJFF = C0LL5.LJFF(creationId, iSocialVideoEditGenerator, originImgUri, ((StoryPublishInfo) aLambdaS235S0300000_12.l1).getNoticeId());
        C0LL5.LJ(intentLJFF, it.getStickerList());
        ChallengeCenter challengeCenter = it.getChallengeCenter();
        Music music = it.getMusic();
        Intrinsics.checkNotNullParameter(intentLJFF, "<this>");
        Intrinsics.checkNotNullParameter(challengeCenter, "challengeCenter");
        if (music != null && (aVChallengeTranformMusicModelToChallenge = C2317371Fga.LJII.tranformMusicModelToChallenge(music.getChallenge())) != null) {
            challengeCenter.offerChallenges(IChallengeCenter.Type.EFFECT, IChallengeCenter.Status.SHOOT, CollectionsKt__CollectionsJVMKt.listOf(aVChallengeTranformMusicModelToChallenge));
        }
        ChallengeCenter challengeCenter2 = it.getChallengeCenter();
        Intrinsics.checkNotNullParameter(challengeCenter2, "challengeCenter");
        EditChallengeModel editChallengeModel = new EditChallengeModel();
        editChallengeModel.setChallengeCenter(challengeCenter2);
        C702560RaN.LJIJJ(intentLJFF, editChallengeModel);
        C0LL5.LIZLLL(intentLJFF, it.getMusic(), (StoryPublishInfo) aLambdaS235S0300000_12.l1, (ISocialVideoEditGenerator) aLambdaS235S0300000_12.l0);
        C0LL5.LIZJ(intentLJFF, it.getMusic());
        C0LL5.LIZIZ(intentLJFF, it.getCanvasVideoData(), (Pair) aLambdaS235S0300000_12.l2);
        StoryPublishInfo storyPublishInfo = (StoryPublishInfo) aLambdaS235S0300000_12.l1;
        IPageCallback storyPublishHooker = storyPublishInfo.getStoryPublishHooker();
        if (storyPublishHooker != null) {
            Bundle bundle = new Bundle();
            bundle.putBinder("social_express", storyPublishHooker.asBinder());
            intentLJFF.putExtra("extra_story_publish_hook_binder", bundle);
        }
        if (!TextUtils.isEmpty(storyPublishInfo.getActivityExtraJson())) {
            intentLJFF.putExtra("activity_extra_json", storyPublishInfo.getActivityExtraJson());
        }
        if (storyPublishInfo.getActivityVideoType() != 0) {
            intentLJFF.putExtra("activity_video_type", storyPublishInfo.getActivityVideoType());
        }
        if (storyPublishInfo.getEcParams() != null) {
            intentLJFF.putExtra("ecom_share_track_params", storyPublishInfo.getEcParams());
        }
        if (!TextUtils.isEmpty(storyPublishInfo.getMusicPublishFrom())) {
            intentLJFF.putExtra("music_publish_from", storyPublishInfo.getMusicPublishFrom());
        }
        return intentLJFF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String str;
        String str2;
        String str3;
        Map<String, String> publishTrackJson;
        InteractInfo interactInfo = (InteractInfo) obj;
        Intrinsics.checkNotNullParameter(interactInfo, "$this$interactInfo");
        interactInfo.setEnable(true);
        VideoShareInfoStruct videoShareInfoStruct = new VideoShareInfoStruct();
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS235S0300000_12.l1;
        C0L8H c0l8h = (C0L8H) aLambdaS235S0300000_12.l2;
        Integer num = (Integer) aLambdaS235S0300000_12.l0;
        videoShareInfoStruct.awemeId = shareVideoToStoryModel.getShareFromKey();
        String str4 = c0l8h.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        videoShareInfoStruct.authorName = str4;
        Map<String, String> extraInfo = shareVideoToStoryModel.getExtraInfo();
        String shareFromKey = null;
        if (extraInfo != null) {
            str = extraInfo.get("authorUid");
        } else {
            str = null;
        }
        videoShareInfoStruct.authorId = str;
        Map<String, String> extraInfo2 = shareVideoToStoryModel.getExtraInfo();
        if (extraInfo2 != null) {
            str2 = extraInfo2.get("secAuthorUid");
        } else {
            str2 = null;
        }
        videoShareInfoStruct.secAuthorId = str2;
        if (Intrinsics.areEqual(shareVideoToStoryModel.getShareFromType(), ShareFromType.SHARE_COMMENT.getType())) {
            BizData bizdata = shareVideoToStoryModel.getBizdata();
            if (bizdata != null && (publishTrackJson = bizdata.getPublishTrackJson()) != null) {
                str3 = publishTrackJson.get("is_share_from_comment");
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
                shareFromKey = shareVideoToStoryModel.getShareFromKey();
            }
        }
        videoShareInfoStruct.commentId = shareFromKey;
        videoShareInfoStruct.shareFromKey = shareVideoToStoryModel.getShareFromKey();
        videoShareInfoStruct.shareFromType = shareVideoToStoryModel.getShareFromType();
        videoShareInfoStruct.extra = C0L8Y.LIZJ(shareVideoToStoryModel.getExtraInfo());
        if (num == null || num.intValue() != -1) {
            videoShareInfoStruct.imageIndex = String.valueOf(num);
        }
        interactInfo.setVideoShareInfo(videoShareInfoStruct);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        String str;
        String str2;
        String str3;
        Map<String, String> publishTrackJson;
        com.ss.android.ugc.aweme.services.composer.edit.InteractInfo interactInfo = (com.ss.android.ugc.aweme.services.composer.edit.InteractInfo) obj;
        Intrinsics.checkNotNullParameter(interactInfo, "$this$interactInfo");
        interactInfo.setEnable(true);
        VideoShareInfoStruct videoShareInfoStruct = new VideoShareInfoStruct();
        ShareVideoToStoryModel shareVideoToStoryModel = (ShareVideoToStoryModel) aLambdaS235S0300000_12.l1;
        C0L8H c0l8h = (C0L8H) aLambdaS235S0300000_12.l2;
        Integer num = (Integer) aLambdaS235S0300000_12.l0;
        videoShareInfoStruct.awemeId = shareVideoToStoryModel.getShareFromKey();
        String str4 = c0l8h.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        videoShareInfoStruct.authorName = str4;
        Map<String, String> extraInfo = shareVideoToStoryModel.getExtraInfo();
        String shareFromKey = null;
        if (extraInfo != null) {
            str = extraInfo.get("authorUid");
        } else {
            str = null;
        }
        videoShareInfoStruct.authorId = str;
        Map<String, String> extraInfo2 = shareVideoToStoryModel.getExtraInfo();
        if (extraInfo2 != null) {
            str2 = extraInfo2.get("secAuthorUid");
        } else {
            str2 = null;
        }
        videoShareInfoStruct.secAuthorId = str2;
        if (Intrinsics.areEqual(shareVideoToStoryModel.getShareFromType(), ShareFromType.SHARE_COMMENT.getType())) {
            BizData bizdata = shareVideoToStoryModel.getBizdata();
            if (bizdata != null && (publishTrackJson = bizdata.getPublishTrackJson()) != null) {
                str3 = publishTrackJson.get("is_share_from_comment");
            } else {
                str3 = null;
            }
            if (Intrinsics.areEqual(str3, ProfileManager.VERSION)) {
                shareFromKey = shareVideoToStoryModel.getShareFromKey();
            }
        }
        videoShareInfoStruct.commentId = shareFromKey;
        videoShareInfoStruct.shareFromKey = shareVideoToStoryModel.getShareFromKey();
        videoShareInfoStruct.shareFromType = shareVideoToStoryModel.getShareFromType();
        videoShareInfoStruct.extra = C0L8Y.LIZJ(shareVideoToStoryModel.getExtraInfo());
        if (num == null || num.intValue() != -1) {
            videoShareInfoStruct.imageIndex = String.valueOf(num);
        }
        interactInfo.setVideoShareInfo(videoShareInfoStruct);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        Object next;
        String strLIZIZ;
        String localKV;
        String localKV2;
        List dataList = (List) obj;
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        RipsSessionListLiveViewModel ripsSessionListLiveViewModel = (RipsSessionListLiveViewModel) aLambdaS235S0300000_12.l2;
        Conversation conversation = (Conversation) aLambdaS235S0300000_12.l1;
        Iterator it = dataList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                GeneralFloatingBarExtModel generalFloatingBarExtModel = (GeneralFloatingBarExtModel) next;
                if (generalFloatingBarExtModel.LIZJ() == 4 && generalFloatingBarExtModel.LJIIJ() > 0) {
                    String strLIZIZ2 = generalFloatingBarExtModel.LIZIZ();
                    ripsSessionListLiveViewModel.getClass();
                    if (conversation == null || (localKV2 = conversation.getLocalKV("KEY_FLOATING_BAR_CANCEL_RECORD")) == null || !StringsKt__StringsKt.contains$default((CharSequence) localKV2, (CharSequence) strLIZIZ2, false, 2, (Object) null)) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        GeneralFloatingBarExtModel generalFloatingBarExtModel2 = (GeneralFloatingBarExtModel) next;
        if (generalFloatingBarExtModel2 != null) {
            strLIZIZ = generalFloatingBarExtModel2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        RipsSessionListLiveViewModel ripsSessionListLiveViewModel2 = (RipsSessionListLiveViewModel) aLambdaS235S0300000_12.l2;
        Conversation conversation2 = (Conversation) aLambdaS235S0300000_12.l1;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : dataList) {
            GeneralFloatingBarExtModel generalFloatingBarExtModel3 = (GeneralFloatingBarExtModel) obj2;
            if (generalFloatingBarExtModel3.LIZJ() == 5 && generalFloatingBarExtModel3.LJIIJ() > 0) {
                String strLIZIZ3 = generalFloatingBarExtModel3.LIZIZ();
                ripsSessionListLiveViewModel2.getClass();
                if (conversation2 == null || (localKV = conversation2.getLocalKV("KEY_FLOATING_BAR_CANCEL_RECORD")) == null || !StringsKt__StringsKt.contains$default((CharSequence) localKV, (CharSequence) strLIZIZ3, false, 2, (Object) null)) {
                    arrayList.add(obj2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((GeneralFloatingBarExtModel) it2.next()).LIZIZ());
        }
        if (strLIZIZ == null) {
            ((RipsSessionListLiveViewModel) aLambdaS235S0300000_12.l2).Yk1((Conversation) aLambdaS235S0300000_12.l1, Boolean.FALSE, null);
        }
        if (arrayList2.isEmpty()) {
            ((RipsSessionListLiveViewModel) aLambdaS235S0300000_12.l2).Yk1((Conversation) aLambdaS235S0300000_12.l1, null, Boolean.FALSE);
        }
        final ArrayList arrayList3 = new ArrayList();
        final RipsSessionListLiveViewModel ripsSessionListLiveViewModel3 = (RipsSessionListLiveViewModel) aLambdaS235S0300000_12.l2;
        Conversation conversation3 = (Conversation) aLambdaS235S0300000_12.l1;
        Function0 function0 = (Function0) aLambdaS235S0300000_12.l0;
        if (strLIZIZ != null) {
            arrayList3.add(TuplesKt.to(strLIZIZ, 4));
        }
        if (!arrayList2.isEmpty()) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList4.add(TuplesKt.to(it3.next(), 5));
            }
            arrayList3.addAll(arrayList4);
        }
        if (!arrayList3.isEmpty()) {
            final long conversationShortId = conversation3.getConversationShortId();
            final ALambdaS235S0300000_12 aLambdaS235S0300000_122 = new ALambdaS235S0300000_12(ripsSessionListLiveViewModel3, (RipsSessionListLiveViewModel) conversation3, (Conversation) function0, (Function0<Unit>) 33);
            if (!ripsSessionListLiveViewModel3.f.contains(Long.valueOf(conversationShortId))) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(((Pair) it4.next()).getFirst());
                }
                CommonNetApiUtil.LIZ.checkForFloatingBar(conversationShortId, C0HW1.LIZIZ(arrayList5)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS99S0100000_12((Function1) new Function1<CheckFloatingBarResponse, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListLiveViewModel$checkVisibility$disposable$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(CheckFloatingBarResponse checkFloatingBarResponse) {
                        ArrayList arrayList6;
                        boolean z;
                        Object next2;
                        int iIntValue;
                        Map<String, Boolean> barShowMap = checkFloatingBarResponse.getBarShowMap();
                        if (barShowMap != null) {
                            List<Pair<String, Integer>> list = arrayList3;
                            arrayList6 = new ArrayList(barShowMap.size());
                            for (Map.Entry<String, Boolean> entry : barShowMap.entrySet()) {
                                String key = entry.getKey();
                                boolean zBooleanValue = entry.getValue().booleanValue();
                                Iterator<T> it5 = list.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next2 = it5.next();
                                        if (Intrinsics.areEqual(((Pair) next2).getFirst(), key)) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                Pair pair = (Pair) next2;
                                if (pair != null) {
                                    iIntValue = ((Number) pair.getSecond()).intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBarSessionList;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("checkVisibility: barType=0, while id=");
                                sb.append(key);
                                sb.append(", visible=");
                                sb.append(zBooleanValue);
                                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                                arrayList6.add(new Triple(Integer.valueOf(iIntValue), key, Boolean.valueOf(zBooleanValue)));
                            }
                        } else {
                            arrayList6 = null;
                        }
                        HashMap map = new HashMap();
                        if (arrayList6 != null) {
                            Iterator it6 = arrayList6.iterator();
                            while (it6.hasNext()) {
                                Triple triple = (Triple) it6.next();
                                if (!map.containsKey(triple.getFirst())) {
                                    map.put(triple.getFirst(), triple.getThird());
                                } else {
                                    Object first = triple.getFirst();
                                    Object obj3 = map.get(triple.getFirst());
                                    Intrinsics.checkNotNull(obj3);
                                    if (!((Boolean) obj3).booleanValue() && !((Boolean) triple.getThird()).booleanValue()) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    map.put(first, Boolean.valueOf(z));
                                }
                            }
                        }
                        aLambdaS235S0300000_122.invoke(map);
                        ripsSessionListLiveViewModel3.f.remove(Long.valueOf(conversationShortId));
                        IMModuleTag iMModuleTag2 = IMModuleTag.NewFloatingBarSessionList;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("checkForDoubleCheck success, rstMap:");
                        sb2.append(map);
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                        return Unit.INSTANCE;
                    }
                }, 52), new AConsumerS99S0100000_12((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListLiveViewModel$checkVisibility$disposable$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                        aLambdaS235S0300000_122.invoke(MapsKt__MapsKt.emptyMap());
                        ripsSessionListLiveViewModel3.f.remove(Long.valueOf(conversationShortId));
                        IMModuleTag iMModuleTag = IMModuleTag.NewFloatingBarSessionList;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("checkForDoubleCheck error:");
                        sb.append(th);
                        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                        return Unit.INSTANCE;
                    }
                }, 52));
            }
        } else {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS235S0300000_12 aLambdaS235S0300000_12, Object obj) {
        LandingStrategy landingStrategy;
        LandingStrategy landingStrategy2;
        String scheme;
        String scheme2;
        LandingStrategy landingStrategy3;
        Intent intent = (Intent) obj;
        Intrinsics.checkNotNullParameter(intent, "intent");
        IntentExtKt.putComposerCreationData(intent, (Creation) aLambdaS235S0300000_12.l1);
        IntentExtKt.putComposerMobData(intent, (Creation) aLambdaS235S0300000_12.l1);
        IntentExtKt.putComposerActivityData(intent, (Creation) aLambdaS235S0300000_12.l1);
        PublishComposer publish = ((Creation) aLambdaS235S0300000_12.l1).getPublish();
        Mission mission = null;
        if (publish != null && (landingStrategy = publish.getLandingStrategy()) != null) {
            boolean noLanding = landingStrategy.getNoLanding();
            Creation creation = (Creation) aLambdaS235S0300000_12.l1;
            intent.putExtra("extra_publish_no_landing", noLanding);
            if (noLanding) {
                PublishNoLandingStack.Companion companion = PublishNoLandingStack.Companion;
                PublishComposer publish2 = creation.getPublish();
                if (publish2 != null && (landingStrategy3 = publish2.getLandingStrategy()) != null) {
                    scheme2 = landingStrategy3.getScheme();
                } else {
                    scheme2 = null;
                }
                intent.putExtra("extra_publish_no_landing_stack", companion.getPublishNoLandingStack(scheme2));
            }
            PublishComposer publish3 = creation.getPublish();
            if (publish3 != null && (landingStrategy2 = publish3.getLandingStrategy()) != null && (scheme = landingStrategy2.getScheme()) != null) {
                intent.putExtra("extra_publish_no_landing_schema", scheme);
            }
        }
        IntentExtKt.putPublishModel(intent, (Creation) aLambdaS235S0300000_12.l1, (Activity) aLambdaS235S0300000_12.l0);
        IntentExtKt.putCommerceModel(intent, (Creation) aLambdaS235S0300000_12.l1);
        ComposerServiceImpl composerServiceImpl = (ComposerServiceImpl) aLambdaS235S0300000_12.l2;
        PublishComposer publish4 = ((Creation) aLambdaS235S0300000_12.l1).getPublish();
        if (publish4 != null) {
            mission = publish4.getMission();
        }
        composerServiceImpl.getClass();
        if (mission != null && (!mission.getChallengeNames().isEmpty() || !mission.getMentionedUsers().isEmpty())) {
            C701690RXo c701690RXoLJ = C701690RXo.LJ();
            List<String> challengeNames = mission.getChallengeNames();
            List<com.ss.ugc.aweme.creation.base.User> mentionedUsers = mission.getMentionedUsers();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mentionedUsers, 10));
            for (com.ss.ugc.aweme.creation.base.User user : mentionedUsers) {
                TaskMentionedUser taskMentionedUser = new TaskMentionedUser();
                taskMentionedUser.setUserId(user.getUserId());
                taskMentionedUser.setNickname(user.getNickname());
                taskMentionedUser.setSecUid(taskMentionedUser.getSecUid());
                arrayList.add(taskMentionedUser);
            }
            c701690RXoLJ.LJFF = new C701360RWh(null, null, null, null, null, null, challengeNames, CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList), null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x015c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0334  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS235S0300000_12 r26, java.lang.Object r27) {
        /*
            Method dump skipped, instructions count: 928
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS235S0300000_12.invoke$15(kotlin.jvm.internal.ALambdaS235S0300000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0169 A[Catch: Exception -> 0x017a, TryCatch #0 {Exception -> 0x017a, blocks: (B:39:0x0145, B:41:0x0151, B:43:0x0157, B:45:0x015d, B:48:0x0169, B:49:0x0171), top: B:66:0x0145 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$90(kotlin.jvm.internal.ALambdaS235S0300000_12 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS235S0300000_12.invoke$90(kotlin.jvm.internal.ALambdaS235S0300000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154 A[Catch: Exception -> 0x020c, TryCatch #0 {Exception -> 0x020c, blocks: (B:38:0x0130, B:40:0x013c, B:42:0x0142, B:44:0x0148, B:47:0x0154, B:48:0x015c), top: B:67:0x0130 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$91(kotlin.jvm.internal.ALambdaS235S0300000_12 r13, java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS235S0300000_12.invoke$91(kotlin.jvm.internal.ALambdaS235S0300000_12, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(PictureMockViewModel pictureMockViewModel, PictureMockViewModel pictureMockViewModel2, Function1<? super List<C2239721Ced>, Unit> function1, Message message) {
        super(1);
        this.$t = message;
        this.l2 = pictureMockViewModel;
        this.l0 = pictureMockViewModel2;
        this.l1 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(C0KSE c0kse, C0KSE c0kse2, AuthConfig authConfig, List<Pair<String, String>> list) {
        super(1);
        this.$t = list;
        this.l2 = c0kse;
        this.l0 = c0kse2;
        this.l1 = authConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(PhotosSharePresenter photosSharePresenter, Bitmap bitmap, CanvasNewStyleInputParam canvasNewStyleInputParam, int i) {
        super(1);
        this.$t = i;
        this.l2 = photosSharePresenter;
        this.l0 = bitmap;
        this.l1 = canvasNewStyleInputParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(AIImageExpandUIComponent aIImageExpandUIComponent, AIImageExpandUIComponent aIImageExpandUIComponent2, File file, Pair<Integer, Integer> pair) {
        super(1);
        this.$t = pair;
        this.l2 = aIImageExpandUIComponent;
        this.l0 = aIImageExpandUIComponent2;
        this.l1 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(C1088560eKB c1088560eKB, Context context, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l2 = c1088560eKB;
        this.l0 = context;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(CloneXServiceBridgeImpl cloneXServiceBridgeImpl, Context context, User user, int i) {
        super(1);
        this.$t = i;
        this.l2 = cloneXServiceBridgeImpl;
        this.l0 = context;
        this.l1 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS235S0300000_12(MomentAlbumLauncher momentAlbumLauncher, FragmentActivity fragmentActivity, MomentAlbumLauncherConfig momentAlbumLauncherConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = momentAlbumLauncher;
        this.l0 = fragmentActivity;
        this.l1 = momentAlbumLauncherConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS235S0300000_12(IAVEffectService iAVEffectService, IAVEffectService iAVEffectService2, Context context, Function1<? super EffectPlatformBuilder, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l2 = iAVEffectService;
        this.l0 = iAVEffectService2;
        this.l1 = context;
    }
}
