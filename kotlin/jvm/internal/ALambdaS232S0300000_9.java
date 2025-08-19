package kotlin.jvm.internal;

import X.AbstractC2274651Dts;
import X.AbstractC427230GiM;
import X.C0G4C;
import X.C0G9A;
import X.C0GB3;
import X.C0GF1;
import X.C0GFS;
import X.C0GHV;
import X.C0GK2;
import X.C0GOG;
import X.C0GOH;
import X.C0GQE;
import X.C0GU1;
import X.C0GU4;
import X.C0GVN;
import X.C0GVO;
import X.C0GVP;
import X.C0GVW;
import X.C0GW1;
import X.C0R9P;
import X.C0TKB;
import X.C1289670jYY;
import X.C1339020kq9;
import X.C1387700m6f;
import X.C1898770zOy;
import X.C1G59;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C368201Oj;
import X.C368301Ok;
import X.C417890GKa;
import X.C417920GKd;
import X.C418320GLr;
import X.C418540GMn;
import X.C418830GNq;
import X.C419170GOy;
import X.C419500GQf;
import X.C419590GQo;
import X.C420770GVc;
import X.C420780GVd;
import X.C420790GVe;
import X.C422010GZw;
import X.C423300Gc1;
import X.C424330Gdg;
import X.C425060Ger;
import X.C425370GfM;
import X.C426320Ggt;
import X.C426470Gh8;
import X.C427880GjP;
import X.C429090GlM;
import X.C429440Glv;
import X.C429860Gmb;
import X.C500380Jd3;
import X.C540660L2f;
import X.C545170LJo;
import X.C715310Ruw;
import X.C750150TNy;
import X.C761230Tmo;
import X.C817760Vvn;
import X.InterfaceC410620Fwf;
import X.InterfaceC419650GQu;
import X.InterfaceC426440Gh5;
import X.InterfaceC427000Ghz;
import X.InterfaceC428940Gl7;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import X.InterfaceC760890TmG;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.INPPreprocessAIGCCallback;
import com.bytedance.creationkit.jni.NPAIGCRequestInfo;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.vealgorithm.VECommonAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VECommonParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcProcessResponse;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCBusinessMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AIGCMobParams;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.album.AvAlbumConfig;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.external.ability.MvThemeServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedShareAwemeDetailsResp;
import com.ss.android.ugc.aweme.feedliveshare.screen.model.FlsAwemeModel;
import com.ss.android.ugc.aweme.framework.services.dyext.LoadPluginScope;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.panel.prop.PropDetailFeedPanel;
import com.ss.android.ugc.aweme.pixelplastic.album.PixelPlasticEnterAlbumAction;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPreviewImageMethod;
import com.ss.android.ugc.aweme.profile.OrderType;
import com.ss.android.ugc.aweme.profile.orderCenter.OrderCenterComponent;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetApi;
import com.ss.android.ugc.aweme.profile.panda.network.PandaNetworkKt;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.FlowPage;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.IFlowResult;
import com.ss.android.ugc.aweme.services.composer.IFlowResultCallback;
import com.ss.android.ugc.aweme.services.composer.album.AlbumComposerCompat;
import com.ss.android.ugc.aweme.services.composer.album.AlbumImageRatio;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.common.DataConfigDSL;
import com.ss.android.ugc.aweme.services.composer.common.MVDataConfigCompat;
import com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.services.composer.feature.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.services.composer.flow.result.EditorCompileFlowResult;
import com.ss.android.ugc.aweme.services.composer.tools.FaceImageCheckResult;
import com.ss.android.ugc.aweme.services.composer.tools.IEffectCheckerResult;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequest;
import com.ss.android.ugc.aweme.services.external.ui.IRecordService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.mvtheme.OnProgressListener;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationAddKeywordsPanelComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationCreatePanelComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsDataComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsImagePreviewUIComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.AIGCUgcFusionToolsUIComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.CreateObjectStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.EditorHelperStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.AICreationCreateLoraPanelComponentNew;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom.AICreationLoraCustomPanelComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.duet.MultiLoraDuetPanelComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.lora.p033switch.LoraMultiPortraitSwitchPanelComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.model.AIGCUgcFusionToolsPagePresetData;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.component.AIProfilePortraitHomepageUIComponent;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.aigc.monitor.AIGCPerfMonitorParamProvidersKt;
import com.ss.android.ugc.aweme.shortvideo.creation_jumper.AIGCEffectAlbumJumper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AICreationQueueInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AIGCUgcFusionToolsData;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcLivePhotoInfo;
import com.ss.android.ugc.aweme.shortvideo.editmodel.AigcMedia;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import com.ss.android.ugc.aweme.shortvideo.model.LivePhotoModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.business.core.CreativeBizCoreMobEventName;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.choosemedia.RecordServiceEnterAlbumAction;
import com.ss.android.ugc.aweme.shortvideo.ui.ActivityCallbackRegisterLogicComponent;
import com.ss.android.ugc.aweme.shortvideo.ui.common.components.reeditmediadownload.ReeditVideoDownloadImpl;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.social.util.SourceUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.channel.monitor.EffectMonitorServiceResolver;
import com.ss.android.ugc.aweme.sticker.common.lynx.LynxFontLoader$init$1$loadFont$1$1;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.template.TemplateMob;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.CollectionDelegate;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.DetailViewModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailItemFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.SingleMvDetailFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.MultiVideoSaveHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AdvancedEditMusicRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore.RedPacketRestoreHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.CutSaveHandler;
import com.ss.android.ugc.aweme.tools.draft.repository.task.SaveDraftTask;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.utils.DraftBoxMob;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.adapter.viewholder.AbsPreviewViewHolder;
import com.ss.android.ugc.aweme.tools.external.jxpublishparse.JxPublishVideoJumpActivity;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcAsyncTemplateEnterType;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.async.logic.AigcAsyncTemplateDraftLogic;
import com.ss.android.ugc.aweme.tools.infini.core.SCEditRootScene;
import com.ss.android.ugc.aweme.tools.infini.core.eventdispatch.ActivityEventComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.debugtool.InfiniSaveDraftComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.HistoryUnifyAIGCEditUpdateHelper;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.IMAIGCTransferToAsyncComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAICreationCommonLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.InfiniAIStickerGuideComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.UnifyAIGCEditTaskLogicComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.ugcFusion.InfiniSlideAigcUgcFusionComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoBottomLoadingPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniAILivePhotoComponent;
import com.ss.android.ugc.aweme.tools.infini.more.IninfiMoreSettingComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponent;
import com.ss.android.ugc.aweme.tools.infini.redpacket.InfiniRedPacketUIComponent;
import com.ss.android.ugc.aweme.tools.infini.smartbeauty.InfiniSmartBeautyUIComponent;
import com.ss.android.ugc.aweme.young.SchoolDailyButtonBottomView;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.multi_portrait.LoraMultiPortraitManagerUIComponent;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitManagerUIComponent;
import com.ss.android.ugc.gamora.recorder.inspire.search.InspireSearchComponent;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.algorithm.VEAlgoCommUnion;
import com.ss.android.vesdk.algorithm.VECommAlgoInfo;
import com.ss.android.vesdk.algorithm.VECommCallbackType;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.MvInfo;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.MVTargetPageType;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.ObservableEmitter;
import io.reactivex.SingleEmitter;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes2.dex */
public class ALambdaS232S0300000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(C0G4C c0g4c, C0G4C c0g4c2, List<String> list, IEffectCheckerResult iEffectCheckerResult) {
        super(1);
        this.$t = iEffectCheckerResult;
        this.l2 = c0g4c;
        this.l1 = c0g4c2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(C0GHV c0ghv, C0GHV c0ghv2, List<String> list, List<AigcRefImageResource> list2) {
        super(1);
        this.$t = list2;
        this.l2 = c0ghv;
        this.l0 = c0ghv2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C0GVN c0gvn, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c0gvn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C0GVO c0gvo, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c0gvo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C0GVP c0gvp, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c0gvp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C0GVW c0gvw, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c0gvw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C420770GVc c420770GVc, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c420770GVc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C420780GVd c420780GVd, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c420780GVd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, C420790GVe c420790GVe, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = c420790GVe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, AbstractC2274651Dts abstractC2274651Dts, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = abstractC2274651Dts;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, EditPageSlideEffectMobModel editPageSlideEffectMobModel, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l0 = editPageSlideEffectMobModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, SCEditRootScene sCEditRootScene, int i) {
        super(1);
        this.$t = i;
        this.l0 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l1 = sCEditRootScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C0GW1 c0gw1, AlsComponentBuilder alsComponentBuilder, Ref.ObjectRef objectRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = c0gw1;
        this.l2 = alsComponentBuilder;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(C422010GZw c422010GZw, AICreationModel aICreationModel, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l2 = c422010GZw;
        this.l0 = aICreationModel;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(C426320Ggt c426320Ggt, C426320Ggt<VideoPublishEditModel> c426320Ggt2, SaveDraftTask saveDraftTask, Function1<? super String, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c426320Ggt;
        this.l2 = c426320Ggt2;
        this.l0 = saveDraftTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(InterfaceC741680SwN interfaceC741680SwN, AigcProcessResponse aigcProcessResponse, InfiniAILivePhotoComponent infiniAILivePhotoComponent, int i) {
        super(1);
        this.$t = i;
        this.l1 = interfaceC741680SwN;
        this.l0 = aigcProcessResponse;
        this.l2 = infiniAILivePhotoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(C1339020kq9 c1339020kq9, C1339020kq9 c1339020kq92, Aweme aweme, HashMap<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = c1339020kq9;
        this.l0 = c1339020kq92;
        this.l1 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Activity activity, Activity activity2, Creation creation, Function1<? super Bundle, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(NPAIGCRequestInfo nPAIGCRequestInfo, NPAIGCRequestInfo nPAIGCRequestInfo2, Function2<? super String, ? super Boolean, Unit> function2, INPPreprocessAIGCCallback iNPPreprocessAIGCCallback) {
        super(1);
        this.$t = iNPPreprocessAIGCCallback;
        this.l1 = nPAIGCRequestInfo;
        this.l2 = nPAIGCRequestInfo2;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(LocalAigcProcessResponse localAigcProcessResponse, LocalAigcProcessResponse localAigcProcessResponse2, UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent, List<AigcMedia> list) {
        super(1);
        this.$t = list;
        this.l1 = localAigcProcessResponse;
        this.l2 = localAigcProcessResponse2;
        this.l0 = unifyAIGCEditEffectComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(AwemeDraft awemeDraft, EditPageSlideEffectMobModel editPageSlideEffectMobModel, AICreationQueueInfo aICreationQueueInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = awemeDraft;
        this.l2 = editPageSlideEffectMobModel;
        this.l0 = aICreationQueueInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(AwemeDraft awemeDraft, AwemeDraft awemeDraft2, CreationData creationData, ObservableEmitter<C427880GjP> observableEmitter) {
        super(1);
        this.$t = observableEmitter;
        this.l2 = awemeDraft;
        this.l0 = awemeDraft2;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(DraftSaveFrom draftSaveFrom, DraftSaveFrom draftSaveFrom2, InfiniSaveDraftComponent infiniSaveDraftComponent, Function1<? super AwemeDraft, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l0 = draftSaveFrom;
        this.l2 = draftSaveFrom2;
        this.l1 = infiniSaveDraftComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(MvThemeServiceImpl mvThemeServiceImpl, MvThemeServiceImpl mvThemeServiceImpl2, Context context, WeakReference<OnProgressListener> weakReference) {
        super(1);
        this.$t = weakReference;
        this.l2 = mvThemeServiceImpl;
        this.l0 = mvThemeServiceImpl2;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(TmpMaterialDetail tmpMaterialDetail, Aweme aweme, ICategory iCategory, int i) {
        super(1);
        this.$t = i;
        this.l2 = tmpMaterialDetail;
        this.l0 = aweme;
        this.l1 = iCategory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(PixelPlasticEnterAlbumAction pixelPlasticEnterAlbumAction, PixelPlasticEnterAlbumAction pixelPlasticEnterAlbumAction2, Map<String, String> map, Creation creation) {
        super(1);
        this.$t = creation;
        this.l2 = pixelPlasticEnterAlbumAction;
        this.l0 = pixelPlasticEnterAlbumAction2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(OrderCenterComponent orderCenterComponent, OrderCenterComponent orderCenterComponent2, OrderType orderType, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l2 = orderCenterComponent;
        this.l1 = orderCenterComponent2;
        this.l0 = orderType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Creation creation, Creation creation2, PixelPlasticEnterAlbumAction pixelPlasticEnterAlbumAction, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l1 = creation;
        this.l2 = creation2;
        this.l0 = pixelPlasticEnterAlbumAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(Creation creation, Ref.IntRef intRef, AvAlbumConfig avAlbumConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = creation;
        this.l0 = intRef;
        this.l1 = avAlbumConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(ClipComposer clipComposer, InterfaceC741680SwN interfaceC741680SwN, PackComposer packComposer, int i) {
        super(1);
        this.$t = i;
        this.l2 = clipComposer;
        this.l1 = interfaceC741680SwN;
        this.l0 = packComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(ClipComposer clipComposer, InfiniSlideAigcUgcFusionComponent infiniSlideAigcUgcFusionComponent, PackComposer packComposer, int i) {
        super(1);
        this.$t = i;
        this.l1 = clipComposer;
        this.l2 = infiniSlideAigcUgcFusionComponent;
        this.l0 = packComposer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData, InterfaceC419650GQu interfaceC419650GQu, C419590GQo c419590GQo, int i) {
        super(1);
        this.$t = i;
        this.l1 = aIGCUgcFusionToolsPagePresetData;
        this.l0 = interfaceC419650GQu;
        this.l2 = c419590GQo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Effect effect, Map<String, ? extends Object> map) {
        super(1);
        this.$t = map;
        this.l2 = shortVideoContext;
        this.l0 = shortVideoContext2;
        this.l1 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(ShortVideoContext shortVideoContext, ShortVideoContext shortVideoContext2, Map<String, String> map, Map<String, String> map2) {
        super(1);
        this.$t = map2;
        this.l2 = shortVideoContext;
        this.l1 = shortVideoContext2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(AIGCEffectAlbumJumper aIGCEffectAlbumJumper, AICreationModel aICreationModel, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l2 = aIGCEffectAlbumJumper;
        this.l0 = aICreationModel;
        this.l1 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(LivePhotoModel livePhotoModel, LivePhotoModel livePhotoModel2, Effect effect, Function1<? super Effect, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = livePhotoModel;
        this.l0 = livePhotoModel2;
        this.l2 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(RecordServiceEnterAlbumAction recordServiceEnterAlbumAction, Ref.IntRef intRef, AvAlbumConfig avAlbumConfig, int i) {
        super(1);
        this.$t = i;
        this.l2 = recordServiceEnterAlbumAction;
        this.l0 = intRef;
        this.l1 = avAlbumConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(ReeditVideoDownloadImpl reeditVideoDownloadImpl, ReeditVideoDownloadImpl reeditVideoDownloadImpl2, CreationData creationData, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = reeditVideoDownloadImpl;
        this.l0 = reeditVideoDownloadImpl2;
        this.l1 = creationData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(InteractStickerStruct interactStickerStruct, Music music, PropDetailFeedPanel propDetailFeedPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactStickerStruct;
        this.l0 = music;
        this.l2 = propDetailFeedPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(MvDetailItemFragment mvDetailItemFragment, NewMvItem newMvItem, DetailViewModel detailViewModel, int i) {
        super(1);
        this.$t = i;
        this.l2 = mvDetailItemFragment;
        this.l0 = newMvItem;
        this.l1 = detailViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(SingleMvDetailFragment singleMvDetailFragment, View view, View view2, int i) {
        super(1);
        this.$t = i;
        this.l2 = singleMvDetailFragment;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(AdvancedEditMusicRestoreHandler advancedEditMusicRestoreHandler, Music music, AwemeDraft awemeDraft, int i) {
        super(1);
        this.$t = i;
        this.l2 = advancedEditMusicRestoreHandler;
        this.l1 = music;
        this.l0 = awemeDraft;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(RedPacketRestoreHandler redPacketRestoreHandler, RedPacketRestoreHandler redPacketRestoreHandler2, InterfaceC427000Ghz interfaceC427000Ghz, SingleEmitter<C429090GlM> singleEmitter) {
        super(1);
        this.$t = singleEmitter;
        this.l2 = redPacketRestoreHandler;
        this.l0 = redPacketRestoreHandler2;
        this.l1 = interfaceC427000Ghz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(AigcTemplateAsyncComponent aigcTemplateAsyncComponent, NPAIGCRequestInfo nPAIGCRequestInfo, AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1 aigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1, int i) {
        super(1);
        this.$t = i;
        this.l1 = aigcTemplateAsyncComponent;
        this.l0 = nPAIGCRequestInfo;
        this.l2 = aigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(AigcAsyncTemplateDraftLogic aigcAsyncTemplateDraftLogic, AigcAsyncTemplateDraftLogic aigcAsyncTemplateDraftLogic2, C0GQE c0gqe, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = aigcAsyncTemplateDraftLogic;
        this.l1 = aigcAsyncTemplateDraftLogic2;
        this.l0 = c0gqe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(HistoryUnifyAIGCEditUpdateHelper historyUnifyAIGCEditUpdateHelper, HistoryUnifyAIGCEditUpdateHelper historyUnifyAIGCEditUpdateHelper2, List<InterfaceC741680SwN> list, InterfaceC756950Tfu interfaceC756950Tfu) {
        super(1);
        this.$t = interfaceC756950Tfu;
        this.l2 = historyUnifyAIGCEditUpdateHelper;
        this.l1 = historyUnifyAIGCEditUpdateHelper2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(SchoolDailyButtonBottomView schoolDailyButtonBottomView, Context context, RecordConfig.Builder builder, int i) {
        super(1);
        this.$t = i;
        this.l2 = schoolDailyButtonBottomView;
        this.l1 = context;
        this.l0 = builder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(List list, List<? extends List<String>> list2, List<? extends List<String>> list3, List<? extends List<String>> list4) {
        super(1);
        this.$t = list4;
        this.l0 = list;
        this.l2 = list2;
        this.l1 = list3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Map map, Map<String, String> map2, EffectMonitorServiceResolver effectMonitorServiceResolver, Effect effect) {
        super(1);
        this.$t = effect;
        this.l1 = map;
        this.l2 = map2;
        this.l0 = effectMonitorServiceResolver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Continuation continuation, Continuation<? super Unit> continuation2, C0G9A c0g9a, C0GU1 c0gu1) {
        super(1);
        this.$t = c0gu1;
        this.l0 = continuation;
        this.l2 = continuation2;
        this.l1 = c0g9a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Function0 function0, Function0<Unit> function02, Long l, FlsAwemeModel flsAwemeModel) {
        super(1);
        this.$t = flsAwemeModel;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Function1 function1, Function1<? super Boolean, Unit> function12, Activity activity, Bundle bundle) {
        super(1);
        this.$t = bundle;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Function1 function1, Function1<? super Boolean, Unit> function12, Tarot tarot, TarotV2 tarotV2) {
        super(1);
        this.$t = tarotV2;
        this.l0 = function1;
        this.l1 = function12;
        this.l2 = tarot;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Function1 function1, Function1<? super List<? extends InterfaceC741680SwN>, Unit> function12, List<InterfaceC741680SwN> list, InterfaceC756950Tfu interfaceC756950Tfu) {
        super(1);
        this.$t = interfaceC756950Tfu;
        this.l0 = function1;
        this.l2 = function12;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Function1 function1, Function1<? super Throwable, Unit> function12, List<String> list, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = function1;
        this.l0 = function12;
        this.l2 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Function1 function1, Function1<? super Throwable, Unit> function12, Function0<Unit> function0, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = function1;
        this.l2 = function12;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, CountDownLatch countDownLatch, Function2<? super String, ? super Boolean, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l2 = booleanRef;
        this.l0 = booleanRef2;
        this.l1 = countDownLatch;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(Ref.BooleanRef booleanRef, Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(1);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = intRef;
        this.l2 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(Ref.IntRef intRef, Activity activity, AvAlbumConfig avAlbumConfig, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = activity;
        this.l2 = avAlbumConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(Ref.IntRef intRef, Context context, AvAlbumConfig avAlbumConfig, int i) {
        super(1);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = context;
        this.l2 = avAlbumConfig;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Effect it = (Effect) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return ((MvThemeServiceImpl) aLambdaS232S0300000_9.l2).downloadEffectResource((Context) aLambdaS232S0300000_9.l0, it, (WeakReference) aLambdaS232S0300000_9.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        IExternalService service = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        final Context context = (Context) aLambdaS232S0300000_9.l0;
        final Function2 function2 = (Function2) aLambdaS232S0300000_9.l1;
        final Intent intent = (Intent) aLambdaS232S0300000_9.l2;
        service.asyncService(context, "AVStoryService", new SimpleServiceLoadCallback() { // from class: X.0Ghd
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service2, long j) {
                Intrinsics.checkNotNullParameter(service2, "service");
                Function2<Context, Intent, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(context, intent);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS232S0300000_9.l0;
        final Creation creation = (Creation) aLambdaS232S0300000_9.l1;
        final XPoiPreviewImageMethod xPoiPreviewImageMethod = (XPoiPreviewImageMethod) aLambdaS232S0300000_9.l2;
        execute.asyncService(activity, "poipoipoi", new SimpleServiceLoadCallback() { // from class: X.0GnK
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final XPoiPreviewImageMethod xPoiPreviewImageMethod2 = xPoiPreviewImageMethod;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: X.0KLN
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "test_editor";
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r0v15, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r0v16, types: [java.util.Collection] */
                    /* JADX WARN: Type inference failed for: r0v18, types: [java.util.List] */
                    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.Collection] */
                    /* JADX WARN: Type inference failed for: r0v21, types: [java.util.ArrayList] */
                    /* JADX WARN: Type inference failed for: r0v22, types: [java.util.ArrayList] */
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        ?? EmptyList;
                        ?? EmptyList2;
                        List<String> second;
                        List<String> first;
                        List<String> second2;
                        List<String> first2;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        if (z) {
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "EditorCompileAndClosePageFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                if (!C520610KNc.LIZ()) {
                                    final XPoiPreviewImageMethod xPoiPreviewImageMethod3 = xPoiPreviewImageMethod2;
                                    final EditorCompileFlowResult selectedMaterials = (EditorCompileFlowResult) iFlowResult;
                                    xPoiPreviewImageMethod3.getClass();
                                    Intrinsics.checkNotNullParameter(selectedMaterials, "selectedMaterials");
                                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                                    if (currentActivity != null) {
                                        String strLIZ = C0KPX.LIZ(xPoiPreviewImageMethod3.getContextProviderFactory());
                                        if (strLIZ == null) {
                                            strLIZ = "";
                                        }
                                        final ArrayList arrayList = new ArrayList();
                                        Pair<List<String>, List<String>> result = selectedMaterials.getResult();
                                        if (result != null && (first2 = result.getFirst()) != null) {
                                            Iterator it = first2.iterator();
                                            while (it.hasNext()) {
                                                String strLIZ2 = C453100Hiz.LIZ(currentActivity, Uri.parse((String) it.next()));
                                                Intrinsics.checkNotNullExpressionValue(strLIZ2, "convertUriToPath(...)");
                                                arrayList.add(strLIZ2);
                                            }
                                        }
                                        Pair<List<String>, List<String>> result2 = selectedMaterials.getResult();
                                        if (result2 != null && (second2 = result2.getSecond()) != null) {
                                            Iterator it2 = second2.iterator();
                                            while (it2.hasNext()) {
                                                String strLIZ3 = C453100Hiz.LIZ(currentActivity, Uri.parse((String) it2.next()));
                                                Intrinsics.checkNotNullExpressionValue(strLIZ3, "convertUriToPath(...)");
                                                arrayList.add(strLIZ3);
                                            }
                                        }
                                        final ArrayList arrayList2 = new ArrayList();
                                        Lazy lazy = PoiCommentDraftHelper.LIZ;
                                        PoiCommentDraftHelper.LIZ(arrayList, PoiImageDownloadHelper.LJI(strLIZ), new C0KLH() { // from class: X.0KLL
                                            @Override // X.C0KLH
                                            public final void onComplete() {
                                                XPoiPreviewImageMethod xPoiPreviewImageMethod4 = xPoiPreviewImageMethod3;
                                                List<C0KLM> list = arrayList2;
                                                xPoiPreviewImageMethod4.getClass();
                                                ArrayList arrayList3 = new ArrayList();
                                                ArrayList arrayList4 = new ArrayList();
                                                for (Object obj2 : list) {
                                                    if (!((C0KLM) obj2).LIZIZ) {
                                                        arrayList4.add(obj2);
                                                    }
                                                }
                                                arrayList3.addAll(arrayList4);
                                                ArrayList arrayList5 = new ArrayList();
                                                ArrayList arrayList6 = new ArrayList();
                                                for (Object obj3 : list) {
                                                    if (((C0KLM) obj3).LIZIZ) {
                                                        arrayList6.add(obj3);
                                                    }
                                                }
                                                arrayList5.addAll(arrayList6);
                                                xPoiPreviewImageMethod4.LJ(arrayList3, arrayList5);
                                            }

                                            @Override // X.C0KLH
                                            public final void LIZ(C430020Gmr result3) {
                                                boolean zContains;
                                                List<String> second3;
                                                Intrinsics.checkNotNullParameter(result3, "result");
                                                if (result3.LIZJ >= 0 && arrayList.size() > result3.LIZJ) {
                                                    Pair<List<String>, List<String>> result4 = selectedMaterials.getResult();
                                                    if (result4 != null && (second3 = result4.getSecond()) != null) {
                                                        zContains = second3.contains(arrayList.get(result3.LIZJ));
                                                    } else {
                                                        zContains = false;
                                                    }
                                                    arrayList2.add(new C0KLM(result3.LIZLLL, zContains));
                                                }
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                ArrayList arrayList3 = new ArrayList();
                                EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                                Pair<List<String>, List<String>> result3 = editorCompileFlowResult.getResult();
                                if (result3 != null && (first = result3.getFirst()) != null) {
                                    EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(first, 10));
                                    Iterator it3 = first.iterator();
                                    while (it3.hasNext()) {
                                        EmptyList.add(new C0KLM((String) it3.next(), false));
                                    }
                                } else {
                                    EmptyList = CollectionsKt__CollectionsKt.emptyList();
                                }
                                arrayList3.addAll(EmptyList);
                                ArrayList arrayList4 = new ArrayList();
                                Pair<List<String>, List<String>> result4 = editorCompileFlowResult.getResult();
                                if (result4 != null && (second = result4.getSecond()) != null) {
                                    EmptyList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(second, 10));
                                    Iterator it4 = second.iterator();
                                    while (it4.hasNext()) {
                                        EmptyList2.add(new C0KLM((String) it4.next(), true));
                                    }
                                } else {
                                    EmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                                }
                                arrayList4.addAll(EmptyList2);
                                xPoiPreviewImageMethod2.LJ(arrayList3, arrayList4);
                            }
                            if (flowPage == FlowPage.EDITOR && Intrinsics.areEqual(actionTag, "POICommentEditorBackWithNoDialogFlowControl") && (iFlowResult instanceof EditorCompileFlowResult)) {
                                XPoiPreviewImageMethod xPoiPreviewImageMethod4 = xPoiPreviewImageMethod2;
                                InterfaceC520500KMr interfaceC520500KMr = (InterfaceC520500KMr) XBridgeKTXKt.createXModel(InterfaceC520500KMr.class);
                                interfaceC520500KMr.setNeedSave(Boolean.FALSE);
                                xPoiPreviewImageMethod4.LIZLLL(interfaceC520500KMr);
                            }
                        }
                    }
                });
                Activity activity2 = activity;
                EditorComposer infiniEditor = creation.getInfiniEditor();
                Intrinsics.checkNotNull(infiniEditor);
                IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, 384, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C423300Gc1 c423300Gc1 = new C423300Gc1(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        c423300Gc1.afterInit$als_release(jUptimeMillis);
        return c423300Gc1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        LoraPortraitManagerUIComponent loraPortraitManagerUIComponent = new LoraPortraitManagerUIComponent(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        loraPortraitManagerUIComponent.afterInit$als_release(jUptimeMillis);
        return loraPortraitManagerUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InspireSearchComponent inspireSearchComponent = new InspireSearchComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        inspireSearchComponent.afterInit$als_release(jUptimeMillis);
        return inspireSearchComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C418830GNq c418830GNq = new C418830GNq(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        c418830GNq.afterInit$als_release(jUptimeMillis);
        return c418830GNq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C423300Gc1 c423300Gc1 = new C423300Gc1(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        c423300Gc1.afterInit$als_release(jUptimeMillis);
        return c423300Gc1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        LoraPortraitManagerUIComponent loraPortraitManagerUIComponent = new LoraPortraitManagerUIComponent(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        loraPortraitManagerUIComponent.afterInit$als_release(jUptimeMillis);
        return loraPortraitManagerUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        LoraPortraitManagerUIComponent loraPortraitManagerUIComponent = new LoraPortraitManagerUIComponent(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        loraPortraitManagerUIComponent.afterInit$als_release(jUptimeMillis);
        return loraPortraitManagerUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C418830GNq c418830GNq = new C418830GNq(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        c418830GNq.afterInit$als_release(jUptimeMillis);
        return c418830GNq;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS232S0300000_9.l0;
        final IFlowResultCallback iFlowResultCallback = (IFlowResultCallback) aLambdaS232S0300000_9.l1;
        final Creation creation = (Creation) aLambdaS232S0300000_9.l2;
        execute.asyncService(activity, "ai_camera_launcher", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.search.component.ui.input.panel.AiCameraLauncher$launch$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                iComposerServiceComposerService.registerFlowControlCallback(iFlowResultCallback);
                Activity activity2 = activity;
                CameraComposer camera = creation.getCamera();
                Intrinsics.checkNotNull(camera);
                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activity2, camera, CreationDslKt.infiniEditor(AFLambdaS362S0000000_9.get$arr$(202)), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getAlbum(), null, 512, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AICreationCreatePanelComponent aICreationCreatePanelComponent = new AICreationCreatePanelComponent(it, (C0GVN) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aICreationCreatePanelComponent.afterInit$als_release(jUptimeMillis);
        return aICreationCreatePanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AICreationAddKeywordsPanelComponent aICreationAddKeywordsPanelComponent = new AICreationAddKeywordsPanelComponent((C0GVN) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aICreationAddKeywordsPanelComponent.afterInit$als_release(jUptimeMillis);
        return aICreationAddKeywordsPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AICreationLoraCustomPanelComponent aICreationLoraCustomPanelComponent = new AICreationLoraCustomPanelComponent(it, (C0GVN) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aICreationLoraCustomPanelComponent.afterInit$als_release(jUptimeMillis);
        return aICreationLoraCustomPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = new AIGCUgcFusionToolsUIComponent(it, (C0GVO) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aIGCUgcFusionToolsUIComponent.afterInit$als_release(jUptimeMillis);
        return aIGCUgcFusionToolsUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AIGCUgcFusionToolsImagePreviewUIComponent aIGCUgcFusionToolsImagePreviewUIComponent = new AIGCUgcFusionToolsImagePreviewUIComponent(it, (C0GVO) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aIGCUgcFusionToolsImagePreviewUIComponent.afterInit$als_release(jUptimeMillis);
        return aIGCUgcFusionToolsImagePreviewUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AICreationCreateLoraPanelComponentNew aICreationCreateLoraPanelComponentNew = new AICreationCreateLoraPanelComponentNew(it, (C420770GVc) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aICreationCreateLoraPanelComponentNew.afterInit$als_release(jUptimeMillis);
        return aICreationCreateLoraPanelComponentNew;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        LoraMultiPortraitManagerUIComponent loraMultiPortraitManagerUIComponent = new LoraMultiPortraitManagerUIComponent(it, (C0GVP) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        loraMultiPortraitManagerUIComponent.afterInit$als_release(jUptimeMillis);
        return loraMultiPortraitManagerUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        C0GOH setState = (C0GOH) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0GOH.LIZ(setState, (List) aLambdaS232S0300000_9.l0, (List) aLambdaS232S0300000_9.l2, (List) aLambdaS232S0300000_9.l1, 0, null, null, null, null, 8161);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        MultiLoraDuetPanelComponent multiLoraDuetPanelComponent = new MultiLoraDuetPanelComponent(it, (C420780GVd) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        multiLoraDuetPanelComponent.afterInit$als_release(jUptimeMillis);
        return multiLoraDuetPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        LoraMultiPortraitSwitchPanelComponent loraMultiPortraitSwitchPanelComponent = new LoraMultiPortraitSwitchPanelComponent(it, (C420790GVe) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        loraMultiPortraitSwitchPanelComponent.afterInit$als_release(jUptimeMillis);
        return loraMultiPortraitSwitchPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActivityCallbackRegisterLogicComponent activityCallbackRegisterLogicComponent = ((C0GVW) aLambdaS232S0300000_9.l1).a;
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        AlsComponentBuilder.LIZ(activityCallbackRegisterLogicComponent, jUptimeMillis);
        return activityCallbackRegisterLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        C429440Glv.LIZLLL("success from local cache with unzip");
        ((LivePhotoModel) aLambdaS232S0300000_9.l1).setEffect((Effect) aLambdaS232S0300000_9.l0);
        ((Function1) aLambdaS232S0300000_9.l2).invoke((Effect) aLambdaS232S0300000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMusicPanelComponent infiniMusicPanelComponent = new InfiniMusicPanelComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniMusicPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniMusicPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        Activity activity = (Activity) aLambdaS232S0300000_9.l0;
        final Function1 function1 = (Function1) aLambdaS232S0300000_9.l1;
        final JxPublishVideoJumpActivity jxPublishVideoJumpActivity = (JxPublishVideoJumpActivity) aLambdaS232S0300000_9.l2;
        execute.asyncService(activity, "jx_creator_schema", new SimpleServiceLoadCallback() { // from class: X.0GSg
            @Override // com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback, com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                super.onDismiss();
                jxPublishVideoJumpActivity.finish();
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                function1.invoke(service);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        DataConfigDSL dataConfig = (DataConfigDSL) obj;
        Intrinsics.checkNotNullParameter(dataConfig, "$this$dataConfig");
        dataConfig.mvData(new ALambdaS232S0300000_9((C1339020kq9) aLambdaS232S0300000_9.l2, (C1339020kq9) aLambdaS232S0300000_9.l0, (Aweme) aLambdaS232S0300000_9.l1, (HashMap<String, String>) 65));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMusicPanelComponent infiniMusicPanelComponent = new InfiniMusicPanelComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniMusicPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniMusicPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        IninfiMoreSettingComponent ininfiMoreSettingComponent = new IninfiMoreSettingComponent(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        ininfiMoreSettingComponent.afterInit$als_release(jUptimeMillis);
        return ininfiMoreSettingComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniAIStickerGuideComponent infiniAIStickerGuideComponent = new InfiniAIStickerGuideComponent(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniAIStickerGuideComponent.afterInit$als_release(jUptimeMillis);
        return infiniAIStickerGuideComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = new InfiniRedPacketUIComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniRedPacketUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniRedPacketUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniAILivePhotoBottomLoadingPanelComponent infiniAILivePhotoBottomLoadingPanelComponent = new InfiniAILivePhotoBottomLoadingPanelComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniAILivePhotoBottomLoadingPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniAILivePhotoBottomLoadingPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent = new InfiniSmartBeautyUIComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniSmartBeautyUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniSmartBeautyUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMusicPanelComponent infiniMusicPanelComponent = new InfiniMusicPanelComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniMusicPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniMusicPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        IninfiMoreSettingComponent ininfiMoreSettingComponent = new IninfiMoreSettingComponent(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        ininfiMoreSettingComponent.afterInit$als_release(jUptimeMillis);
        return ininfiMoreSettingComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniAIStickerGuideComponent infiniAIStickerGuideComponent = new InfiniAIStickerGuideComponent(it, (AbstractC2274651Dts) aLambdaS232S0300000_9.l1);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniAIStickerGuideComponent.afterInit$als_release(jUptimeMillis);
        return infiniAIStickerGuideComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniSmartBeautyUIComponent infiniSmartBeautyUIComponent = new InfiniSmartBeautyUIComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniSmartBeautyUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniSmartBeautyUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniRedPacketUIComponent infiniRedPacketUIComponent = new InfiniRedPacketUIComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniRedPacketUIComponent.afterInit$als_release(jUptimeMillis);
        return infiniRedPacketUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final Activity activity = (Activity) aLambdaS232S0300000_9.l0;
        final Creation creation = (Creation) aLambdaS232S0300000_9.l2;
        final Function1 function1 = (Function1) aLambdaS232S0300000_9.l1;
        execute.asyncService(activity, "invokeAwemeCameraContainer", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.aweme_camera.AwemeCameraHelper$openAwemeCamera$1$1
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IComposerService iComposerServiceComposerService = service.uiService().composerService();
                final Function1<Bundle, Unit> function12 = function1;
                iComposerServiceComposerService.registerFlowControlCallback(new IFlowResultCallback() { // from class: com.ss.android.ugc.aweme.miniapp_impl.aweme_camera.AwemeCameraHelper$openAwemeCamera$1$1$onLoad$1
                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final String getCallbackTag() {
                        return "AwemeCameraHelper";
                    }

                    @Override // com.ss.android.ugc.aweme.services.composer.IFlowResultCallback
                    public final void onResult(String str, FlowPage flowPage, String actionTag, boolean z, int i, IFlowResult iFlowResult, String mediaSource) {
                        List<String> first;
                        List<String> second;
                        String strJoinToString$default;
                        String str2;
                        String str3;
                        Intrinsics.checkNotNullParameter(flowPage, "flowPage");
                        Intrinsics.checkNotNullParameter(actionTag, "actionTag");
                        Intrinsics.checkNotNullParameter(mediaSource, "mediaSource");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onResult, actionTag: ");
                        sb.append(actionTag);
                        BdpLogger.i("AwemeCameraHelper", StringBuilderCache.release(sb));
                        if (z && flowPage == FlowPage.EDITOR && (iFlowResult instanceof EditorCompileFlowResult)) {
                            EditorCompileFlowResult editorCompileFlowResult = (EditorCompileFlowResult) iFlowResult;
                            Pair<List<String>, List<String>> result = editorCompileFlowResult.getResult();
                            String strJoinToString$default2 = null;
                            if (result != null) {
                                first = result.getFirst();
                            } else {
                                first = null;
                            }
                            Pair<List<String>, List<String>> result2 = editorCompileFlowResult.getResult();
                            if (result2 != null) {
                                second = result2.getSecond();
                            } else {
                                second = null;
                            }
                            Object[] objArr = new Object[1];
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("imgList=");
                            if (first != null) {
                                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(first, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(155), 31, null);
                            } else {
                                strJoinToString$default = null;
                            }
                            sb2.append(strJoinToString$default);
                            objArr[0] = StringBuilderCache.release(sb2);
                            BdpLogger.d("AwemeCameraHelper", objArr);
                            Object[] objArr2 = new Object[1];
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("videoList=");
                            if (second != null) {
                                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(second, null, null, null, 0, null, AFLambdaS362S0000000_9.get$arr$(156), 31, null);
                            }
                            sb3.append(strJoinToString$default2);
                            objArr2[0] = StringBuilderCache.release(sb3);
                            BdpLogger.d("AwemeCameraHelper", objArr2);
                            if (first != null && !first.isEmpty()) {
                                str2 = first.get(0);
                                str3 = "image";
                            } else if (second != null && !second.isEmpty()) {
                                str2 = second.get(0);
                                str3 = UGCMonitor.TYPE_VIDEO;
                            } else {
                                BdpLogger.d("AwemeCameraHelper", "onResult, failed");
                                Function1<Bundle, Unit> function13 = function12;
                                Bundle bundle = new Bundle();
                                bundle.putInt("result", 2);
                                bundle.putInt("code", -1);
                                bundle.putString("msg", "file path is null");
                                function13.invoke(bundle);
                                return;
                            }
                            Function1<Bundle, Unit> function14 = function12;
                            Bundle bundle2 = new Bundle();
                            BdpLogger.d("AwemeCameraHelper", "onResult, success");
                            bundle2.putInt("result", 1);
                            bundle2.putString("filePath", str2);
                            bundle2.putString("mediaType", str3);
                            function14.invoke(bundle2);
                            return;
                        }
                        if (Intrinsics.areEqual(actionTag, "RecordBackFlowControl")) {
                            BdpLogger.d("AwemeCameraHelper", "onResult, cancel");
                            Function1<Bundle, Unit> function15 = function12;
                            Bundle bundle3 = new Bundle();
                            bundle3.putInt("result", 3);
                            function15.invoke(bundle3);
                            return;
                        }
                        if (!z && flowPage == FlowPage.EDITOR && (iFlowResult instanceof EditorCompileFlowResult)) {
                            Function1<Bundle, Unit> function16 = function12;
                            Bundle bundle4 = new Bundle();
                            bundle4.putInt("result", 2);
                            bundle4.putInt("code", i);
                            bundle4.putString("msg", "camera internal error");
                            function16.invoke(bundle4);
                        }
                    }
                });
                IComposerService.DefaultImpls.startCamera$default(iComposerServiceComposerService, activity, new CameraComposer(null, null, null, null, null, null, null, null), CreationDslKt.infiniEditor(AFLambdaS362S0000000_9.get$arr$(157)), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), null, null, CameraPositionConfigMaxFrameSize.DEFAULT, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        InfiniMusicPanelComponent infiniMusicPanelComponent = new InfiniMusicPanelComponent((AbstractC2274651Dts) aLambdaS232S0300000_9.l1, it);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniMusicPanelComponent.afterInit$als_release(jUptimeMillis);
        return infiniMusicPanelComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        InfiniComposerDSL infiniEditor = (InfiniComposerDSL) obj;
        Intrinsics.checkNotNullParameter(infiniEditor, "$this$infiniEditor");
        infiniEditor.effect(new ALambdaS896S0100000_12((PropDetailFeedPanel) aLambdaS232S0300000_9.l2, 670));
        InteractStickerStruct interactStickerStruct = (InteractStickerStruct) aLambdaS232S0300000_9.l1;
        if (interactStickerStruct != null) {
            infiniEditor.globalStickers(new ALambdaS485S0200000_12(interactStickerStruct, (PropDetailFeedPanel) aLambdaS232S0300000_9.l2, 228));
        }
        Music music = (Music) aLambdaS232S0300000_9.l0;
        if (music != null) {
            infiniEditor.music(new ALambdaS896S0100000_12(music, 671));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        LoadPluginScope then = (LoadPluginScope) obj;
        Intrinsics.checkNotNullParameter(then, "$this$then");
        IExternalService iExternalService = (IExternalService) then.getService(IExternalService.class);
        String strLJJII = SchoolDailyButtonBottomView.LJJII(((SchoolDailyButtonBottomView) aLambdaS232S0300000_9.l2).s);
        final Context context = (Context) aLambdaS232S0300000_9.l1;
        final RecordConfig.Builder builder = (RecordConfig.Builder) aLambdaS232S0300000_9.l0;
        iExternalService.asyncService(strLJJII, new SimpleServiceLoadCallback() { // from class: X.0GdP
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                Intrinsics.checkNotNullParameter(service, "service");
                IRecordService iRecordServiceRecordService = service.uiService().recordService();
                Context context2 = context;
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                iRecordServiceRecordService.startRecord(context2, builder.build());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((ShortVideoContext) aLambdaS232S0300000_9.l2).F);
        creativeMobEvent.appendParam("shoot_way", ((ShortVideoContext) aLambdaS232S0300000_9.l2).getEditReportModel().getShootWay());
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS232S0300000_9.l1);
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS232S0300000_9.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Function1 function1 = (Function1) aLambdaS232S0300000_9.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        Tarot tarot = (Tarot) aLambdaS232S0300000_9.l1;
        if (tarot != null) {
            tarot.LIZIZ();
        }
        TarotV2 tarotV2 = (TarotV2) aLambdaS232S0300000_9.l2;
        if (tarotV2 != null) {
            tarotV2.LIZIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        AIGCUgcFusionToolsDataComponent aIGCUgcFusionToolsDataComponent = new AIGCUgcFusionToolsDataComponent(it, ((C0GVO) aLambdaS232S0300000_9.l1).d);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aIGCUgcFusionToolsDataComponent.afterInit$als_release(jUptimeMillis);
        return aIGCUgcFusionToolsDataComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0GU4 c0gu4 = ((C0GVW) aLambdaS232S0300000_9.l1).b;
        C419170GOy c419170GOy = new C419170GOy(c0gu4.a, it, c0gu4);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        c419170GOy.afterInit$als_release(jUptimeMillis);
        return c419170GOy;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        C0GU4 c0gu4 = ((C0GVW) aLambdaS232S0300000_9.l1).b;
        AIProfilePortraitHomepageUIComponent aIProfilePortraitHomepageUIComponent = new AIProfilePortraitHomepageUIComponent(c0gu4.a, it, c0gu4);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        aIProfilePortraitHomepageUIComponent.afterInit$als_release(jUptimeMillis);
        return aIProfilePortraitHomepageUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        C0GK2 stepEndAndReport = (C0GK2) obj;
        Intrinsics.checkNotNullParameter(stepEndAndReport, "$this$stepEndAndReport");
        AIGCPerfMonitorParamProvidersKt.LIZJ(stepEndAndReport);
        stepEndAndReport.param("status", !((Ref.BooleanRef) aLambdaS232S0300000_9.l1).element ? 1 : 0);
        stepEndAndReport.param("pic_cnt", ((Ref.IntRef) aLambdaS232S0300000_9.l0).element);
        stepEndAndReport.param("video_cnt", ((Ref.IntRef) aLambdaS232S0300000_9.l2).element);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        final Creation creation = (Creation) obj;
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            final Function1 function1 = (Function1) aLambdaS232S0300000_9.l2;
            final Activity activity = (Activity) aLambdaS232S0300000_9.l0;
            final Bundle bundle = (Bundle) aLambdaS232S0300000_9.l1;
            iExternalService.asyncService("share_music", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$startMusicStareCompose$1$1$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (creation == null) {
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                    IComposerService iComposerServiceComposerService = iExternalService.composerService();
                    Activity activity2 = activity;
                    EditorComposer infiniEditor = creation.getInfiniEditor();
                    Intrinsics.checkNotNull(infiniEditor);
                    IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, creation.getPublish(), creation.getBizData(), null, null, null, CreationDslKt.callback(new ALambdaS235S0300000_12(creation, (Creation) bundle, (Bundle) function1, (Function1<? super Boolean, Unit>) 72)), null, 272, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        final Creation creation = (Creation) obj;
        final IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
        if (iExternalService != null) {
            final Function1 function1 = (Function1) aLambdaS232S0300000_9.l2;
            final Activity activity = (Activity) aLambdaS232S0300000_9.l0;
            final Bundle bundle = (Bundle) aLambdaS232S0300000_9.l1;
            iExternalService.asyncService("share_music", new SimpleServiceLoadCallback() { // from class: com.ss.android.ugc.aweme.social.StoryServiceImpl$startMusicStareComposeNew$1$1$1
                @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
                public final void onLoad(AsyncAVService service, long j) {
                    Intrinsics.checkNotNullParameter(service, "service");
                    if (creation == null) {
                        function1.invoke(Boolean.FALSE);
                        return;
                    }
                    IComposerService iComposerServiceComposerService = iExternalService.composerService();
                    Activity activity2 = activity;
                    EditorComposer infiniEditor = creation.getInfiniEditor();
                    Intrinsics.checkNotNull(infiniEditor);
                    IComposerService.DefaultImpls.startEditor$default(iComposerServiceComposerService, activity2, infiniEditor, creation.getPublish(), creation.getBizData(), null, null, null, CreationDslKt.callback(new ALambdaS235S0300000_12(bundle, (Bundle) creation, (Creation) function1, (Function1<? super Boolean, Unit>) 77)), null, 272, null);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        return BuildersKt__Builders_commonKt.launch$default((CoroutineScope) aLambdaS232S0300000_9.l0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LynxFontLoader$init$1$loadFont$1$1(execute, (Context) aLambdaS232S0300000_9.l1, (Ref.BooleanRef) aLambdaS232S0300000_9.l2, null), 2, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        NewMvItem newMvItem = (NewMvItem) obj;
        SingleMvDetailFragment singleMvDetailFragment = (SingleMvDetailFragment) aLambdaS232S0300000_9.l2;
        View view = (View) aLambdaS232S0300000_9.l1;
        Intrinsics.checkNotNull(view);
        View view2 = (View) aLambdaS232S0300000_9.l0;
        Intrinsics.checkNotNull(view2);
        Intrinsics.checkNotNull(newMvItem);
        SingleMvDetailFragment singleMvDetailFragment2 = (SingleMvDetailFragment) aLambdaS232S0300000_9.l2;
        new CollectionDelegate(view, view2, newMvItem, singleMvDetailFragment2.x, new ALambdaS534S0200000_9(newMvItem, singleMvDetailFragment2, 40), new ALambdaS534S0200000_9(newMvItem, (SingleMvDetailFragment) aLambdaS232S0300000_9.l2, 41));
        singleMvDetailFragment.getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        SaveRequest save = (SaveRequest) obj;
        Intrinsics.checkNotNullParameter(save, "$this$save");
        save.setNotify(false);
        save.setOnPreSave(new AdvancedEditMusicRestoreHandler$clearDraftMusic$1$1$1((AdvancedEditMusicRestoreHandler) aLambdaS232S0300000_9.l2, (Music) aLambdaS232S0300000_9.l1, (AwemeDraft) aLambdaS232S0300000_9.l0, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        AwemeDraft awemeDraft = (AwemeDraft) obj;
        ((RedPacketRestoreHandler) aLambdaS232S0300000_9.l2).LJ();
        IDraftDataWatcher dataWatcher = ((InterfaceC427000Ghz) aLambdaS232S0300000_9.l0).getDataWatcher();
        Intrinsics.checkNotNull(awemeDraft);
        dataWatcher.notifyDraftUpdate(awemeDraft);
        ((SingleEmitter) aLambdaS232S0300000_9.l1).onSuccess(C429090GlM.LJI);
        C1G59.LIZJ(C0GFS.LIZIZ, "rp22 restore redpacket draft - updateDraft success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String templateID;
        C425060Ger error = (C425060Ger) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        TemplateMob.LJII(1, error.LIZ);
        AigcTemplateAsyncComponent aigcTemplateAsyncComponent = (AigcTemplateAsyncComponent) aLambdaS232S0300000_9.l1;
        NPAIGCRequestInfo nPAIGCRequestInfo = (NPAIGCRequestInfo) aLambdaS232S0300000_9.l0;
        if (nPAIGCRequestInfo == null || (templateID = nPAIGCRequestInfo.getTemplateID()) == null) {
            templateID = "";
        }
        aigcTemplateAsyncComponent.s0(error, templateID, ((AigcTemplateAsyncComponent$createAigcAsyncDelegate$delegate$1) aLambdaS232S0300000_9.l2).LIZJ(), AigcAsyncTemplateEnterType.AI_PROCESS);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        T t2 = ((Ref.ObjectRef) aLambdaS232S0300000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent = new InfiniAICreationCommonLogicComponent(it, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniAICreationCommonLogicComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationCommonLogicComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        T t2 = ((Ref.ObjectRef) aLambdaS232S0300000_9.l0).element;
        Intrinsics.checkNotNull(t2);
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = new UnifyAIGCEditTaskLogicComponent(it, new C418320GLr((EditPageSlideEffectMobModel) t2));
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        unifyAIGCEditTaskLogicComponent.afterInit$als_release(jUptimeMillis);
        return unifyAIGCEditTaskLogicComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String effectId;
        Effect effect;
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) ((Ref.ObjectRef) aLambdaS232S0300000_9.l0).element;
        if (editPageSlideEffectMobModel != null && (effect = editPageSlideEffectMobModel.getEffect()) != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        IMAIGCTransferToAsyncComponent iMAIGCTransferToAsyncComponent = new IMAIGCTransferToAsyncComponent(it, effectId);
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        iMAIGCTransferToAsyncComponent.afterInit$als_release(jUptimeMillis);
        return iMAIGCTransferToAsyncComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        ActivityEventComponent activityEventComponent = new ActivityEventComponent(it);
        ((SCEditRootScene) aLambdaS232S0300000_9.l1).l = activityEventComponent;
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        activityEventComponent.afterInit$als_release(jUptimeMillis);
        return activityEventComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS232S0300000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        InfiniAICreationCommonLogicComponent infiniAICreationCommonLogicComponent = new InfiniAICreationCommonLogicComponent(it, new C418320GLr(editPageSlideEffectMobModel));
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        infiniAICreationCommonLogicComponent.afterInit$als_release(jUptimeMillis);
        return infiniAICreationCommonLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        ObjectContainer it = (ObjectContainer) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jUptimeMillis = SystemClock.uptimeMillis();
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS232S0300000_9.l0;
        Intrinsics.checkNotNull(editPageSlideEffectMobModel);
        UnifyAIGCEditTaskLogicComponent unifyAIGCEditTaskLogicComponent = new UnifyAIGCEditTaskLogicComponent(it, new C418320GLr(editPageSlideEffectMobModel));
        ((AlsComponentBuilder) aLambdaS232S0300000_9.l2).getClass();
        unifyAIGCEditTaskLogicComponent.afterInit$als_release(jUptimeMillis);
        return unifyAIGCEditTaskLogicComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        AwemeDraft it = (AwemeDraft) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((DraftSaveFrom) aLambdaS232S0300000_9.l0) != DraftSaveFrom.AI_CREATION_QUEUE) {
            CreativeStyleToastFactory.LIZJ(C2274291DtI.LJ((InfiniSaveDraftComponent) aLambdaS232S0300000_9.l2), C817760Vvn.LJFF(R.string.__res_0x7f114e45));
        }
        ((InfiniSaveDraftComponent) aLambdaS232S0300000_9.l2).s0((DraftSaveFrom) aLambdaS232S0300000_9.l0);
        ((Function1) aLambdaS232S0300000_9.l1).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        ClipComposer clipComposer = (ClipComposer) aLambdaS232S0300000_9.l2;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS232S0300000_9.l1;
        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
        RenderBuz renderBuz = RenderBuz.AIGC;
        updateClipList.LIZLLL(null, clipComposer, interfaceC741680SwN, packFrom, C761230Tmo.LIZ(renderBuz, RenderOp.REPLACE_TRACK), false);
        updateClipList.LIZIZ((PackComposer) aLambdaS232S0300000_9.l0, 1, (InterfaceC741680SwN) aLambdaS232S0300000_9.l1, new RenderChangeFrom(renderBuz, RenderOp.ADD));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        ClipComposer clipComposer = (ClipComposer) aLambdaS232S0300000_9.l2;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) aLambdaS232S0300000_9.l1;
        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_SYNC_UPDATE;
        RenderBuz renderBuz = RenderBuz.AIGC;
        updateClipList.LIZLLL(null, clipComposer, interfaceC741680SwN, packFrom, C761230Tmo.LIZ(renderBuz, RenderOp.REPLACE_TRACK), false);
        updateClipList.LIZIZ((PackComposer) aLambdaS232S0300000_9.l0, 1, (InterfaceC741680SwN) aLambdaS232S0300000_9.l1, new RenderChangeFrom(renderBuz, RenderOp.ADD));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        updateClipList.LIZLLL(null, (ClipComposer) aLambdaS232S0300000_9.l0, (InterfaceC741680SwN) aLambdaS232S0300000_9.l1, (InfiniWindowsPreviewApi.PackFrom) aLambdaS232S0300000_9.l2, C761230Tmo.LIZ(RenderBuz.NATIVE_TEXT_TEMPLATE_CHANGE, RenderOp.REPLACE_TRACK), false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        C0GOG.LIZ(creativeMobEvent, (ShortVideoContext) aLambdaS232S0300000_9.l2, (Effect) aLambdaS232S0300000_9.l0);
        creativeMobEvent.appendParam("group_id", ((ShortVideoContext) aLambdaS232S0300000_9.l2).getEditReportModel().getLastItemId());
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        C425370GfM.LIZ(creativeMobEvent, CreativeBizCoreMobEventName.ENTER_AI_CREATE_QUEUE, ((ShortVideoContext) aLambdaS232S0300000_9.l2).getEditReportModel().getCreativeRecommendmobModel());
        Map map = (Map) aLambdaS232S0300000_9.l1;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                creativeMobEvent.appendParam((String) entry.getKey(), entry.getValue());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        PublishComposer publish;
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setBizData(CreationDslKt.bizData(new ALambdaS232S0300000_9((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2, (PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l0, (Map<String, String>) creation, (Creation) 11)));
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS893S0100000_9((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2, 259)));
        creation.setAlbum(CreationDslKt.album(new ALambdaS893S0100000_9((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2, 260)));
        Creation creation2 = (Creation) aLambdaS232S0300000_9.l1;
        if (creation2 != null) {
            publish = creation2.getPublish();
        } else {
            publish = null;
        }
        creation.setPublish(publish);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            PandaLog.LIZIZ("OrderCenter", "has no business in side bar, return");
        } else {
            ((OrderCenterComponent) aLambdaS232S0300000_9.l2).k = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C0GB3 c0gb3 = new C0GB3();
            c0gb3.LIZIZ.LIZIZ(((OrderType) aLambdaS232S0300000_9.l1).getValue());
            PandaNetworkKt.LIZ(c0gb3, PandaNetApi.OrderCenter, new ALambdaS9S0300100_9(jCurrentTimeMillis, (long) aLambdaS232S0300000_9.l2, (OrderCenterComponent) aLambdaS232S0300000_9.l1, (OrderType) aLambdaS232S0300000_9.l0, (Map<String, String>) 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String str;
        String strLIZ;
        String aid;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        NewFaceStickerBean effect = ((TmpMaterialDetail) aLambdaS232S0300000_9.l2).getEffect();
        String name = null;
        if (effect != null) {
            str = effect.id;
        } else {
            str = null;
        }
        creativeMobEvent.appendParam("prop_id", str);
        creativeMobEvent.appendParam("prop_req_id", ((TmpMaterialDetail) aLambdaS232S0300000_9.l2).getLogid());
        creativeMobEvent.appendParam("prop_selected_from", "inspiration_tab");
        NewFaceStickerBean effect2 = ((TmpMaterialDetail) aLambdaS232S0300000_9.l2).getEffect();
        if (effect2 != null) {
            strLIZ = C424330Gdg.LIZ(effect2);
        } else {
            strLIZ = null;
        }
        creativeMobEvent.appendParam("aigc_type", strLIZ);
        Aweme aweme = (Aweme) aLambdaS232S0300000_9.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        creativeMobEvent.appendParam("item_id", aid);
        ICategory iCategory = (ICategory) aLambdaS232S0300000_9.l1;
        if (iCategory != null) {
            name = iCategory.getName();
        }
        creativeMobEvent.appendParam("tab_name", name);
        creativeMobEvent.appendParam("enter_from", "inspiration_tab");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setAlbum(CreationDslKt.album(new ALambdaS232S0300000_9((RecordServiceEnterAlbumAction) aLambdaS232S0300000_9.l2, (Ref.IntRef) aLambdaS232S0300000_9.l0, (AvAlbumConfig) aLambdaS232S0300000_9.l1, 45)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS893S0100000_9((RecordServiceEnterAlbumAction) aLambdaS232S0300000_9.l2, 554)));
        creation.setFeatureConfig(CreationDslKt.featureConfig(new ALambdaS922S0100000_38((RecordServiceEnterAlbumAction) aLambdaS232S0300000_9.l2, 877)));
        creation.setCallback(CreationDslKt.callback(new ALambdaS937S0100000_53((RecordServiceEnterAlbumAction) aLambdaS232S0300000_9.l2, 110)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (bitmap != null && bitmap.getWidth() > 0 && bitmap.getHeight() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(((ReeditVideoDownloadImpl) aLambdaS232S0300000_9.l2).LIZJ));
            sb.append("reedit_cover_");
            sb.append(System.currentTimeMillis());
            sb.append(".png");
            String strRelease = StringBuilderCache.release(sb);
            C540660L2f.LJII(80, Bitmap.CompressFormat.PNG, bitmap, C1898770zOy.LIZ(strRelease, false));
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((CreationData) aLambdaS232S0300000_9.l0).getEditorData().getPackData());
            if (infiniPackData != null) {
                infiniPackData.setCoverUrl(strRelease);
            }
            ((Function0) aLambdaS232S0300000_9.l1).invoke();
        } else {
            ((Function0) aLambdaS232S0300000_9.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Long lValueOf;
        String aid;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        TemplateResponseItem template = ((TmpMaterialDetail) aLambdaS232S0300000_9.l2).getTemplate();
        String name = null;
        if (template != null) {
            lValueOf = Long.valueOf(template.getId());
        } else {
            lValueOf = null;
        }
        creativeMobEvent.appendParam("template_id", lValueOf);
        Aweme aweme = (Aweme) aLambdaS232S0300000_9.l0;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        creativeMobEvent.appendParam("item_id", aid);
        ICategory iCategory = (ICategory) aLambdaS232S0300000_9.l1;
        if (iCategory != null) {
            name = iCategory.getName();
        }
        creativeMobEvent.appendParam("tab_name", name);
        creativeMobEvent.appendParam("enter_from", "inspiration_tab");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Effect effect = (Effect) obj;
        if (effect == null) {
            Continuation continuation = (Continuation) aLambdaS232S0300000_9.l0;
            Unit unit = Unit.INSTANCE;
            Result.m1866constructorimpl(unit);
            continuation.resumeWith(unit);
        } else {
            final C0G9A c0g9a = (C0G9A) aLambdaS232S0300000_9.l2;
            c0g9a.LIZ = effect;
            final C0GU1 effectPlatform = (C0GU1) aLambdaS232S0300000_9.l1;
            final ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9((Continuation) aLambdaS232S0300000_9.l0, (Continuation<? super String>) 246);
            Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
            if (TextUtils.isEmpty(c0g9a.LJI.getAnimIdentifer())) {
                aLambdaS840S0100000_9.invoke();
            } else {
                String animIdentifer = c0g9a.LJI.getAnimIdentifer();
                Intrinsics.checkNotNull(animIdentifer);
                effectPlatform.LJIIJJI(animIdentifer, null, new IFetchEffectListener() { // from class: X.0G99
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onStart(Effect effect2) {
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(Effect effect2) {
                        Effect effect3 = effect2;
                        if (effect3 == null) {
                            aLambdaS840S0100000_9.invoke();
                        } else {
                            SourceUtils.LIZ(effectPlatform, effect3, new ALambdaS482S0200000_9(c0g9a, (C0G9A) aLambdaS840S0100000_9, (Function0<Unit>) 131));
                        }
                    }

                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                    public final void onFail(Effect effect2, ExceptionResult e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        aLambdaS840S0100000_9.invoke();
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam((Map<? extends String, ? extends String>) aLambdaS232S0300000_9.l1);
        creativeMobEvent.appendParam("enter_from", ((EffectMonitorServiceResolver) aLambdaS232S0300000_9.l2).a.getEditReportModel().getEnterFrom());
        creativeMobEvent.appendParam("shoot_way", ((EffectMonitorServiceResolver) aLambdaS232S0300000_9.l2).a.getEditReportModel().getShootWay());
        creativeMobEvent.appendParam("creation_id", ((EffectMonitorServiceResolver) aLambdaS232S0300000_9.l2).a.F);
        Effect effect = (Effect) aLambdaS232S0300000_9.l0;
        if (effect == null || (effectId = effect.getEffectId()) == null) {
            effectId = "";
        }
        creativeMobEvent.appendParam("prop_id", effectId);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String strMvTypeStr;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", ((MvDetailItemFragment) aLambdaS232S0300000_9.l2).g);
        creativeMobEvent.appendParam("mv_name", ((NewMvItem) aLambdaS232S0300000_9.l0).getTemplateName());
        creativeMobEvent.appendParam("mv_id", ((NewMvItem) aLambdaS232S0300000_9.l0).getId());
        NewMvItem value = ((DetailViewModel) aLambdaS232S0300000_9.l1).Yk1().getValue();
        if (value != null) {
            strMvTypeStr = value.mvTypeStr();
        } else {
            strMvTypeStr = null;
        }
        creativeMobEvent.appendParam("mv_type", strMvTypeStr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String effectId;
        String nleString;
        Effect effect;
        String strLJIIJ;
        Effect effect2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS232S0300000_9.l0).LIZIZ());
        creativeMobEvent.appendParam("shoot_way", ((AwemeDraft) aLambdaS232S0300000_9.l0).LJLZ());
        creativeMobEvent.appendParam("enter_from", "save_checker");
        EditPageSlideEffectMobModel editPageSlideEffectMobModel = (EditPageSlideEffectMobModel) aLambdaS232S0300000_9.l1;
        String str = "unknown";
        if (editPageSlideEffectMobModel == null || (effect2 = editPageSlideEffectMobModel.getEffect()) == null || (effectId = effect2.getEffectId()) == null) {
            effectId = "unknown";
        }
        creativeMobEvent.appendParam("effect_id", effectId);
        EditPageSlideEffectMobModel editPageSlideEffectMobModel2 = (EditPageSlideEffectMobModel) aLambdaS232S0300000_9.l1;
        if (editPageSlideEffectMobModel2 != null && (effect = editPageSlideEffectMobModel2.getEffect()) != null && (strLJIIJ = C418540GMn.LJIIJ(effect)) != null) {
            str = strLJIIJ;
        }
        creativeMobEvent.appendParam("aigc_type", str);
        InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniProjectData) aLambdaS232S0300000_9.l2).getPackData());
        if (infiniPackData != null) {
            nleString = infiniPackData.getNleString();
        } else {
            nleString = null;
        }
        creativeMobEvent.appendParam("nle_string", nleString);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        List<C426470Gh8> list = (List) obj;
        C426320Ggt<VideoPublishEditModel> c426320Ggt = (C426320Ggt) aLambdaS232S0300000_9.l1;
        if (c426320Ggt != null) {
            SaveDraftTask saveDraftTask = (SaveDraftTask) aLambdaS232S0300000_9.l2;
            Function1 function1 = (Function1) aLambdaS232S0300000_9.l0;
            HashMap map = new HashMap();
            Intrinsics.checkNotNull(list);
            for (C426470Gh8 c426470Gh8 : list) {
                ((InterfaceC426440Gh5) c426470Gh8.LIZ).LIZ(c426320Ggt);
                T t2 = c426470Gh8.LIZ;
                if (t2 instanceof AbstractC427230GiM) {
                    map.putAll(((AbstractC427230GiM) t2).LIZIZ);
                } else if (t2 instanceof MultiVideoSaveHandler) {
                    map.putAll(((MultiVideoSaveHandler) t2).LIZ);
                } else if (t2 instanceof CutSaveHandler) {
                    map.putAll(((CutSaveHandler) t2).LIZ);
                } else if (t2 instanceof C429860Gmb) {
                    map.putAll(((C429860Gmb) t2).LIZ);
                }
            }
            C715310Ruw.LJ("", new ALambdaS137S0400000_18(saveDraftTask, (SaveDraftTask) c426320Ggt, (C426320Ggt<VideoPublishEditModel>) map, (HashMap<String, String>) function1, (Function1<? super String, Unit>) 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String effectId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((AwemeDraft) aLambdaS232S0300000_9.l1).LJJIII());
        Effect effect = ((EditPageSlideEffectMobModel) aLambdaS232S0300000_9.l2).getEffect();
        String strLJIIJ = null;
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        creativeMobEvent.appendParam("prop_list", effectId);
        Set<String> set = DraftBoxMob.LIZ;
        creativeMobEvent.appendParam("status", DraftBoxMob.LIZ(Integer.valueOf(((AICreationQueueInfo) aLambdaS232S0300000_9.l0).getStatus())));
        Effect effect2 = ((EditPageSlideEffectMobModel) aLambdaS232S0300000_9.l2).getEffect();
        if (effect2 != null) {
            strLJIIJ = C418540GMn.LJIIJ(effect2);
        }
        creativeMobEvent.appendParam("aigc_type", strLJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isEmpty()) {
            ((Ref.BooleanRef) aLambdaS232S0300000_9.l2).element = false;
            ((CountDownLatch) aLambdaS232S0300000_9.l0).countDown();
        } else if (((C0GF1) it.get(0)).LIZLLL) {
            ((Ref.BooleanRef) aLambdaS232S0300000_9.l2).element = true;
            ((CountDownLatch) aLambdaS232S0300000_9.l0).countDown();
        } else {
            ((Ref.BooleanRef) aLambdaS232S0300000_9.l2).element = false;
            Function2 function2 = (Function2) aLambdaS232S0300000_9.l1;
            if (function2 != null) {
                function2.invoke("未检测到人脸，暂无法生成AI效果", Boolean.TRUE);
            }
            ((CountDownLatch) aLambdaS232S0300000_9.l0).countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        C368201Oj c368201Oj = (C368201Oj) obj;
        if (c368201Oj.LIZ() != 0) {
            Function1 function1 = (Function1) aLambdaS232S0300000_9.l1;
            if (function1 != null) {
                function1.invoke(new Throwable(String.valueOf(c368201Oj.LIZIZ())));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancel album: ");
            sb.append((String) ((List) aLambdaS232S0300000_9.l0).get(0));
            sb.append(" fail! msg: ");
            sb.append(c368201Oj.LIZIZ());
            C1387700m6f.LJ(StringBuilderCache.release(sb));
        } else {
            Function0 function0 = (Function0) aLambdaS232S0300000_9.l2;
            if (function0 != null) {
                function0.invoke();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancel album: ");
            sb2.append((String) ((List) aLambdaS232S0300000_9.l0).get(0));
            sb2.append(" success!");
            C1387700m6f.LIZ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        C368301Ok c368301Ok = (C368301Ok) obj;
        if (c368301Ok.LIZ() != 0) {
            Function1 function1 = (Function1) aLambdaS232S0300000_9.l1;
            if (function1 != null) {
                function1.invoke(new Throwable(String.valueOf(c368301Ok.LIZIZ())));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report albums fail! msg: ");
            sb.append(c368301Ok.LIZIZ());
            C1387700m6f.LJ(StringBuilderCache.release(sb));
        } else {
            Function0 function0 = (Function0) aLambdaS232S0300000_9.l2;
            if (function0 != null) {
                function0.invoke();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("report ");
            sb2.append((List) aLambdaS232S0300000_9.l0);
            sb2.append(" success");
            C1387700m6f.LIZ(StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ = ((HistoryUnifyAIGCEditUpdateHelper) aLambdaS232S0300000_9.l2).LIZIZ();
        if (infiniWindowsPreviewApiLIZIZ != null) {
            infiniWindowsPreviewApiLIZIZ.rV("aigcClientRender", false);
        }
        updatePackList.LIZLLL(CollectionsKt___CollectionsKt.toList((List) aLambdaS232S0300000_9.l1));
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZIZ2 = ((HistoryUnifyAIGCEditUpdateHelper) aLambdaS232S0300000_9.l2).LIZIZ();
        if (infiniWindowsPreviewApiLIZIZ2 != null) {
            infiniWindowsPreviewApiLIZIZ2.rV("aigcClientRender", true);
        }
        InterfaceC741680SwN interfaceC741680SwN = ((InterfaceC756950Tfu) aLambdaS232S0300000_9.l0).LJJIJLIJ().get(0);
        Intrinsics.checkNotNull(interfaceC741680SwN);
        return interfaceC741680SwN;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        int size;
        AigcMediaEnum aigcMediaEnum;
        AigcProcessResponse response;
        Map<String, List<AigcResource>> resourceMapImpl;
        List<AigcResource> list;
        AigcProcessResponse response2;
        Map<String, List<AigcResource>> resourceMapImpl2;
        List<AigcResource> list2;
        AIGCMobParams setAIGCMobParams = (AIGCMobParams) obj;
        Intrinsics.checkNotNullParameter(setAIGCMobParams, "$this$setAIGCMobParams");
        AIGCBusinessMobParams businessMobParams = setAIGCMobParams.getBusinessMobParams();
        LocalAigcProcessResponse localAigcProcessResponse = (LocalAigcProcessResponse) aLambdaS232S0300000_9.l1;
        UnifyAIGCEditEffectComponent unifyAIGCEditEffectComponent = (UnifyAIGCEditEffectComponent) aLambdaS232S0300000_9.l2;
        List list3 = (List) aLambdaS232S0300000_9.l0;
        int size2 = 0;
        if (localAigcProcessResponse != null && (response2 = localAigcProcessResponse.getResponse()) != null && (resourceMapImpl2 = response2.getResourceMapImpl()) != null && (list2 = resourceMapImpl2.get(AIGCResourceMapKey.IMAGES.getValue())) != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        businessMobParams.setPicCnt(size);
        if (localAigcProcessResponse != null && (response = localAigcProcessResponse.getResponse()) != null && (resourceMapImpl = response.getResourceMapImpl()) != null && (list = resourceMapImpl.get(AIGCResourceMapKey.VIDEOS.getValue())) != null) {
            size2 = list.size();
        }
        businessMobParams.setVideoCnt(size2);
        unifyAIGCEditEffectComponent.getClass();
        if (Intrinsics.areEqual(UnifyAIGCEditEffectComponent.z0(list3), "image")) {
            aigcMediaEnum = AigcMediaEnum.Image;
        } else {
            aigcMediaEnum = AigcMediaEnum.Video;
        }
        businessMobParams.setAigcMediaEnum(aigcMediaEnum);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        InterfaceC428940Gl7 updateClipList = (InterfaceC428940Gl7) obj;
        Intrinsics.checkNotNullParameter(updateClipList, "$this$updateClipList");
        ClipComposer clipComposer = (ClipComposer) aLambdaS232S0300000_9.l1;
        InterfaceC741680SwN interfaceC741680SwNR5 = ((InfiniSlideAigcUgcFusionComponent) aLambdaS232S0300000_9.l2).F0().r5();
        InfiniWindowsPreviewApi.PackFrom packFrom = InfiniWindowsPreviewApi.PackFrom.AIGC_TEMPLATE_UPDATE_CLIP;
        RenderBuz renderBuz = RenderBuz.AIGC;
        updateClipList.LIZLLL(null, clipComposer, interfaceC741680SwNR5, packFrom, C761230Tmo.LIZ(renderBuz, RenderOp.REPLACE_TRACK), false);
        updateClipList.LIZIZ((PackComposer) aLambdaS232S0300000_9.l0, 1, ((InfiniSlideAigcUgcFusionComponent) aLambdaS232S0300000_9.l2).F0().r5(), new RenderChangeFrom(renderBuz, RenderOp.ADD));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.isEmpty()) {
            ((Ref.BooleanRef) aLambdaS232S0300000_9.l2).element = false;
            ((CountDownLatch) aLambdaS232S0300000_9.l0).countDown();
        } else if (((C0GF1) it.get(0)).LIZLLL) {
            ((Ref.BooleanRef) aLambdaS232S0300000_9.l2).element = true;
            ((CountDownLatch) aLambdaS232S0300000_9.l0).countDown();
        } else {
            ((Ref.BooleanRef) aLambdaS232S0300000_9.l2).element = false;
            Function2 function2 = (Function2) aLambdaS232S0300000_9.l1;
            if (function2 != null) {
                function2.invoke("未检测到人脸，暂无法生成AI效果", Boolean.TRUE);
            }
            ((CountDownLatch) aLambdaS232S0300000_9.l0).countDown();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String draftDirFilePath;
        AigcLivePhotoInfo setAIGCLivePhotoInfo = (AigcLivePhotoInfo) obj;
        Intrinsics.checkNotNullParameter(setAIGCLivePhotoInfo, "$this$setAIGCLivePhotoInfo");
        InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) ((InterfaceC741680SwN) aLambdaS232S0300000_9.l1).getData().getOriginDataList());
        if (infiniClipOriginalData != null) {
            draftDirFilePath = infiniClipOriginalData.getDraftDirFilePath();
        } else {
            draftDirFilePath = null;
        }
        setAIGCLivePhotoInfo.setOriginalImage(draftDirFilePath);
        setAIGCLivePhotoInfo.setTaskStatus(1);
        String taskIdImpl = ((AigcProcessResponse) aLambdaS232S0300000_9.l0).getTaskIdImpl();
        Intrinsics.checkNotNull(taskIdImpl);
        setAIGCLivePhotoInfo.setTaskId(taskIdImpl);
        setAIGCLivePhotoInfo.setTaskProgress(0);
        setAIGCLivePhotoInfo.setAigcRequestingUseErase(CreationReviewerExtKt.LJLLI(((InfiniAILivePhotoComponent) aLambdaS232S0300000_9.l2).getCreationData()));
        setAIGCLivePhotoInfo.setAigcRequestingUseExpand(CreationReviewerExtKt.LJLLILLLL(((InfiniAILivePhotoComponent) aLambdaS232S0300000_9.l2).getCreationData()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setEnterFrom(((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2).LIZIZ.getContextModel().getEnterFrom());
        bizData.setShootWay(((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2).LIZIZ.getContextModel().getShootWay());
        bizData.setShootPreviousPage(((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2).LIZIZ.getContextModel().getAlbumPrevPage());
        String creationId = ((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2).LIZIZ.getContextModel().getCreationId();
        if (creationId == null) {
            creationId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
        }
        bizData.setCreationId(creationId);
        bizData.activity(new ALambdaS893S0100000_9((PixelPlasticEnterAlbumAction) aLambdaS232S0300000_9.l2, 258));
        bizData.setCoreTrackParams((Map) aLambdaS232S0300000_9.l0);
        ((Creation) aLambdaS232S0300000_9.l1).setStartPage(CreationDslKt.startPage(AFLambdaS365S0000000_12.get$arr$(551)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.ss.android.ugc.aweme.feed.model.FeedItemList] */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String string;
        FeedShareAwemeDetailsResp feedShareAwemeDetailsResp = (FeedShareAwemeDetailsResp) obj;
        List<Aweme> items = feedShareAwemeDetailsResp.getItems();
        if (items != null && !items.isEmpty()) {
            List<Aweme> items2 = feedShareAwemeDetailsResp.getItems();
            if (items2 != null) {
                Long l = (Long) aLambdaS232S0300000_9.l0;
                Aweme aweme = null;
                for (Aweme aweme2 : items2) {
                    String aid = aweme2.getAid();
                    if (l != null) {
                        string = l.toString();
                    } else {
                        string = null;
                    }
                    if (Intrinsics.areEqual(aid, string)) {
                        aweme = aweme2;
                    }
                }
                if (aweme != null) {
                    FlsAwemeModel flsAwemeModel = (FlsAwemeModel) aLambdaS232S0300000_9.l2;
                    aweme.setRequestId("");
                    ?? feedItemList = new FeedItemList();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(aweme);
                    feedItemList.setItems(arrayList);
                    flsAwemeModel.mData = feedItemList;
                    List<InterfaceC410620Fwf> list = flsAwemeModel.mNotifyListeners;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC410620Fwf) it.next()).onSuccess();
                        }
                    }
                }
            }
            Function0 function0 = (Function0) aLambdaS232S0300000_9.l1;
            if (function0 != null) {
                function0.invoke();
            }
        } else {
            Function0 function02 = (Function0) aLambdaS232S0300000_9.l1;
            if (function02 != null) {
                function02.invoke();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        AigcMediaEnum aigcMediaEnum;
        CreateObjectStatus createObjectStatus;
        InterfaceC419650GQu interfaceC419650GQu;
        boolean z;
        EditorHelperStatus editorHelperStatus;
        AIGCUgcFusionToolsData.ContentType createObjectType;
        AIGCUgcFusionToolsData aIGCUgcFusionToolsData;
        List<AigcRefImageResource> refImageResources;
        C419500GQf setState = (C419500GQf) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        AigcRefImageResource aigcRefImageResource = setState.LIZJ;
        Unit unit = null;
        if (aigcRefImageResource == null) {
            AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData = (AIGCUgcFusionToolsPagePresetData) aLambdaS232S0300000_9.l1;
            if (aIGCUgcFusionToolsPagePresetData != null && (aIGCUgcFusionToolsData = aIGCUgcFusionToolsPagePresetData.LJIIIIZZ) != null && (refImageResources = aIGCUgcFusionToolsData.getRefImageResources()) != null) {
                aigcRefImageResource = (AigcRefImageResource) CollectionsKt___CollectionsKt.firstOrNull((List) refImageResources);
            } else {
                aigcRefImageResource = null;
            }
        }
        AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData2 = (AIGCUgcFusionToolsPagePresetData) aLambdaS232S0300000_9.l1;
        if (aIGCUgcFusionToolsPagePresetData2 == null || (aigcMediaEnum = aIGCUgcFusionToolsPagePresetData2.LJII) == null) {
            aigcMediaEnum = AigcMediaEnum.Image;
        }
        AIGCUgcFusionToolsPagePresetData.DataType dataType = aIGCUgcFusionToolsPagePresetData2.LIZ;
        AIGCUgcFusionToolsPagePresetData.DataType dataType2 = AIGCUgcFusionToolsPagePresetData.DataType.SHOOT_SAME;
        if (dataType == dataType2) {
            AIGCUgcFusionToolsData aIGCUgcFusionToolsData2 = aIGCUgcFusionToolsPagePresetData2.LJIIIIZZ;
            if (aIGCUgcFusionToolsData2 != null) {
                createObjectType = aIGCUgcFusionToolsData2.getCreateObjectType();
            } else {
                createObjectType = null;
            }
            if (createObjectType == AIGCUgcFusionToolsData.ContentType.Portrait) {
                createObjectStatus = CreateObjectStatus.ONLY_PORTRAIT;
            } else {
                createObjectStatus = CreateObjectStatus.ONLY_ALBUM;
            }
        } else {
            createObjectStatus = CreateObjectStatus.NORMAL;
        }
        AIGCUgcFusionToolsPagePresetData aIGCUgcFusionToolsPagePresetData3 = (AIGCUgcFusionToolsPagePresetData) aLambdaS232S0300000_9.l1;
        if (aIGCUgcFusionToolsPagePresetData3 != null) {
            interfaceC419650GQu = aIGCUgcFusionToolsPagePresetData3.LJI;
        } else {
            interfaceC419650GQu = null;
        }
        if (interfaceC419650GQu == null) {
            z = true;
        } else {
            z = false;
        }
        if (((InterfaceC419650GQu) aLambdaS232S0300000_9.l0) != null && ((C419590GQo) aLambdaS232S0300000_9.l2).LIZIZ.length() != 0) {
            editorHelperStatus = EditorHelperStatus.OPT;
        } else {
            editorHelperStatus = EditorHelperStatus.GENERATE;
        }
        if (((AIGCUgcFusionToolsPagePresetData) aLambdaS232S0300000_9.l1).LIZ == dataType2) {
            unit = Unit.INSTANCE;
        }
        return C419500GQf.LIZ(setState, (InterfaceC419650GQu) aLambdaS232S0300000_9.l0, (C419590GQo) aLambdaS232S0300000_9.l2, aigcRefImageResource, aigcMediaEnum, createObjectStatus, editorHelperStatus, null, null, z, false, null, unit, null, false, 14016);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$40(kotlin.jvm.internal.ALambdaS232S0300000_9 r13, java.lang.Object r14) {
        /*
            java.lang.String r14 = (java.lang.String) r14
            java.lang.String r0 = "resourceJson"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()
            java.lang.Class<com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource> r0 = com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource.class
            java.lang.Object r3 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r14, r0)
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource r3 = (com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource) r3
            java.lang.Object r0 = r13.l2
            X.0GHV r0 = (X.C0GHV) r0
            java.util.List<com.ss.android.ugc.aweme.base.model.UrlModel> r0 = r0.LIZ
            r5 = 0
            if (r0 == 0) goto L81
            java.util.Iterator r4 = r0.iterator()
        L20:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r2 = r4.next()
            r0 = r2
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = (com.ss.android.ugc.aweme.base.model.UrlModel) r0
            if (r0 == 0) goto L7f
            java.lang.String r1 = r0.getUri()
        L33:
            java.lang.String r0 = r3.getUriImpl()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L20
            r5 = r2
        L3e:
            com.ss.android.ugc.aweme.base.model.UrlModel r5 = (com.ss.android.ugc.aweme.base.model.UrlModel) r5
            if (r5 == 0) goto L81
            com.ss.android.ugc.aweme.share.command.UrlStruct r9 = new com.ss.android.ugc.aweme.share.command.UrlStruct
            java.lang.String r1 = r5.getUri()
            java.util.List r0 = r5.getUrlList()
            r9.<init>(r1, r0)
        L4f:
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource r2 = new com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource
            com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource$Type r1 = com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource.Type.Remote
            r0 = 0
            com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource r4 = new com.ss.android.ugc.aweme.aigc.model.AigcRemoteRefImageResource
            r5 = 1
            java.lang.Integer r6 = r3.getMediaTypeImpl()
            java.lang.Integer r7 = r3.getMaterialTypeImpl()
            java.lang.String r8 = r3.getUriImpl()
            java.lang.String r10 = r3.getBinaryDataImpl()
            java.lang.String r11 = r3.getExtraImpl()
            java.lang.Object r12 = r13.l0
            java.util.List r12 = (java.util.List) r12
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            r2.<init>(r1, r0, r4)
            java.lang.Object r0 = r13.l1
            java.util.List r0 = (java.util.List) r0
            r0.add(r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L7f:
            r1 = r5
            goto L33
        L81:
            com.ss.android.ugc.aweme.share.command.UrlStruct r9 = r3.getUrlImpl()
            goto L4f
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS232S0300000_9.invoke$40(kotlin.jvm.internal.ALambdaS232S0300000_9, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        BizData bizData;
        BizData bizData2;
        Map<String, String> coreTrackParams;
        BizDataDsl bizData3 = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData3, "$this$bizData");
        Creation creation = ((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIIZILJ;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        bizData3.copyFrom(bizData);
        bizData3.setCreationId(((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJFF);
        if (C417890GKa.LIZ(((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIJJLI)) {
            bizData3.setCreationId(C500380Jd3.LIZ());
        }
        bizData3.setShootWay(((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJII);
        bizData3.setEnterFrom(((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJI);
        bizData3.setShootEnterFrom(((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIIIIZZ);
        bizData3.setAiCreationModel((AICreationModel) aLambdaS232S0300000_9.l0);
        bizData3.setShootPreviousPage(((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIIIZ);
        bizData3.setPlusIconType(((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIIJ);
        bizData3.setActivity(bizData3.activity(new ALambdaS893S0100000_9((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2, 493)));
        Map<String, String> map = ((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIILLIIL;
        if (map != null) {
            bizData3.getCoreTrackParams().putAll(map);
        }
        Creation creation2 = ((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIIZILJ;
        if (creation2 != null && (bizData2 = creation2.getBizData()) != null && (coreTrackParams = bizData2.getCoreTrackParams()) != null) {
            bizData3.getCoreTrackParams().putAll(coreTrackParams);
        }
        Effect effect = ((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2).LJIJJLI;
        if (effect != null) {
            bizData3.getCoreTrackParams().put("effect_provider", String.valueOf(effect.getProvider()));
        }
        ((Creation) aLambdaS232S0300000_9.l1).setCallback(CreationDslKt.callback(new ALambdaS485S0200000_12((AIGCEffectAlbumJumper) aLambdaS232S0300000_9.l2, (AICreationModel) aLambdaS232S0300000_9.l0, 279)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) throws IllegalAccessException, IllegalArgumentException {
        BizData bizData;
        BizData bizData2;
        Map<String, String> coreTrackParams;
        BizDataDsl bizData3 = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData3, "$this$bizData");
        Creation creation = ((C422010GZw) aLambdaS232S0300000_9.l2).LIZLLL;
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        bizData3.copyFrom(bizData);
        bizData3.setCreationId(((C422010GZw) aLambdaS232S0300000_9.l2).LJFF);
        if (C417890GKa.LIZ(((C422010GZw) aLambdaS232S0300000_9.l2).LJIJJ)) {
            bizData3.setCreationId(C500380Jd3.LIZ());
        }
        bizData3.setShootWay(((C422010GZw) aLambdaS232S0300000_9.l2).LJII);
        C422010GZw c422010GZw = (C422010GZw) aLambdaS232S0300000_9.l2;
        String str = c422010GZw.LIZ.LJI;
        if (str == null) {
            str = c422010GZw.LJI;
        }
        bizData3.setEnterFrom(str);
        bizData3.setShootEnterFrom(((C422010GZw) aLambdaS232S0300000_9.l2).LJIIIIZZ);
        bizData3.setAiCreationModel((AICreationModel) aLambdaS232S0300000_9.l0);
        bizData3.setShootPreviousPage(((C422010GZw) aLambdaS232S0300000_9.l2).LJIIIZ);
        bizData3.setPlusIconType(((C422010GZw) aLambdaS232S0300000_9.l2).LJIIJ);
        bizData3.setActivity(bizData3.activity(new ALambdaS893S0100000_9((C422010GZw) aLambdaS232S0300000_9.l2, BuildConfig.VERSION_CODE)));
        Map<String, String> map = ((C422010GZw) aLambdaS232S0300000_9.l2).LJIILLIIL;
        if (map != null) {
            bizData3.getCoreTrackParams().putAll(map);
        }
        Creation creation2 = ((C422010GZw) aLambdaS232S0300000_9.l2).LIZLLL;
        if (creation2 != null && (bizData2 = creation2.getBizData()) != null && (coreTrackParams = bizData2.getCoreTrackParams()) != null) {
            bizData3.getCoreTrackParams().putAll(coreTrackParams);
        }
        Effect effect = ((C422010GZw) aLambdaS232S0300000_9.l2).LJIJJ;
        if (effect != null) {
            bizData3.getCoreTrackParams().put("effect_provider", String.valueOf(effect.getProvider()));
        }
        ((Creation) aLambdaS232S0300000_9.l1).setCallback(CreationDslKt.callback(new ALambdaS485S0200000_12((C422010GZw) aLambdaS232S0300000_9.l2, (AICreationModel) aLambdaS232S0300000_9.l0, 281)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(14);
        album.setCustomFlag(Integer.valueOf(((Ref.IntRef) aLambdaS232S0300000_9.l1).element));
        album.setColumnCount(3);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_NUMBER);
        album.setHintText(((Context) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f1138f5));
        int i = ((Ref.IntRef) aLambdaS232S0300000_9.l1).element;
        if (i != 2 && i != 3) {
            if (i == 8 || i == 12) {
                album.setHintText(((Context) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f11221c));
            }
        } else {
            album.setHintText(((Context) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f112218));
        }
        if (((AvAlbumConfig) aLambdaS232S0300000_9.l2).getForceLandingImageMode()) {
            album.setHintText(((Context) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f112218));
        }
        if (!StringsKt__StringsKt.isBlank(((AvAlbumConfig) aLambdaS232S0300000_9.l2).getBindChallengeId())) {
            album.setBindChallengeId(((AvAlbumConfig) aLambdaS232S0300000_9.l2).getBindChallengeId());
        }
        album.setBindMusicId(((AvAlbumConfig) aLambdaS232S0300000_9.l2).getMusicId());
        album.setPreSelectMediaPaths(((AvAlbumConfig) aLambdaS232S0300000_9.l2).getSelectMediaPath());
        album.setImageRatio(new AlbumImageRatio(com.ss.android.ugc.aweme.setting.AlbumImageRatio.INSTANCE.getRatioValue(), null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        int i;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        if (Intrinsics.areEqual(((RecordServiceEnterAlbumAction) aLambdaS232S0300000_9.l2).LIZLLL, "challenge")) {
            i = 29;
        } else {
            i = 0;
        }
        album.setChooseScene(Integer.valueOf(i));
        album.setCustomFlag(Integer.valueOf(((Ref.IntRef) aLambdaS232S0300000_9.l0).element));
        album.setColumnCount(Integer.valueOf(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getColumnsCount()));
        album.setForceLandingImageMode(Boolean.valueOf(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getForceLandingImageMode()));
        album.setForceImageModeCanSwitchVideo(Boolean.valueOf(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getForceImageModeCanSwitchVideo()));
        if (!StringsKt__StringsKt.isBlank(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getBindChallengeId())) {
            album.setBindChallengeId(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getBindChallengeId());
        }
        album.setBindMusicId(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getMusicId());
        album.setPreSelectMediaPaths(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getSelectMediaPath());
        album.setImageRatio(new AlbumImageRatio(com.ss.android.ugc.aweme.setting.AlbumImageRatio.INSTANCE.getRatioValue(), null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String musicId;
        ArrayList<String> selectMediaPath;
        String bindChallengeId;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        album.setChooseScene(14);
        album.setCustomFlag(Integer.valueOf(((Ref.IntRef) aLambdaS232S0300000_9.l1).element));
        album.setColumnCount(3);
        album.setItemIconMode(AlbumItemIconMode.MODE_ICON_NUMBER);
        album.setHintText(((Activity) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f1138f5));
        int i = ((Ref.IntRef) aLambdaS232S0300000_9.l1).element;
        if (i != 2 && i != 3) {
            if (i == 8 || i == 12) {
                album.setHintText(((Activity) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f11221c));
            }
        } else {
            album.setHintText(((Activity) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f112218));
        }
        AvAlbumConfig avAlbumConfig = (AvAlbumConfig) aLambdaS232S0300000_9.l2;
        if (avAlbumConfig != null && avAlbumConfig.getForceLandingImageMode()) {
            album.setHintText(((Activity) aLambdaS232S0300000_9.l0).getString(R.string.__res_0x7f112218));
        }
        AvAlbumConfig avAlbumConfig2 = (AvAlbumConfig) aLambdaS232S0300000_9.l2;
        if (avAlbumConfig2 != null && (bindChallengeId = avAlbumConfig2.getBindChallengeId()) != null && !StringsKt__StringsKt.isBlank(bindChallengeId)) {
            album.setBindChallengeId(((AvAlbumConfig) aLambdaS232S0300000_9.l2).getBindChallengeId());
        }
        AvAlbumConfig avAlbumConfig3 = (AvAlbumConfig) aLambdaS232S0300000_9.l2;
        if (avAlbumConfig3 != null) {
            musicId = avAlbumConfig3.getMusicId();
        } else {
            musicId = null;
        }
        album.setBindMusicId(musicId);
        AvAlbumConfig avAlbumConfig4 = (AvAlbumConfig) aLambdaS232S0300000_9.l2;
        if (avAlbumConfig4 != null) {
            selectMediaPath = avAlbumConfig4.getSelectMediaPath();
        } else {
            selectMediaPath = null;
        }
        album.setPreSelectMediaPaths(selectMediaPath);
        album.setImageRatio(new AlbumImageRatio(com.ss.android.ugc.aweme.setting.AlbumImageRatio.INSTANCE.getRatioValue(), null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String enterFrom;
        int i;
        Integer numValueOf;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        String musicId;
        ArrayList<String> selectMediaPath;
        String bindChallengeId;
        AlbumComposerCompat album = (AlbumComposerCompat) obj;
        Intrinsics.checkNotNullParameter(album, "$this$album");
        BizData bizData = ((Creation) aLambdaS232S0300000_9.l2).getBizData();
        if (bizData != null) {
            enterFrom = bizData.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (Intrinsics.areEqual(enterFrom, "challenge")) {
            i = 29;
        } else {
            i = 0;
        }
        album.setChooseScene(i);
        album.setCustomFlag(Integer.valueOf(((Ref.IntRef) aLambdaS232S0300000_9.l0).element));
        AvAlbumConfig avAlbumConfig = (AvAlbumConfig) aLambdaS232S0300000_9.l1;
        if (avAlbumConfig != null) {
            numValueOf = Integer.valueOf(avAlbumConfig.getColumnsCount());
        } else {
            numValueOf = null;
        }
        album.setColumnCount(numValueOf);
        AvAlbumConfig avAlbumConfig2 = (AvAlbumConfig) aLambdaS232S0300000_9.l1;
        if (avAlbumConfig2 != null) {
            boolValueOf = Boolean.valueOf(avAlbumConfig2.getForceLandingImageMode());
        } else {
            boolValueOf = null;
        }
        album.setForceLandingImageMode(boolValueOf);
        AvAlbumConfig avAlbumConfig3 = (AvAlbumConfig) aLambdaS232S0300000_9.l1;
        if (avAlbumConfig3 != null) {
            boolValueOf2 = Boolean.valueOf(avAlbumConfig3.getForceImageModeCanSwitchVideo());
        } else {
            boolValueOf2 = null;
        }
        album.setForceImageModeCanSwitchVideo(boolValueOf2);
        AvAlbumConfig avAlbumConfig4 = (AvAlbumConfig) aLambdaS232S0300000_9.l1;
        if (avAlbumConfig4 != null && (bindChallengeId = avAlbumConfig4.getBindChallengeId()) != null && !StringsKt__StringsKt.isBlank(bindChallengeId)) {
            album.setBindChallengeId(((AvAlbumConfig) aLambdaS232S0300000_9.l1).getBindChallengeId());
        }
        AvAlbumConfig avAlbumConfig5 = (AvAlbumConfig) aLambdaS232S0300000_9.l1;
        if (avAlbumConfig5 != null) {
            musicId = avAlbumConfig5.getMusicId();
        } else {
            musicId = null;
        }
        album.setBindMusicId(musicId);
        AvAlbumConfig avAlbumConfig6 = (AvAlbumConfig) aLambdaS232S0300000_9.l1;
        if (avAlbumConfig6 != null) {
            selectMediaPath = avAlbumConfig6.getSelectMediaPath();
        } else {
            selectMediaPath = null;
        }
        album.setPreSelectMediaPaths(selectMediaPath);
        album.setImageRatio(new AlbumImageRatio(com.ss.android.ugc.aweme.setting.AlbumImageRatio.INSTANCE.getRatioValue(), null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Effect response = (Effect) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        final C0G4C c0g4c = (C0G4C) aLambdaS232S0300000_9.l2;
        final String str = (String) ((List) aLambdaS232S0300000_9.l1).get(0);
        final IEffectCheckerResult iEffectCheckerResult = (IEffectCheckerResult) aLambdaS232S0300000_9.l0;
        c0g4c.getClass();
        iEffectCheckerResult.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(response.getUnzipPath());
        sb.append("/algorithmConfig.json");
        String strRelease = StringBuilderCache.release(sb);
        final ArrayList arrayList = new ArrayList();
        if (str.length() == 0) {
            iEffectCheckerResult.onError(new IllegalArgumentException("No images provided."), null);
        } else {
            VECommonParam vECommonParam = new VECommonParam();
            vECommonParam.configPath = strRelease;
            vECommonParam.applicationName = "aweme-face-detect-model";
            VECommonParam.TimeRange timeRange = new VECommonParam.TimeRange();
            timeRange.startTime = 0L;
            timeRange.endTime = -1L;
            vECommonParam.timeRange = timeRange;
            vECommonParam.frameType = VECommonParam.VECommAlgoExtractFrameType.IMAGE_MULTIPLE.ordinal();
            vECommonParam.imagePaths = CollectionsKt__CollectionsKt.arrayListOf(str);
            VECommonAlgorithm vECommonAlgorithm = new VECommonAlgorithm();
            vECommonAlgorithm.init(vECommonParam);
            vECommonAlgorithm.setCommAlgInfoListener(new VEListener.VECommAlgInfoListener() { // from class: X.0GJA
                @Override // com.ss.android.vesdk.VEListener.VECommAlgInfoListener
                public final void LIZ(int i, HashMap<String, VECommAlgoInfo> map) {
                    Double d;
                    Integer numValueOf;
                    String str2;
                    String str3;
                    boolean z;
                    Double d2;
                    Integer numValueOf2;
                    String str4;
                    VEAlgoCommUnion vEAlgoCommUnion;
                    Object objValueOf;
                    Pair pair;
                    Set<Map.Entry<String, VECommAlgoInfo>> setEntrySet = map.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    C0G4C c0g4c2 = c0g4c;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it = setEntrySet.iterator();
                    while (true) {
                        d = null;
                        str4 = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        VECommAlgoInfo vECommAlgoInfo = (VECommAlgoInfo) value;
                        c0g4c2.getClass();
                        Intrinsics.checkNotNullParameter(vECommAlgoInfo, "<this>");
                        if (vECommAlgoInfo.infoType == VECommAlgoInfo.VECommonAlgoInfoType.COMM_INFO_TYPE_DOUBLE.ordinal()) {
                            objValueOf = Double.valueOf(vECommAlgoInfo.unionValue2.doubleValue);
                        } else if (vECommAlgoInfo.infoType == VECommAlgoInfo.VECommonAlgoInfoType.COMM_INFO_TYPE_STRING.ordinal()) {
                            objValueOf = vECommAlgoInfo.jsonString;
                        }
                        if (objValueOf != null && (pair = TuplesKt.to(key, objValueOf)) != null) {
                            arrayList2.add(pair);
                        }
                    }
                    Map map2 = MapsKt__MapsKt.toMap(arrayList2);
                    C1DWT c1dwt = C1DWT.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("realCheck: callbackType = ");
                    sb2.append(i);
                    sb2.append(", infoMap = ");
                    sb2.append(map);
                    sb2.append(", mapped = ");
                    sb2.append(map2);
                    C1G59.LJIILJJIL(c1dwt, "ComposerToolsService", StringBuilderCache.release(sb2));
                    if (i == VECommCallbackType.CALLBACK_TYPE_ERROR.ordinal()) {
                        VECommAlgoInfo vECommAlgoInfo2 = map.get("error");
                        if (vECommAlgoInfo2 != null && (vEAlgoCommUnion = vECommAlgoInfo2.unionValue1) != null) {
                            numValueOf2 = Integer.valueOf(vEAlgoCommUnion.intValue);
                        } else {
                            numValueOf2 = null;
                        }
                        VECommAlgoInfo vECommAlgoInfo3 = map.get("error");
                        if (vECommAlgoInfo3 != null) {
                            str4 = vECommAlgoInfo3.jsonString;
                        }
                        iEffectCheckerResult.onError(new IllegalStateException(str4), numValueOf2);
                        return;
                    }
                    if (i != VECommCallbackType.CALLBACK_TYPE_RESULT_PER_FRAME.ordinal()) {
                        return;
                    }
                    C0G4C c0g4c3 = c0g4c;
                    String str5 = str;
                    c0g4c3.getClass();
                    Object obj2 = map2.get("invalid");
                    if ((obj2 instanceof Double) && (d2 = (Double) obj2) != null) {
                        numValueOf = Integer.valueOf((int) d2.doubleValue());
                    } else {
                        numValueOf = null;
                    }
                    Object obj3 = map2.get(MiPushMessage.KEY_TITLE);
                    if (obj3 instanceof String) {
                        str2 = (String) obj3;
                    } else {
                        str2 = null;
                    }
                    Object obj4 = map2.get("subtitle");
                    if (obj4 instanceof String) {
                        str3 = (String) obj4;
                    } else {
                        str3 = null;
                    }
                    Object obj5 = map2.get("occlusion_rate");
                    if (obj5 instanceof Double) {
                        d = (Double) obj5;
                    }
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    arrayList.add(new FaceImageCheckResult(z, str5, str2, str3, d));
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    int size = arrayList.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        FaceImageCheckResult faceImageCheckResult = arrayList.get(i2);
                        if (faceImageCheckResult != null && faceImageCheckResult.getValid()) {
                            arrayList4.add(Integer.valueOf(i2));
                        } else {
                            arrayList5.add(Integer.valueOf(i2));
                        }
                        if (faceImageCheckResult != null) {
                            arrayList3.add(faceImageCheckResult);
                        }
                    }
                    iEffectCheckerResult.onResult(arrayList4, arrayList5, arrayList3);
                }
            });
            vECommonAlgorithm.start();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String shootWay;
        String creationId;
        String strLJIL;
        Integer numValueOf;
        EditReportModel editReportModel;
        EditContextModel editContextModel;
        EditReportModel editReportModel2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("enter_from", "draft_play_page");
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aLambdaS232S0300000_9.l0;
        String strLJIJJ = null;
        if (videoPublishEditModel != null && (editReportModel2 = videoPublishEditModel.getEditReportModel()) != null) {
            shootWay = editReportModel2.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        VideoPublishEditModel videoPublishEditModel2 = (VideoPublishEditModel) aLambdaS232S0300000_9.l0;
        if (videoPublishEditModel2 != null && (editContextModel = videoPublishEditModel2.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        creativeMobEvent.appendParam("creation_id", creationId);
        VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) aLambdaS232S0300000_9.l0;
        if (videoPublishEditModel3 != null) {
            strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel3);
        } else {
            strLJIL = null;
        }
        creativeMobEvent.appendParam("content_type", strLJIL);
        VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) aLambdaS232S0300000_9.l0;
        if (videoPublishEditModel4 != null && (editReportModel = videoPublishEditModel4.getEditReportModel()) != null) {
            numValueOf = Integer.valueOf(editReportModel.getDraftId());
        } else {
            numValueOf = null;
        }
        creativeMobEvent.appendParam("draft_id", numValueOf);
        VideoPublishEditModel videoPublishEditModel5 = (VideoPublishEditModel) aLambdaS232S0300000_9.l0;
        if (videoPublishEditModel5 != null) {
            strLJIJJ = VideoPublishEditModelExtKt.LJIJJ(videoPublishEditModel5);
        }
        creativeMobEvent.appendParam("content_source", strLJIJJ);
        creativeMobEvent.appendParam("is_multi_content", ((Ref.IntRef) aLambdaS232S0300000_9.l1).element);
        creativeMobEvent.appendParam("duration", System.currentTimeMillis() - ((AbsPreviewViewHolder) aLambdaS232S0300000_9.l2).j);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String str;
        boolean z;
        Integer numValueOf;
        Music music;
        String aid;
        List<MvInfo> list;
        MvInfo mvInfo;
        MVDataConfigCompat mvData = (MVDataConfigCompat) obj;
        Intrinsics.checkNotNullParameter(mvData, "$this$mvData");
        MvInfo mvInfo2 = ((C1339020kq9) aLambdaS232S0300000_9.l2).e;
        String str2 = null;
        if (mvInfo2 != null) {
            str = mvInfo2.id;
        } else {
            str = null;
        }
        Intrinsics.checkNotNull(str);
        mvData.setTemplateId(str);
        mvData.setTargetPageType(MVTargetPageType.MVTARGETPAGETYPE_ALBUM);
        Aweme aweme = (Aweme) aLambdaS232S0300000_9.l0;
        if (aweme != null && (list = aweme.mvInfo) != null && (mvInfo = (MvInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && mvInfo.isImageTemplate) {
            z = true;
        } else {
            z = false;
        }
        mvData.setPicTemplate(Boolean.valueOf(z));
        HashMap map = new HashMap();
        map.put("pass_through_mob_params", (HashMap) aLambdaS232S0300000_9.l1);
        mvData.setCommenParams(map);
        HashMap map2 = new HashMap();
        Aweme aweme2 = (Aweme) aLambdaS232S0300000_9.l0;
        map2.put("extra_fetch_vid_features", Boolean.TRUE);
        if (aweme2 != null && (aid = aweme2.getAid()) != null && !StringsKt__StringsKt.isBlank(aid)) {
            map2.put("extra_item_id", aid);
        }
        mvData.setFeaturesParams(map2);
        Aweme aweme3 = (Aweme) aLambdaS232S0300000_9.l0;
        if (aweme3 != null) {
            numValueOf = Integer.valueOf(aweme3.isDynamicTemplate);
        } else {
            numValueOf = null;
        }
        mvData.setDynamicTemplate(numValueOf);
        Aweme aweme4 = (Aweme) aLambdaS232S0300000_9.l0;
        if (aweme4 != null) {
            str2 = aweme4.dynamicTemplateTransitionPath;
        }
        mvData.setDynamicTemplateTransitionPath(str2);
        Aweme aweme5 = (Aweme) aLambdaS232S0300000_9.l0;
        if (aweme5 != null && (music = aweme5.getMusic()) != null) {
            mvData.setMusicIdList(CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(music.getId())));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        List<String> rawMediaList;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        ((Function1) aLambdaS232S0300000_9.l0).invoke(CollectionsKt___CollectionsKt.toList((List) aLambdaS232S0300000_9.l2));
        List list = CollectionsKt___CollectionsKt.toList((List) aLambdaS232S0300000_9.l2);
        C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK);
        updatePackList.LIZLLL(list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[after_update_packs] rawMediaList: ");
        CreationData creationData = ((InterfaceC756950Tfu) aLambdaS232S0300000_9.l1).LJJIJLIJ().get(0).getCreationData();
        if (creationData != null && (editorData = creationData.getEditorData()) != null && (packData = editorData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            rawMediaList = aiCreationEditModel.getRawMediaList();
        } else {
            rawMediaList = null;
        }
        sb.append(rawMediaList);
        C417920GKd.LJFF(StringBuilderCache.release(sb));
        return ((InterfaceC756950Tfu) aLambdaS232S0300000_9.l1).LJJIJLIJ().get(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        String requestID;
        String templateID;
        String requestID2;
        C425060Ger it = (C425060Ger) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        TemplateMob.LJII(1, it.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【AIGC】 requesetAIGCResults callback fail ");
        NPAIGCRequestInfo nPAIGCRequestInfo = (NPAIGCRequestInfo) aLambdaS232S0300000_9.l1;
        String templateID2 = null;
        if (nPAIGCRequestInfo != null) {
            requestID = nPAIGCRequestInfo.getRequestID();
        } else {
            requestID = null;
        }
        sb.append(requestID);
        sb.append("  ");
        NPAIGCRequestInfo nPAIGCRequestInfo2 = (NPAIGCRequestInfo) aLambdaS232S0300000_9.l1;
        if (nPAIGCRequestInfo2 != null) {
            templateID = nPAIGCRequestInfo2.getTemplateID();
        } else {
            templateID = null;
        }
        sb.append(templateID);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        Function2 function2 = (Function2) aLambdaS232S0300000_9.l2;
        if (function2 != null) {
            function2.invoke(it.LIZIZ, Boolean.FALSE);
        }
        INPPreprocessAIGCCallback iNPPreprocessAIGCCallback = (INPPreprocessAIGCCallback) aLambdaS232S0300000_9.l0;
        if (iNPPreprocessAIGCCallback != null) {
            NPAIGCRequestInfo nPAIGCRequestInfo3 = (NPAIGCRequestInfo) aLambdaS232S0300000_9.l1;
            if (nPAIGCRequestInfo3 != null) {
                requestID2 = nPAIGCRequestInfo3.getRequestID();
            } else {
                requestID2 = null;
            }
            NPAIGCRequestInfo nPAIGCRequestInfo4 = (NPAIGCRequestInfo) aLambdaS232S0300000_9.l1;
            if (nPAIGCRequestInfo4 != null) {
                templateID2 = nPAIGCRequestInfo4.getTemplateID();
            }
            NPError nPError = new NPError();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aigc error, ");
            sb2.append(it);
            nPError.setMsg(StringBuilderCache.release(sb2));
            iNPPreprocessAIGCCallback.onFailure(requestID2, templateID2, nPError);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        List<String> rawMediaList;
        InfiniProjectData editorData;
        List<InfiniPackData> packData;
        InfiniPackData infiniPackData;
        InfiniEditEffectData editPageEffectData;
        EditPageSlideEffectMobModel editPageSlideEffectMobModel;
        AICreationEditModel aiCreationEditModel;
        InterfaceC760890TmG updatePackList = (InterfaceC760890TmG) obj;
        Intrinsics.checkNotNullParameter(updatePackList, "$this$updatePackList");
        ((Function1) aLambdaS232S0300000_9.l0).invoke(CollectionsKt___CollectionsKt.toList((List) aLambdaS232S0300000_9.l2));
        List list = CollectionsKt___CollectionsKt.toList((List) aLambdaS232S0300000_9.l2);
        C761230Tmo.LIZ(RenderBuz.AIGC, RenderOp.REPLACE_TRACK);
        updatePackList.LIZLLL(list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[after_update_packs] rawMediaList: ");
        CreationData creationData = ((InterfaceC756950Tfu) aLambdaS232S0300000_9.l1).LJJIJLIJ().get(0).getCreationData();
        if (creationData != null && (editorData = creationData.getEditorData()) != null && (packData = editorData.getPackData()) != null && (infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) packData)) != null && (editPageEffectData = infiniPackData.getEditPageEffectData()) != null && (editPageSlideEffectMobModel = editPageEffectData.getEditPageSlideEffectMobModel()) != null && (aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel()) != null) {
            rawMediaList = aiCreationEditModel.getRawMediaList();
        } else {
            rawMediaList = null;
        }
        sb.append(rawMediaList);
        C417920GKd.LJFF(StringBuilderCache.release(sb));
        return ((InterfaceC756950Tfu) aLambdaS232S0300000_9.l1).LJJIJLIJ().get(0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS232S0300000_9 aLambdaS232S0300000_9, Object obj) {
        Object objCreateFailure;
        C0GFS c0gfs = C0GFS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadInfiniCover loadCoverFile failed, reason: type ");
        sb.append(((AwemeDraft) aLambdaS232S0300000_9.l2).LJJIJIL());
        sb.append(' ');
        sb.append(((Throwable) obj).getMessage());
        C1G59.LJI(c0gfs, StringBuilderCache.release(sb));
        ObservableEmitter observableEmitter = (ObservableEmitter) aLambdaS232S0300000_9.l1;
        AwemeDraft awemeDraft = (AwemeDraft) aLambdaS232S0300000_9.l2;
        CreationData creationData = (CreationData) aLambdaS232S0300000_9.l0;
        C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        Bitmap bitmapLJJII = c0tkbLJIIJJI.LJJII((InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData()), creationId);
        if (bitmapLJJII != null && !bitmapLJJII.isRecycled()) {
            try {
                awemeDraft.LJJIII();
                String strLIZ = C0R9P.LIZ();
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(strLIZ));
                Throwable th = null;
                try {
                    bitmapLJJII.compress(Bitmap.CompressFormat.JPEG, 100, bufferedOutputStream);
                    bufferedOutputStream.flush();
                    CloseableKt.closeFinally(bufferedOutputStream, null);
                    C750150TNy c750150TNyLJJJJI = awemeDraft.LJJJJI();
                    if (c750150TNyLJJJJI != null) {
                        c750150TNyLJJJJI.LLLLLLZZ(strLIZ);
                    }
                    observableEmitter.onNext(new C427880GjP(bitmapLJJII, null));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } finally {
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.dr.mo.AwemeDraftExtension$loadInfiniCover$1", "subscribe$getBitmapFromCompiler", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadInfiniCover getDraftCoverBitmap Fail , ");
                sb2.append(thM1869exceptionOrNullimpl);
                observableEmitter.onError(new Exception(StringBuilderCache.release(sb2)));
            }
            Result.m1865boximpl(objCreateFailure);
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loadInfiniCover getDraftCoverBitmap Fail , ");
            sb3.append(CollectionsKt___CollectionsKt.firstOrNull((List) creationData.getEditorData().getPackData()));
            observableEmitter.onError(new Exception(StringBuilderCache.release(sb3)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$69(kotlin.jvm.internal.ALambdaS232S0300000_9 r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 584
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS232S0300000_9.invoke$69(kotlin.jvm.internal.ALambdaS232S0300000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(AwemeDraft awemeDraft, EditPageSlideEffectMobModel editPageSlideEffectMobModel, InfiniProjectData infiniProjectData, int i) {
        super(1);
        this.$t = i;
        this.l0 = awemeDraft;
        this.l1 = editPageSlideEffectMobModel;
        this.l2 = infiniProjectData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(Activity activity, Creation creation, XPoiPreviewImageMethod xPoiPreviewImageMethod, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = creation;
        this.l2 = xPoiPreviewImageMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(VideoPublishEditModel videoPublishEditModel, Ref.IntRef intRef, AbsPreviewViewHolder absPreviewViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l0 = videoPublishEditModel;
        this.l1 = intRef;
        this.l2 = absPreviewViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(Activity activity, IFlowResultCallback iFlowResultCallback, Creation creation, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = iFlowResultCallback;
        this.l2 = creation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Context context, Context context2, Function2<? super Context, ? super Intent, Unit> function2, Intent intent) {
        super(1);
        this.$t = intent;
        this.l0 = context;
        this.l1 = context2;
        this.l2 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(CoroutineScope coroutineScope, Context context, Ref.BooleanRef booleanRef, int i) {
        super(1);
        this.$t = i;
        this.l0 = coroutineScope;
        this.l1 = context;
        this.l2 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS232S0300000_9(ClipComposer clipComposer, InterfaceC741680SwN interfaceC741680SwN, InfiniWindowsPreviewApi.PackFrom packFrom, int i) {
        super(1);
        this.$t = i;
        this.l0 = clipComposer;
        this.l1 = interfaceC741680SwN;
        this.l2 = packFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS232S0300000_9(Activity activity, Activity activity2, Function1<? super AsyncAVService, Unit> function1, JxPublishVideoJumpActivity jxPublishVideoJumpActivity) {
        super(1);
        this.$t = jxPublishVideoJumpActivity;
        this.l0 = activity;
        this.l1 = activity2;
        this.l2 = function1;
    }
}
