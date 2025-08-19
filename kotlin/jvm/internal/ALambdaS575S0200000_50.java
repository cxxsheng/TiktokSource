package kotlin.jvm.internal;

import O.O;
import X.AbstractC21647719h2;
import X.AbstractC2269791Dm2;
import X.AbstractC2313241FZv;
import X.C01RJ;
import X.C0E62;
import X.C0E66;
import X.C0G3E;
import X.C0GDR;
import X.C0RQX;
import X.C0RWK;
import X.C1237204lz;
import X.C1340550ksc;
import X.C14HQ;
import X.C1748690vUu;
import X.C1766590vxm;
import X.C185R;
import X.C1881870yxi;
import X.C19920412q7;
import X.C1DSV;
import X.C1F1Y;
import X.C1F24;
import X.C1F2X;
import X.C1F36;
import X.C1F6O;
import X.C1F9G;
import X.C1FCM;
import X.C1FGE;
import X.C1FGF;
import X.C1FGG;
import X.C1FGH;
import X.C1FGI;
import X.C1FGX;
import X.C1FHH;
import X.C1FHL;
import X.C1FHM;
import X.C1FO4;
import X.C1FPK;
import X.C1FQ9;
import X.C1FQF;
import X.C1FQT;
import X.C1FSQ;
import X.C1FSV;
import X.C1FSY;
import X.C1FSZ;
import X.C1FYU;
import X.C1G4H;
import X.C1GAC;
import X.C2002107m4;
import X.C2301241Evf;
import X.C2301251Evg;
import X.C2301281Evj;
import X.C2302581Exp;
import X.C2302691Ey0;
import X.C2303321Ez1;
import X.C2304551F2k;
import X.C2305571F6i;
import X.C2307211FCq;
import X.C2307581FEb;
import X.C2307681FEl;
import X.C2310571FPo;
import X.C2310591FPq;
import X.C2310611FPs;
import X.C2310771FQi;
import X.C2311191FRy;
import X.C2313231FZu;
import X.C2313251FZw;
import X.C2313271FZy;
import X.C2315211Fd6;
import X.C2315321FdH;
import X.C2315741Fdx;
import X.C2316131Fea;
import X.C2316431Ff4;
import X.C2316811Ffg;
import X.C2317231FgM;
import X.C2317371Fga;
import X.C2318031Fhe;
import X.C2320431FlW;
import X.C2320711Fly;
import X.C2324051FrM;
import X.C2324061FrN;
import X.C2324781FsX;
import X.C2325981FuT;
import X.C2326011FuW;
import X.C2326701Fvd;
import X.C2326801Fvn;
import X.C2360051HJw;
import X.C363060E5d;
import X.C427150GiE;
import X.C437200GyR;
import X.C565630M0g;
import X.C689040Qtf;
import X.C700330RSi;
import X.C717220Ry1;
import X.C743150Syk;
import X.C744200T1b;
import X.C836280WkZ;
import X.C853280XSp;
import X.InterfaceC2137908Ja;
import X.InterfaceC2302561Exn;
import X.InterfaceC2306861FBh;
import X.InterfaceC2310731FQe;
import X.InterfaceC2315761Fdz;
import X.InterfaceC2320731Fm0;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326081Fud;
import X.InterfaceC363500E6v;
import X.InterfaceC373400Edj;
import X.InterfaceC700130RRo;
import X.InterfaceC734580Skv;
import X.ViewTreeObserverOnWindowFocusChangeListenerC2304661F2v;
import Y.AObjectS144S0100000_4;
import Y.AObjectS357S0200000_50;
import Y.AObserverS276S0100000_50;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.impl.paramcheck.BcmParamsChecker$checkReal$2;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.IBstReporter;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.impl.BstServiceImpl;
import com.bytedance.android.bst.impl.alogemit.AppLogEmitter;
import com.bytedance.android.bst.impl.alogemit.ParamsMergeStrategy;
import com.bytedance.android.bst.impl.boundview.BSTNode;
import com.bytedance.android.bst.impl.click.BSTClickManager;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.event.OnWindowFocusEventEmitter;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.android.bst.impl.inner.AlogUploadService;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.bst.impl.pipeline.PipelineManager;
import com.bytedance.android.bst.impl.pipeline.PipelineManager$monitorWindowOfSubPipeline$1;
import com.bytedance.android.bst.impl.pipeline.ViewTreeTravel;
import com.bytedance.android.bst.impl.results.ExposureComputeResult;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.api.model.EventModelV3;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.ec.yata.chain.event.EventState;
import com.bytedance.android.ec.yata.event.core.YataEventCenterV1$addEventInMain$1;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.apm.perf.PerfCollectUtils;
import com.bytedance.apm.perf.entity.MemoryInfo;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.live.dsl.LiveLifeEngineHelper;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nita.api.INitaView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.ug.sdk.luckydog.api.stage.ActivityStageBean;
import com.bytedance.ug.sdk.luckydog.api.stage.LuckyActivityStageManager;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.history.HistoryMsgAIMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.sug.SystemAIMsgMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.list.holder.ReceiveWelcomeViewBinder;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.sug.SystemMsgMiddleware;
import com.ss.android.ugc.aweme.davinci.adapters.resource.EffectPlatformProvider;
import com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DefaultContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.slomonitor.HomeTabLottieMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.im.bullet.IMDynamicContainerView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifeGoodsAdapter;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesListFragment;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesPagingFragment;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineRegisterCenter;
import com.ss.android.ugc.aweme.openplatform.network.AwemeAuthorizePlatformDepend;
import com.ss.android.ugc.aweme.openplatform.viewmodel.BaseAuthViewModel;
import com.ss.android.ugc.aweme.plugin.common.prepare.LoadStrategy;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;
import com.ss.android.ugc.aweme.plugin.v2.prepare.PluginEntrance;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.assistpanel.AssistantPanel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.setting.CameraPositionConfig;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerfMonitorUtils;
import com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.specact.pendant.PendantConditionChangeCaller;
import com.ss.android.ugc.aweme.specact.pendant.manager.PendantStateManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager;
import com.ss.android.ugc.aweme.specact.pendant.manager.multi_resource.MultiResourcesSelector;
import com.ss.android.ugc.aweme.specact.pendant.view.PendantCanDrag;
import com.ss.android.ugc.aweme.specact.utils.ServerTimeUtil;
import com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView;
import com.ss.android.ugc.aweme.sticker.image.ImageEffect;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager;
import com.ss.android.ugc.aweme.sticker.slideslip.rv.SlipEffect;
import com.ss.android.ugc.aweme.sticker.types.DiyPropParser;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadPicHandler;
import com.ss.android.ugc.aweme.sticker.types.DiyPropUploadVideoHandler;
import com.ss.android.ugc.aweme.sticker.types.ar.backgroundvideo.MediaData;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tag.controller.TagStickerController;
import com.ss.android.ugc.aweme.tag.widget.panel.TagStickerPanel;
import com.ss.android.ugc.aweme.tools.infini.tag.page.cameraposition.InfiniCameraPositionTagContainerView;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryInfoModelList;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectKt;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.HashTagExtraStyleFetcher;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.helper.style.fetcher.MentionExtraStyleFetcher;
import com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EffectPlatform;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import com.ss.ugc.effectplatform.model.net.EffectCheckUpdateResponse;
import com.ss.ugc.effectplatform.model.net.GifProviderEffectListResponse;
import com.ss.ugc.effectplatform.model.net.QueryInfoStickerResponse;
import com.ss.ugc.effectplatform.repository.EffectDownloadManager;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.task.DownloadEffectTask;
import com.ss.ugc.effectplatform.task.DownloadInfoProviderEffectTask;
import com.ss.ugc.effectplatform.task.DownloadProviderEffectTask;
import com.ss.ugc.effectplatform.task.FetchCategoryEffectCacheTask;
import com.ss.ugc.effectplatform.task.FetchCategoryInfoCacheTask;
import com.ss.ugc.effectplatform.task.FetchCategoryPagingEffectCacheTask;
import com.ss.ugc.effectplatform.task.FetchDownloadedEffectListTask;
import com.ss.ugc.effectplatform.task.FetchEffectFromCacheTask;
import com.ss.ugc.effectplatform.task.FetchEffectListByIdsTask;
import com.ss.ugc.effectplatform.task.FetchPanelEffectListCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelEffectListTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoCheckedCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoPagingCacheTask;
import com.ss.ugc.effectplatform.task.FetchPanelInfoPagingCheckedCacheTask;
import com.ss.ugc.effectplatform.task.QueryInfoStickerListCacheTask;
import com.ss.ugc.effectplatform.task.ReadUpdateTagTask;
import com.ss.ugc.effectplatform.task.WriteUpdateTagTask;
import com.ss.ugc.effectplatform.task.algorithm.FetchModelTask;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class ALambdaS575S0200000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C363060E5d c363060E5d, C0E62 c0e62, int i) {
        super(0);
        this.$t = i;
        this.l0 = c363060E5d;
        this.l1 = c0e62;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C700330RSi c700330RSi, DiyPropUploadPicHandler diyPropUploadPicHandler, int i) {
        super(0);
        this.$t = i;
        this.l0 = c700330RSi;
        this.l1 = diyPropUploadPicHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C717220Ry1 c717220Ry1, EffectPlatformProvider effectPlatformProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = c717220Ry1;
        this.l1 = effectPlatformProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(AbstractC2269791Dm2 abstractC2269791Dm2, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC2269791Dm2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(InterfaceC2302561Exn interfaceC2302561Exn, C2302581Exp c2302581Exp, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC2302561Exn;
        this.l0 = c2302581Exp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C1F6O c1f6o, INitaView iNitaView, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1f6o;
        this.l0 = iNitaView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C1F9G c1f9g, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1f9g;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C2307681FEl c2307681FEl, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2307681FEl;
        this.l0 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C1FHH c1fhh, C1FHL c1fhl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1fhh;
        this.l1 = c1fhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C1FHM c1fhm, C1FHL c1fhl, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1fhm;
        this.l1 = c1fhl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(C1FSQ c1fsq, C1FSQ<Object, Object> c1fsq2, PrioritySerialTaskScheduler<Object, Object> prioritySerialTaskScheduler) {
        super(0);
        this.$t = prioritySerialTaskScheduler;
        this.l0 = c1fsq;
        this.l1 = c1fsq2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(C1FSZ c1fsz, C1FSZ<Object, Object> c1fsz2, com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler<Object, Object> prioritySerialTaskScheduler) {
        super(0);
        this.$t = prioritySerialTaskScheduler;
        this.l0 = c1fsz;
        this.l1 = c1fsz2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C1FYU c1fyu, AssistantPanel assistantPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1fyu;
        this.l1 = assistantPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C2315321FdH c2315321FdH, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2315321FdH;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(C2315321FdH c2315321FdH, C2315321FdH c2315321FdH2, List<? extends Effect> list) {
        super(0);
        this.$t = list;
        this.l1 = c2315321FdH;
        this.l0 = c2315321FdH2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C2316431Ff4 c2316431Ff4, EffectCheckUpdateResponse effectCheckUpdateResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2316431Ff4;
        this.l0 = effectCheckUpdateResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C2316811Ffg c2316811Ffg, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2316811Ffg;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C2317231FgM c2317231FgM, EffectListResponse effectListResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2317231FgM;
        this.l0 = effectListResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(InterfaceC2326081Fud interfaceC2326081Fud, HistoryMsgAIMiddleware historyMsgAIMiddleware, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC2326081Fud;
        this.l1 = historyMsgAIMiddleware;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(C2326701Fvd c2326701Fvd, C2326801Fvn c2326801Fvn, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2326701Fvd;
        this.l0 = c2326801Fvn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(Context context, AbstractC2313241FZv abstractC2313241FZv, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = abstractC2313241FZv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(Context context, C2313271FZy c2313271FZy, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c2313271FZy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(Context context, TagStickerPanel tagStickerPanel, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = tagStickerPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(ViewTreeObserver.OnWindowFocusChangeListener onWindowFocusChangeListener, ViewTreeObserver viewTreeObserver, int i) {
        super(0);
        this.$t = i;
        this.l0 = onWindowFocusChangeListener;
        this.l1 = viewTreeObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FragmentActivity fragmentActivity, BaseAuthViewModel baseAuthViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = fragmentActivity;
        this.l1 = baseAuthViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(RecyclerView recyclerView, InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = recyclerView;
        this.l1 = infiniCameraPositionTagContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(BcmParamsChecker$checkReal$2 bcmParamsChecker$checkReal$2, C2302691Ey0 c2302691Ey0, int i) {
        super(0);
        this.$t = i;
        this.l1 = bcmParamsChecker$checkReal$2;
        this.l0 = c2302691Ey0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(BstServiceImpl bstServiceImpl, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = bstServiceImpl;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(BstServiceImpl bstServiceImpl, BstItem bstItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = bstServiceImpl;
        this.l0 = bstItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(BstServiceImpl bstServiceImpl, View[] viewArr, int i) {
        super(0);
        this.$t = i;
        this.l1 = bstServiceImpl;
        this.l0 = viewArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(AppLogEmitter appLogEmitter, C1F24 c1f24, int i) {
        super(0);
        this.$t = i;
        this.l1 = appLogEmitter;
        this.l0 = c1f24;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(BSTNode bSTNode, ExposureComputeResult exposureComputeResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = bSTNode;
        this.l0 = exposureComputeResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(OnWindowFocusEventEmitter onWindowFocusEventEmitter, ViewTreeObserver viewTreeObserver, int i) {
        super(0);
        this.$t = i;
        this.l1 = onWindowFocusEventEmitter;
        this.l0 = viewTreeObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(AlogUploadService alogUploadService, EventModelV1 eventModelV1, int i) {
        super(0);
        this.$t = i;
        this.l1 = alogUploadService;
        this.l0 = eventModelV1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(PipelineManager$monitorWindowOfSubPipeline$1 pipelineManager$monitorWindowOfSubPipeline$1, ViewTreeObserver viewTreeObserver, int i) {
        super(0);
        this.$t = i;
        this.l1 = pipelineManager$monitorWindowOfSubPipeline$1;
        this.l0 = viewTreeObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(ViewTreeTravel viewTreeTravel, C2304551F2k c2304551F2k, int i) {
        super(0);
        this.$t = i;
        this.l1 = viewTreeTravel;
        this.l0 = c2304551F2k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(PageInfo pageInfo, BufferBtm bufferBtm, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageInfo;
        this.l0 = bufferBtm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(YataEventCenterV1$addEventInMain$1 yataEventCenterV1$addEventInMain$1, C0E62 c0e62, int i) {
        super(0);
        this.$t = i;
        this.l1 = yataEventCenterV1$addEventInMain$1;
        this.l0 = c0e62;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(CKNetworkTask cKNetworkTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = cKNetworkTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(CKNetworkTask cKNetworkTask, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = cKNetworkTask;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(LiveLifeEngineHelper liveLifeEngineHelper, LiveLifeEngineHelper liveLifeEngineHelper2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = liveLifeEngineHelper;
        this.l0 = liveLifeEngineHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(SystemAIMsgMiddleware systemAIMsgMiddleware, InterfaceC2325711Fu2 interfaceC2325711Fu2, int i) {
        super(0);
        this.$t = i;
        this.l1 = systemAIMsgMiddleware;
        this.l0 = interfaceC2325711Fu2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(ReceiveWelcomeViewBinder receiveWelcomeViewBinder, ReceiveWelcomeViewBinder.ViewHolder viewHolder, int i) {
        super(0);
        this.$t = i;
        this.l0 = receiveWelcomeViewBinder;
        this.l1 = viewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(SystemMsgMiddleware systemMsgMiddleware, InterfaceC2325711Fu2 interfaceC2325711Fu2, int i) {
        super(0);
        this.$t = i;
        this.l1 = systemMsgMiddleware;
        this.l0 = interfaceC2325711Fu2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler prioritySerialTaskScheduler, com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler<Param, Target> prioritySerialTaskScheduler2, C1FSZ<Param, Target> c1fsz) {
        super(0);
        this.$t = c1fsz;
        this.l1 = prioritySerialTaskScheduler;
        this.l0 = prioritySerialTaskScheduler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(PrioritySerialTaskScheduler prioritySerialTaskScheduler, PrioritySerialTaskScheduler<Param, Target> prioritySerialTaskScheduler2, C1FSQ<Param, Target> c1fsq) {
        super(0);
        this.$t = c1fsq;
        this.l1 = prioritySerialTaskScheduler;
        this.l0 = prioritySerialTaskScheduler2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(IMDynamicContainerView iMDynamicContainerView, LynxInitDataWrapper lynxInitDataWrapper, int i) {
        super(0);
        this.$t = i;
        this.l1 = iMDynamicContainerView;
        this.l0 = lynxInitDataWrapper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper liveLifeEngineHelper, com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper liveLifeEngineHelper2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = liveLifeEngineHelper;
        this.l0 = liveLifeEngineHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(PluginTraceService.TraceRecorder traceRecorder, PluginTraceService.TraceRecorder<S> traceRecorder2, PluginTraceService pluginTraceService) {
        super(0);
        this.$t = pluginTraceService;
        this.l0 = traceRecorder;
        this.l1 = traceRecorder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(PluginTraceService pluginTraceService, PluginTraceService pluginTraceService2, PluginTraceService.TraceRecorder<S> traceRecorder) {
        super(0);
        this.$t = traceRecorder;
        this.l0 = pluginTraceService;
        this.l1 = pluginTraceService2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(AssistantPanel assistantPanel, C1237204lz c1237204lz, int i) {
        super(0);
        this.$t = i;
        this.l1 = assistantPanel;
        this.l0 = c1237204lz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(AVPerfInfo aVPerfInfo, AVPerfBaseMonitor aVPerfBaseMonitor, int i) {
        super(0);
        this.$t = i;
        this.l1 = aVPerfInfo;
        this.l0 = aVPerfBaseMonitor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(UniversalPendantManager universalPendantManager, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = universalPendantManager;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FlowerBulletCampaignView flowerBulletCampaignView, C1FO4 c1fo4, int i) {
        super(0);
        this.$t = i;
        this.l1 = flowerBulletCampaignView;
        this.l0 = c1fo4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(BaseStickerSourceManager baseStickerSourceManager, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseStickerSourceManager;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(DiyPropUploadVideoHandler diyPropUploadVideoHandler, C700330RSi c700330RSi, int i) {
        super(0);
        this.$t = i;
        this.l1 = diyPropUploadVideoHandler;
        this.l0 = c700330RSi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(UploadPicStickerARPresenter uploadPicStickerARPresenter, C700330RSi c700330RSi, int i) {
        super(0);
        this.$t = i;
        this.l1 = uploadPicStickerARPresenter;
        this.l0 = c700330RSi;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(UploadPicStickerARPresenter uploadPicStickerARPresenter, UploadPicStickerARPresenter uploadPicStickerARPresenter2, List<MediaData> list) {
        super(0);
        this.$t = list;
        this.l1 = uploadPicStickerARPresenter;
        this.l0 = uploadPicStickerARPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(ReadTextEffectScene readTextEffectScene, C1FGE c1fge, int i) {
        super(0);
        this.$t = i;
        this.l1 = readTextEffectScene;
        this.l0 = c1fge;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(ReadTextEffectScene readTextEffectScene, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l1 = readTextEffectScene;
        this.l0 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(ReadTextEffectScene readTextEffectScene, ReadTextEffectScene readTextEffectScene2, List<C1FGE> list) {
        super(0);
        this.$t = list;
        this.l1 = readTextEffectScene;
        this.l0 = readTextEffectScene2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(HashTagExtraStyleFetcher hashTagExtraStyleFetcher, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = hashTagExtraStyleFetcher;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(MentionExtraStyleFetcher mentionExtraStyleFetcher, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = mentionExtraStyleFetcher;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(RecordSettingPanelAdapter recordSettingPanelAdapter, RadioGroup radioGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = recordSettingPanelAdapter;
        this.l0 = radioGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(EffectPlatform effectPlatform, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = effectPlatform;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(IEffectPlatformBaseListener iEffectPlatformBaseListener, IEffectPlatformBaseListener<GifProviderEffectListResponse> iEffectPlatformBaseListener2, GifProviderEffectListResponse gifProviderEffectListResponse) {
        super(0);
        this.$t = gifProviderEffectListResponse;
        this.l0 = iEffectPlatformBaseListener;
        this.l1 = iEffectPlatformBaseListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(IEffectPlatformBaseListener iEffectPlatformBaseListener, IEffectPlatformBaseListener<String[]> iEffectPlatformBaseListener2, String[] strArr) {
        super(0);
        this.$t = strArr;
        this.l0 = iEffectPlatformBaseListener;
        this.l1 = iEffectPlatformBaseListener2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(BaseNetworkTask baseNetworkTask, BaseNetworkTask<T, R> baseNetworkTask2, ExceptionResult exceptionResult) {
        super(0);
        this.$t = exceptionResult;
        this.l1 = baseNetworkTask;
        this.l0 = baseNetworkTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(BaseNetworkTask baseNetworkTask, BaseNetworkTask<T, R> baseNetworkTask2, T t2) {
        super(0);
        this.$t = t2;
        this.l1 = baseNetworkTask;
        this.l0 = baseNetworkTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(DownloadEffectTask downloadEffectTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadEffectTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(DownloadInfoProviderEffectTask downloadInfoProviderEffectTask, ProviderEffect providerEffect, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadInfoProviderEffectTask;
        this.l0 = providerEffect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(DownloadInfoProviderEffectTask downloadInfoProviderEffectTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadInfoProviderEffectTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(DownloadProviderEffectTask downloadProviderEffectTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadProviderEffectTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchCategoryEffectCacheTask fetchCategoryEffectCacheTask, CategoryPageModel categoryPageModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchCategoryEffectCacheTask;
        this.l0 = categoryPageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchCategoryEffectCacheTask fetchCategoryEffectCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchCategoryEffectCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchCategoryInfoCacheTask fetchCategoryInfoCacheTask, CategoryInfoModelList categoryInfoModelList, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchCategoryInfoCacheTask;
        this.l0 = categoryInfoModelList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchCategoryInfoCacheTask fetchCategoryInfoCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchCategoryInfoCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchCategoryPagingEffectCacheTask fetchCategoryPagingEffectCacheTask, CategoryPageModel categoryPageModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchCategoryPagingEffectCacheTask;
        this.l0 = categoryPageModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchCategoryPagingEffectCacheTask fetchCategoryPagingEffectCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchCategoryPagingEffectCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchDownloadedEffectListTask fetchDownloadedEffectListTask, EffectChannelResponse effectChannelResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchDownloadedEffectListTask;
        this.l0 = effectChannelResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchDownloadedEffectListTask fetchDownloadedEffectListTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchDownloadedEffectListTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchEffectFromCacheTask fetchEffectFromCacheTask, Effect effect, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchEffectFromCacheTask;
        this.l0 = effect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchEffectFromCacheTask fetchEffectFromCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchEffectFromCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchEffectListByIdsTask fetchEffectListByIdsTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchEffectListByIdsTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelEffectListCacheTask fetchPanelEffectListCacheTask, EffectChannelResponse effectChannelResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelEffectListCacheTask;
        this.l0 = effectChannelResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelEffectListCacheTask fetchPanelEffectListCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelEffectListCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelEffectListTask fetchPanelEffectListTask, EffectChannelResponse effectChannelResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelEffectListTask;
        this.l0 = effectChannelResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoCacheTask fetchPanelInfoCacheTask, PanelInfoModel panelInfoModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoCacheTask;
        this.l0 = panelInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoCacheTask fetchPanelInfoCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoCheckedCacheTask fetchPanelInfoCheckedCacheTask, PanelInfoModel panelInfoModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoCheckedCacheTask;
        this.l0 = panelInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoCheckedCacheTask fetchPanelInfoCheckedCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoCheckedCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoPagingCacheTask fetchPanelInfoPagingCacheTask, PanelInfoModel panelInfoModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoPagingCacheTask;
        this.l0 = panelInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoPagingCacheTask fetchPanelInfoPagingCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoPagingCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoPagingCheckedCacheTask fetchPanelInfoPagingCheckedCacheTask, PanelInfoModel panelInfoModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoPagingCheckedCacheTask;
        this.l0 = panelInfoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchPanelInfoPagingCheckedCacheTask fetchPanelInfoPagingCheckedCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchPanelInfoPagingCheckedCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(QueryInfoStickerListCacheTask queryInfoStickerListCacheTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = queryInfoStickerListCacheTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(QueryInfoStickerListCacheTask queryInfoStickerListCacheTask, QueryInfoStickerResponse queryInfoStickerResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = queryInfoStickerListCacheTask;
        this.l0 = queryInfoStickerResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(ReadUpdateTagTask readUpdateTagTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = readUpdateTagTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(ReadUpdateTagTask readUpdateTagTask, ReadUpdateTagTask readUpdateTagTask2, HashMap<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = readUpdateTagTask;
        this.l0 = readUpdateTagTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(FetchModelTask fetchModelTask, FetchModelTask fetchModelTask2, ArrayList<ModelInfo> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = fetchModelTask;
        this.l0 = fetchModelTask2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(ArrayList arrayList, ArrayList<ActivityStageBean> arrayList2, MultiResourcesSelector multiResourcesSelector) {
        super(0);
        this.$t = multiResourcesSelector;
        this.l0 = arrayList;
        this.l1 = arrayList2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(List list, List<SlipEffect> list2, BaseStickerSourceManager baseStickerSourceManager) {
        super(0);
        this.$t = baseStickerSourceManager;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(List list, ALambdaS575S0200000_50 aLambdaS575S0200000_50, int i) {
        super(0);
        this.$t = i;
        this.l0 = list;
        this.l1 = aLambdaS575S0200000_50;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(Map map, Map<String, ? extends Object> map2, LiveLocalLifeGoodsAdapter liveLocalLifeGoodsAdapter) {
        super(0);
        this.$t = liveLocalLifeGoodsAdapter;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(Map map, Map<String, ? extends Object> map2, GoodsShelvesListFragment goodsShelvesListFragment) {
        super(0);
        this.$t = goodsShelvesListFragment;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(Map map, Map<String, ? extends Object> map2, GoodsShelvesPagingFragment goodsShelvesPagingFragment) {
        super(0);
        this.$t = goodsShelvesPagingFragment;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(Function0 function0, Function0<Unit> function02, UniversalPendantManager universalPendantManager) {
        super(0);
        this.$t = universalPendantManager;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(ALambdaS891S0100000_7 aLambdaS891S0100000_7, C0E66 c0e66, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS891S0100000_7;
        this.l0 = c0e66;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            case 102:
                return invoke$102(this);
            case 103:
                return invoke$103(this);
            case 104:
                return invoke$104(this);
            case 105:
                return invoke$105(this);
            case 106:
                return invoke$106(this);
            case 107:
                return invoke$107(this);
            case 108:
                return invoke$108(this);
            case 109:
                return invoke$109(this);
            case 110:
                return invoke$110(this);
            case 111:
                return invoke$111(this);
            case 112:
                return invoke$112(this);
            case 113:
                return invoke$113(this);
            case 114:
                return invoke$114(this);
            case 115:
                return invoke$115(this);
            case 116:
                return invoke$116(this);
            case 117:
                return invoke$117(this);
            case 118:
                return invoke$118(this);
            case 119:
                return invoke$119(this);
            case 120:
                return invoke$120(this);
            case BuildConfig.VERSION_CODE /* 121 */:
                return invoke$121(this);
            case 122:
                return invoke$122(this);
            case 123:
                return invoke$123(this);
            case 124:
                return invoke$124(this);
            case 125:
                return invoke$125(this);
            case 126:
                return invoke$126(this);
            case NitaOptAB.OPEN_ALL /* 127 */:
                return invoke$127(this);
            case 128:
                return invoke$128(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((IEffectPlatformBaseListener) aLambdaS575S0200000_50.l0).onSuccess((GifProviderEffectListResponse) aLambdaS575S0200000_50.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((BstServiceImpl) aLambdaS575S0200000_50.l1).clickManager.LIZIZ((BstItem) aLambdaS575S0200000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((BstServiceImpl) aLambdaS575S0200000_50.l1).clickManager.LIZIZ((BstItem) aLambdaS575S0200000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        return new ALambdaS625S0200000_50((FlowerBulletCampaignView) aLambdaS575S0200000_50.l1, (C1FO4) aLambdaS575S0200000_50.l0, 18);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        final C1FHM c1fhm = (C1FHM) aLambdaS575S0200000_50.l0;
        final C1FHL c1fhl = (C1FHL) aLambdaS575S0200000_50.l1;
        return new InterfaceC373400Edj() { // from class: X.1FHJ
            @Override // X.InterfaceC373400Edj
            public final Map<String, Object> OD() throws JSONException {
                String activityConfig;
                String activityString;
                Pair[] pairArr = new Pair[7];
                ActivityInfoApi.ActivityInfo activityInfo = c1fhm.getActivityInfo();
                String str = "{}";
                if (activityInfo == null || (activityConfig = activityInfo.getActivityConfig()) == null) {
                    activityConfig = "{}";
                }
                pairArr[0] = TuplesKt.to("activity_source", new JSONObject(activityConfig));
                ActivityInfoApi.ActivityInfo activityInfo2 = c1fhm.getActivityInfo();
                if (activityInfo2 != null && (activityString = activityInfo2.getActivityString()) != null) {
                    str = activityString;
                }
                pairArr[1] = TuplesKt.to("activity_info", new JSONObject(str));
                C1FHL c1fhl2 = c1fhl;
                C1FHM c1fhm2 = c1fhm;
                c1fhl2.getClass();
                pairArr[2] = TuplesKt.to("common_source", C1FHL.LIZIZ(c1fhm2));
                C1FHL c1fhl3 = c1fhl;
                C1FHM c1fhm3 = c1fhm;
                c1fhl3.getClass();
                pairArr[3] = TuplesKt.to("common_config", C1FHL.LIZ(c1fhm3));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("touch_multi_dispatch", true);
                pairArr[4] = TuplesKt.to("native_abilities", jSONObject);
                AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
                pairArr[5] = TuplesKt.to("topMargin", Integer.valueOf(C427150GiE.LIZJ(c1fhm.getActivity(), aVScreenAdaptPresenter.LIZLLL())));
                pairArr[6] = TuplesKt.to("bottomBlackHeight", Integer.valueOf(C427150GiE.LIZJ(c1fhm.getActivity(), aVScreenAdaptPresenter.LIZIZ())));
                return MapsKt__MapsKt.mutableMapOf(pairArr);
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        final C1FHH c1fhh = (C1FHH) aLambdaS575S0200000_50.l0;
        final C1FHL c1fhl = (C1FHL) aLambdaS575S0200000_50.l1;
        return new InterfaceC373400Edj() { // from class: X.1FHI
            /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
            @Override // X.InterfaceC373400Edj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> OD() throws org.json.JSONException {
                /*
                    r5 = this;
                    X.1FHH r0 = r1
                    java.lang.String r2 = r0.LJIIIIZZ
                    if (r2 == 0) goto L18
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "file:///"
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    if (r3 != 0) goto L1a
                L18:
                    java.lang.String r3 = ""
                L1a:
                    r0 = 8
                    kotlin.Pair[] r2 = new kotlin.Pair[r0]
                    org.json.JSONObject r1 = new org.json.JSONObject
                    X.1FHH r0 = r1
                    com.ss.android.ugc.dynamic.network.api.ActivityInfoApi$ActivityInfo r0 = r0.LIZJ
                    java.lang.String r4 = "{}"
                    if (r0 == 0) goto L2e
                    java.lang.String r0 = r0.getActivityConfig()
                    if (r0 != 0) goto L2f
                L2e:
                    r0 = r4
                L2f:
                    r1.<init>(r0)
                    java.lang.String r0 = "activity_source"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 0
                    r2[r0] = r1
                    org.json.JSONObject r1 = new org.json.JSONObject
                    X.1FHH r0 = r1
                    com.ss.android.ugc.dynamic.network.api.ActivityInfoApi$ActivityInfo r0 = r0.LIZJ
                    if (r0 == 0) goto L4a
                    java.lang.String r0 = r0.getActivityString()
                    if (r0 == 0) goto L4a
                    r4 = r0
                L4a:
                    r1.<init>(r4)
                    java.lang.String r0 = "activity_info"
                    kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
                    r4 = 1
                    r2[r4] = r0
                    X.1FHL r1 = r2
                    X.1FHH r0 = r1
                    r1.getClass()
                    org.json.JSONObject r1 = X.C1FHL.LIZIZ(r0)
                    java.lang.String r0 = "common_source"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 2
                    r2[r0] = r1
                    r0 = 265(0x109, float:3.71E-43)
                    java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    java.lang.String r0 = "top_view_endY"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 3
                    r2[r0] = r1
                    X.1FHL r1 = r2
                    X.1FHH r0 = r1
                    r1.getClass()
                    org.json.JSONObject r1 = X.C1FHL.LIZ(r0)
                    java.lang.String r0 = "common_config"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 4
                    r2[r0] = r1
                    org.json.JSONObject r1 = new org.json.JSONObject
                    r1.<init>()
                    java.lang.String r0 = "touch_multi_dispatch"
                    r1.put(r0, r4)
                    java.lang.String r0 = "native_abilities"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r1)
                    r0 = 5
                    r2[r0] = r1
                    java.lang.String r0 = "videoPath"
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r0, r3)
                    r0 = 6
                    r2[r0] = r1
                    java.lang.String r1 = "useTotalLynxView"
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
                    r0 = 7
                    r2[r0] = r1
                    java.util.Map r2 = kotlin.collections.MapsKt.mutableMapOf(r2)
                    X.1FHH r1 = r1
                    java.lang.String r0 = r1.LJII
                    int r0 = r0.length()
                    if (r0 <= 0) goto Lc9
                    java.lang.String r1 = r1.LJII
                    java.lang.String r0 = "coverImage"
                    r2.put(r0, r1)
                Lc9:
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1FHI.OD():java.util.Map");
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((ViewTreeObserver) aLambdaS575S0200000_50.l1).removeOnWindowFocusChangeListener((ViewTreeObserver.OnWindowFocusChangeListener) aLambdaS575S0200000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((EffectPlatform) aLambdaS575S0200000_50.l1).LJIJJ((Effect) aLambdaS575S0200000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        IEffectPlatformBaseListener iEffectPlatformBaseListener = (IEffectPlatformBaseListener) aLambdaS575S0200000_50.l0;
        if (iEffectPlatformBaseListener != null) {
            iEffectPlatformBaseListener.onSuccess((String[]) aLambdaS575S0200000_50.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((C2316431Ff4) aLambdaS575S0200000_50.l1).LJJ((EffectCheckUpdateResponse) aLambdaS575S0200000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((ViewTreeObserver) aLambdaS575S0200000_50.l0).addOnWindowFocusChangeListener(((OnWindowFocusEventEmitter) aLambdaS575S0200000_50.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Lazy lazy = BtmMonitor.LIZ;
        BtmMonitor.LJ(2306, (PageInfo) aLambdaS575S0200000_50.l1, null, null, new ALambdaS934S0100000_50(aLambdaS575S0200000_50, 27), null, 188);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        return ((C2326701Fvd) aLambdaS575S0200000_50.l1).LIZ.invoke(((C2326801Fvn) aLambdaS575S0200000_50.l0).LIZJ);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ReceiveWelcomeViewBinder receiveWelcomeViewBinder = (ReceiveWelcomeViewBinder) aLambdaS575S0200000_50.l0;
        C2324051FrM c2324051FrM = new C2324051FrM(receiveWelcomeViewBinder.LIZIZ, receiveWelcomeViewBinder.LIZJ);
        ViewGroup viewGroup = ((ReceiveWelcomeViewBinder.ViewHolder) aLambdaS575S0200000_50.l1).d;
        Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getContent$p(...)");
        return c2324051FrM.LIZJ(viewGroup);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        if (((com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LIZLLL) {
            ((C1FSZ) aLambdaS575S0200000_50.l0).LJ.set(true);
            ((com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LIZJ((C1FSZ) aLambdaS575S0200000_50.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        if (((PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LIZLLL) {
            ((C1FSQ) aLambdaS575S0200000_50.l0).LJ.set(true);
            ((PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LJI((C1FSQ) aLambdaS575S0200000_50.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2307581FEb c2307581FEb = ((MFTopTabComponent) aLambdaS575S0200000_50.l1).y;
        if (c2307581FEb != null) {
            c2307581FEb.LJIIIZ(((C2307681FEl) aLambdaS575S0200000_50.l0).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((BstServiceImpl) aLambdaS575S0200000_50.l1).pipelineManager.LJ(ArraysKt___ArraysKt.toList((View[]) aLambdaS575S0200000_50.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        return new C2360051HJw((FragmentActivity) aLambdaS575S0200000_50.l0, (AwemeAuthorizePlatformDepend) ((BaseAuthViewModel) aLambdaS575S0200000_50.l1).q.getValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        PluginEntrance pluginEntrance = (PluginEntrance) aLambdaS575S0200000_50.l1;
        LoadStrategy loadStrategy = (LoadStrategy) aLambdaS575S0200000_50.l0;
        pluginEntrance.LIZLLL(loadStrategy, loadStrategy.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        PluginEntrance pluginEntrance = (PluginEntrance) aLambdaS575S0200000_50.l1;
        LoadStrategy loadStrategy = (LoadStrategy) aLambdaS575S0200000_50.l0;
        pluginEntrance.LIZLLL(loadStrategy, loadStrategy.LIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C1FYU c1fyu = (C1FYU) aLambdaS575S0200000_50.l0;
        if (c1fyu != null) {
            c1fyu.LIZJ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(((AssistantPanel) aLambdaS575S0200000_50.l1).getShadowView());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((AssistantPanel) aLambdaS575S0200000_50.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((AssistantPanel) aLambdaS575S0200000_50.l1).LIZIZ();
        ((C1237204lz) aLambdaS575S0200000_50.l0).setShadowClickListener(null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        BSTClickManager bSTClickManager = ((BstServiceImpl) aLambdaS575S0200000_50.l1).clickManager;
        View view = (View) aLambdaS575S0200000_50.l0;
        bSTClickManager.getClass();
        TransmitHandler transmitHandler = ExtKt.LIZ;
        view.setTag(R.id.cb1, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        AVPerfInfo aVPerfInfo = (AVPerfInfo) aLambdaS575S0200000_50.l1;
        ((AVPerfBaseMonitor) aLambdaS575S0200000_50.l0).getClass();
        C437200GyR cpuRate = PerfCollectUtils.getCpuRate();
        Intrinsics.checkNotNullExpressionValue(cpuRate, "getCpuRate(...)");
        aVPerfInfo.LIZIZ = cpuRate;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        AVPerfInfo aVPerfInfo = (AVPerfInfo) aLambdaS575S0200000_50.l1;
        ((AVPerfBaseMonitor) aLambdaS575S0200000_50.l0).getClass();
        aVPerfInfo.LIZJ = GraphicsMonitor.getByteGpu();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((Function0) aLambdaS575S0200000_50.l0).invoke();
        ((UniversalPendantManager) aLambdaS575S0200000_50.l1).f = 0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((C2307211FCq) ((UploadPicStickerARPresenter) aLambdaS575S0200000_50.l1).V2.getValue()).LJI((List) aLambdaS575S0200000_50.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start check ");
        sb.append(((InterfaceC2302561Exn) aLambdaS575S0200000_50.l1).getBtm());
        sb.append(", find rule: ");
        C2302581Exp c2302581Exp = (C2302581Exp) aLambdaS575S0200000_50.l0;
        boolean zIsEmpty = c2302581Exp.LIZ.isEmpty();
        String str = c2302581Exp.LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        sb.append(!(z & zIsEmpty));
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Check finish ");
        sb.append(((BcmParamsChecker$checkReal$2) aLambdaS575S0200000_50.l1).a.getBtm());
        sb.append(", success: ");
        sb.append(((C2302691Ey0) aLambdaS575S0200000_50.l0).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchCategoryPagingEffectCacheTask fetchCategoryPagingEffectCacheTask = (FetchCategoryPagingEffectCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchCategoryPagingEffectCacheTask.LJIIIZ.LJJJ.LIZ(fetchCategoryPagingEffectCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((CategoryPageModel) aLambdaS575S0200000_50.l0);
        }
        FetchCategoryPagingEffectCacheTask fetchCategoryPagingEffectCacheTask2 = (FetchCategoryPagingEffectCacheTask) aLambdaS575S0200000_50.l1;
        fetchCategoryPagingEffectCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchCategoryPagingEffectCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchDownloadedEffectListTask fetchDownloadedEffectListTask = (FetchDownloadedEffectListTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchDownloadedEffectListTask.LJIIIZ.LJJJ.LIZ(fetchDownloadedEffectListTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchDownloadedEffectListTask fetchDownloadedEffectListTask2 = (FetchDownloadedEffectListTask) aLambdaS575S0200000_50.l1;
        fetchDownloadedEffectListTask2.LJIIIZ.LJJJ.LIZJ(fetchDownloadedEffectListTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchDownloadedEffectListTask fetchDownloadedEffectListTask = (FetchDownloadedEffectListTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchDownloadedEffectListTask.LJIIIZ.LJJJ.LIZ(fetchDownloadedEffectListTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((EffectChannelResponse) aLambdaS575S0200000_50.l0);
        }
        FetchDownloadedEffectListTask fetchDownloadedEffectListTask2 = (FetchDownloadedEffectListTask) aLambdaS575S0200000_50.l1;
        fetchDownloadedEffectListTask2.LJIIIZ.LJJJ.LIZJ(fetchDownloadedEffectListTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchEffectFromCacheTask fetchEffectFromCacheTask = (FetchEffectFromCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchEffectFromCacheTask.LJIIIZ.LJJJ.LIZ(fetchEffectFromCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((Effect) aLambdaS575S0200000_50.l0);
        }
        FetchEffectFromCacheTask fetchEffectFromCacheTask2 = (FetchEffectFromCacheTask) aLambdaS575S0200000_50.l1;
        fetchEffectFromCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchEffectFromCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchEffectFromCacheTask fetchEffectFromCacheTask = (FetchEffectFromCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchEffectFromCacheTask.LJIIIZ.LJJJ.LIZ(fetchEffectFromCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(((FetchEffectFromCacheTask) aLambdaS575S0200000_50.l1).LJIIJ, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchEffectFromCacheTask fetchEffectFromCacheTask2 = (FetchEffectFromCacheTask) aLambdaS575S0200000_50.l1;
        fetchEffectFromCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchEffectFromCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2316811Ffg c2316811Ffg = (C2316811Ffg) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = c2316811Ffg.LJIILLIIL.LJJJ.LIZ(c2316811Ffg.LJIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((Effect) aLambdaS575S0200000_50.l0);
        }
        C2316811Ffg c2316811Ffg2 = (C2316811Ffg) aLambdaS575S0200000_50.l1;
        c2316811Ffg2.LJIILLIIL.LJJJ.LIZJ(c2316811Ffg2.LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchEffectListByIdsTask fetchEffectListByIdsTask = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchEffectListByIdsTask.LJIILLIIL.LJJJ.LIZ(fetchEffectListByIdsTask.LJIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchEffectListByIdsTask fetchEffectListByIdsTask2 = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        fetchEffectListByIdsTask2.LJIILLIIL.LJJJ.LIZJ(fetchEffectListByIdsTask2.LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchEffectListByIdsTask fetchEffectListByIdsTask = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchEffectListByIdsTask.LJIILLIIL.LJJJ.LIZ(fetchEffectListByIdsTask.LJIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((EffectListResponse) aLambdaS575S0200000_50.l0);
        }
        FetchEffectListByIdsTask fetchEffectListByIdsTask2 = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        fetchEffectListByIdsTask2.LJIILLIIL.LJJJ.LIZJ(fetchEffectListByIdsTask2.LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchEffectListByIdsTask fetchEffectListByIdsTask = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchEffectListByIdsTask.LJIILLIIL.LJJJ.LIZ(fetchEffectListByIdsTask.LJIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchEffectListByIdsTask fetchEffectListByIdsTask2 = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        fetchEffectListByIdsTask2.LJIILLIIL.LJJJ.LIZJ(fetchEffectListByIdsTask2.LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchEffectListByIdsTask fetchEffectListByIdsTask = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchEffectListByIdsTask.LJIILLIIL.LJJJ.LIZ(fetchEffectListByIdsTask.LJIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((EffectListResponse) aLambdaS575S0200000_50.l0);
        }
        FetchEffectListByIdsTask fetchEffectListByIdsTask2 = (FetchEffectListByIdsTask) aLambdaS575S0200000_50.l1;
        fetchEffectListByIdsTask2.LJIILLIIL.LJJJ.LIZJ(fetchEffectListByIdsTask2.LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ViewTreeObserver.OnWindowAttachListener onWindowAttachListener = ((PipelineManager$monitorWindowOfSubPipeline$1) aLambdaS575S0200000_50.l1).LIZ;
        if (onWindowAttachListener != null) {
            ((ViewTreeObserver) aLambdaS575S0200000_50.l0).removeOnWindowAttachListener(onWindowAttachListener);
        }
        ViewTreeObserverOnWindowFocusChangeListenerC2304661F2v viewTreeObserverOnWindowFocusChangeListenerC2304661F2v = ((PipelineManager$monitorWindowOfSubPipeline$1) aLambdaS575S0200000_50.l1).LIZIZ;
        if (viewTreeObserverOnWindowFocusChangeListenerC2304661F2v != null) {
            ((ViewTreeObserver) aLambdaS575S0200000_50.l0).removeOnWindowFocusChangeListener(viewTreeObserverOnWindowFocusChangeListenerC2304661F2v);
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelEffectListCacheTask fetchPanelEffectListCacheTask = (FetchPanelEffectListCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelEffectListCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelEffectListCacheTask.LJIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchPanelEffectListCacheTask fetchPanelEffectListCacheTask2 = (FetchPanelEffectListCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelEffectListCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelEffectListCacheTask2.LJIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelEffectListCacheTask fetchPanelEffectListCacheTask = (FetchPanelEffectListCacheTask) aLambdaS575S0200000_50.l1;
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) aLambdaS575S0200000_50.l0;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelEffectListCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelEffectListCacheTask.LJIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess(effectChannelResponse);
        }
        fetchPanelEffectListCacheTask.LJIIIZ.LJJJ.LIZJ(fetchPanelEffectListCacheTask.LJIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelEffectListTask fetchPanelEffectListTask = (FetchPanelEffectListTask) aLambdaS575S0200000_50.l1;
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) aLambdaS575S0200000_50.l0;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelEffectListTask.LJIILLIIL.LJJJ.LIZ(fetchPanelEffectListTask.LJIJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess(effectChannelResponse);
        }
        fetchPanelEffectListTask.LJIILLIIL.LJJJ.LIZJ(fetchPanelEffectListTask.LJIJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoCacheTask fetchPanelInfoCacheTask = (FetchPanelInfoCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoCacheTask fetchPanelInfoCacheTask2 = (FetchPanelInfoCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoCacheTask fetchPanelInfoCacheTask = (FetchPanelInfoCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((PanelInfoModel) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoCacheTask fetchPanelInfoCacheTask2 = (FetchPanelInfoCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoCheckedCacheTask fetchPanelInfoCheckedCacheTask = (FetchPanelInfoCheckedCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoCheckedCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoCheckedCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoCheckedCacheTask fetchPanelInfoCheckedCacheTask2 = (FetchPanelInfoCheckedCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoCheckedCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoCheckedCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoCheckedCacheTask fetchPanelInfoCheckedCacheTask = (FetchPanelInfoCheckedCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoCheckedCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoCheckedCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((PanelInfoModel) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoCheckedCacheTask fetchPanelInfoCheckedCacheTask2 = (FetchPanelInfoCheckedCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoCheckedCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoCheckedCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoPagingCacheTask fetchPanelInfoPagingCacheTask = (FetchPanelInfoPagingCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoPagingCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoPagingCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoPagingCacheTask fetchPanelInfoPagingCacheTask2 = (FetchPanelInfoPagingCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoPagingCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoPagingCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoPagingCacheTask fetchPanelInfoPagingCacheTask = (FetchPanelInfoPagingCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoPagingCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoPagingCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((PanelInfoModel) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoPagingCacheTask fetchPanelInfoPagingCacheTask2 = (FetchPanelInfoPagingCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoPagingCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoPagingCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoPagingCheckedCacheTask fetchPanelInfoPagingCheckedCacheTask = (FetchPanelInfoPagingCheckedCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoPagingCheckedCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoPagingCheckedCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoPagingCheckedCacheTask fetchPanelInfoPagingCheckedCacheTask2 = (FetchPanelInfoPagingCheckedCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoPagingCheckedCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoPagingCheckedCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchPanelInfoPagingCheckedCacheTask fetchPanelInfoPagingCheckedCacheTask = (FetchPanelInfoPagingCheckedCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchPanelInfoPagingCheckedCacheTask.LJIIIZ.LJJJ.LIZ(fetchPanelInfoPagingCheckedCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((PanelInfoModel) aLambdaS575S0200000_50.l0);
        }
        FetchPanelInfoPagingCheckedCacheTask fetchPanelInfoPagingCheckedCacheTask2 = (FetchPanelInfoPagingCheckedCacheTask) aLambdaS575S0200000_50.l1;
        fetchPanelInfoPagingCheckedCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchPanelInfoPagingCheckedCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        QueryInfoStickerListCacheTask queryInfoStickerListCacheTask = (QueryInfoStickerListCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = queryInfoStickerListCacheTask.LJIIIZ.LJJJ.LIZ(queryInfoStickerListCacheTask.LJIILIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        QueryInfoStickerListCacheTask queryInfoStickerListCacheTask2 = (QueryInfoStickerListCacheTask) aLambdaS575S0200000_50.l1;
        queryInfoStickerListCacheTask2.LJIIIZ.LJJJ.LIZJ(queryInfoStickerListCacheTask2.LJIILIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        QueryInfoStickerListCacheTask queryInfoStickerListCacheTask = (QueryInfoStickerListCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = queryInfoStickerListCacheTask.LJIIIZ.LJJJ.LIZ(queryInfoStickerListCacheTask.LJIILIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((QueryInfoStickerResponse) aLambdaS575S0200000_50.l0);
        }
        QueryInfoStickerListCacheTask queryInfoStickerListCacheTask2 = (QueryInfoStickerListCacheTask) aLambdaS575S0200000_50.l1;
        queryInfoStickerListCacheTask2.LJIIIZ.LJJJ.LIZJ(queryInfoStickerListCacheTask2.LJIILIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2317231FgM c2317231FgM = (C2317231FgM) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = c2317231FgM.LJIILLIIL.LJJJ.LIZ(c2317231FgM.LJIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((EffectListResponse) aLambdaS575S0200000_50.l0);
        }
        C2317231FgM c2317231FgM2 = (C2317231FgM) aLambdaS575S0200000_50.l1;
        c2317231FgM2.LJIILLIIL.LJJJ.LIZJ(c2317231FgM2.LJIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ReadUpdateTagTask readUpdateTagTask = (ReadUpdateTagTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = readUpdateTagTask.LJIIIZ.LJJJ.LIZ(readUpdateTagTask.LJIIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        ReadUpdateTagTask readUpdateTagTask2 = (ReadUpdateTagTask) aLambdaS575S0200000_50.l1;
        readUpdateTagTask2.LJIIIZ.LJJJ.LIZJ(readUpdateTagTask2.LJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ReadUpdateTagTask readUpdateTagTask = (ReadUpdateTagTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = readUpdateTagTask.LJIIIZ.LJJJ.LIZ(readUpdateTagTask.LJIIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((HashMap) aLambdaS575S0200000_50.l0);
        }
        ReadUpdateTagTask readUpdateTagTask2 = (ReadUpdateTagTask) aLambdaS575S0200000_50.l1;
        readUpdateTagTask2.LJIIIZ.LJJJ.LIZJ(readUpdateTagTask2.LJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        WriteUpdateTagTask writeUpdateTagTask = (WriteUpdateTagTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = writeUpdateTagTask.LJIIIZ.LJJJ.LIZ(writeUpdateTagTask.LJIIJ);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        WriteUpdateTagTask writeUpdateTagTask2 = (WriteUpdateTagTask) aLambdaS575S0200000_50.l1;
        writeUpdateTagTask2.LJIIIZ.LJJJ.LIZJ(writeUpdateTagTask2.LJIIJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[模型][下载][");
        sb.append((Object) ((FetchModelTask) aLambdaS575S0200000_50.l1).LJIILL);
        sb.append("][网络无法访问][");
        sb.append((ArrayList) aLambdaS575S0200000_50.l0);
        sb.append(".toList()]");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZIZ("JKL", strRelease, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SampleMachine onLoop event can't find config(");
        sb.append(((AbstractC2269791Dm2) aLambdaS575S0200000_50.l1).getClass().getSimpleName());
        sb.append(')');
        com.bytedance.android.bst.api.ext.ExtKt.LIZ(StringBuilderCache.release(sb), new ALambdaS881S0100000_50(aLambdaS575S0200000_50, 36));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C1F1Y c1f1yLJIL = ((C0E62) aLambdaS575S0200000_50.l0).LJIL();
        if (c1f1yLJIL != null) {
            c1f1yLJIL.onEventFinish((C0E62) aLambdaS575S0200000_50.l0);
        }
        InterfaceC363500E6v interfaceC363500E6v = ((C0E62) aLambdaS575S0200000_50.l0).LJIILIIL().LJII;
        if (interfaceC363500E6v != null) {
            interfaceC363500E6v.onEventFinish((C0E62) aLambdaS575S0200000_50.l0);
        }
        ((YataEventCenterV1$addEventInMain$1) aLambdaS575S0200000_50.l1).LIZLLL.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleChain start execute event=");
        sb.append(((C363060E5d) aLambdaS575S0200000_50.l0).LJIIJ());
        sb.append(", trigger=");
        sb.append(((C0E62) aLambdaS575S0200000_50.l1).LJIJ());
        sb.append(", renderNodeKey=");
        sb.append(((C0E62) aLambdaS575S0200000_50.l1).LJIJJ());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        CKNetworkTask cKNetworkTask = (CKNetworkTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = cKNetworkTask.LJIIJJI.LIZ(cKNetworkTask.LJIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        CKNetworkTask cKNetworkTask2 = (CKNetworkTask) aLambdaS575S0200000_50.l1;
        cKNetworkTask2.LJIIJJI.LIZJ(cKNetworkTask2.LJIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        CKNetworkTask cKNetworkTask = (CKNetworkTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = cKNetworkTask.LJIIJJI.LIZ(cKNetworkTask.LJIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess(aLambdaS575S0200000_50.l0);
        }
        CKNetworkTask cKNetworkTask2 = (CKNetworkTask) aLambdaS575S0200000_50.l1;
        cKNetworkTask2.LJIIJJI.LIZJ(cKNetworkTask2.LJIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        LiveLifeEngineHelper liveLifeEngineHelper = (LiveLifeEngineHelper) aLambdaS575S0200000_50.l1;
        if (liveLifeEngineHelper.LIZ == null) {
            ((InterfaceC2320731Fm0) LiveLifeSaaSUtil.LJIILJJIL.getValue()).LIZLLL(new ALambdaS934S0100000_50(liveLifeEngineHelper, 101));
        }
        LiveLifeEngineHelper liveLifeEngineHelper2 = (LiveLifeEngineHelper) aLambdaS575S0200000_50.l1;
        liveLifeEngineHelper2.getClass();
        ((InterfaceC2320731Fm0) LiveLifeSaaSUtil.LJIILJJIL.getValue()).LIZJ(new ALambdaS934S0100000_50(liveLifeEngineHelper2, 100));
        ((Function0) aLambdaS575S0200000_50.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        boolean z;
        Integer num;
        if ((C2305571F6i.LIZ() & 16) != 0 && (num = ((C1F6O) aLambdaS575S0200000_50.l1).d.get(((INitaView) aLambdaS575S0200000_50.l0).viewTag())) != null && num.intValue() == 2) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        String json = ((InterfaceC2326081Fud) aLambdaS575S0200000_50.l0).toJson(((HistoryMsgAIMiddleware) aLambdaS575S0200000_50.l1).LJIIIIZZ());
        C2324781FsX.LIZ("HistoryAIMsgMiddleware", json);
        ((HistoryMsgAIMiddleware) aLambdaS575S0200000_50.l1).LJI.LIZJ().LJI(((InterfaceC2326081Fud) aLambdaS575S0200000_50.l0).getId(), json);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Fragment fragment = ((SystemAIMsgMiddleware) aLambdaS575S0200000_50.l1).LIZJ;
        final InterfaceC2325711Fu2 neiApi = (InterfaceC2325711Fu2) aLambdaS575S0200000_50.l0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(neiApi, "neiApi");
        return (C2325981FuT) ViewModelProviders.of(fragment, new ViewModelProvider.NewInstanceFactory() { // from class: X.1FuU
            @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (Intrinsics.areEqual(modelClass, C2325981FuT.class)) {
                    return new C2325981FuT(neiApi);
                }
                return (T) super.create(modelClass);
            }
        }).get(C2325981FuT.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ReceiveWelcomeViewBinder receiveWelcomeViewBinder = (ReceiveWelcomeViewBinder) aLambdaS575S0200000_50.l0;
        SlcRenderContext slcRenderContext = receiveWelcomeViewBinder.LIZ;
        if (slcRenderContext != null) {
            ReceiveWelcomeViewBinder.ViewHolder viewHolder = (ReceiveWelcomeViewBinder.ViewHolder) aLambdaS575S0200000_50.l1;
            C2324061FrN c2324061FrN = new C2324061FrN(slcRenderContext, receiveWelcomeViewBinder.LIZIZ, receiveWelcomeViewBinder.LIZJ);
            ViewGroup viewGroup = viewHolder.d;
            Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getContent$p(...)");
            return c2324061FrN.LIZJ(viewGroup);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Fragment fragment = ((SystemMsgMiddleware) aLambdaS575S0200000_50.l1).LIZJ;
        final InterfaceC2325711Fu2 neiApi = (InterfaceC2325711Fu2) aLambdaS575S0200000_50.l0;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(neiApi, "neiApi");
        return (C2326011FuW) ViewModelProviders.of(fragment, new ViewModelProvider.NewInstanceFactory() { // from class: X.1FuV
            @Override // androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
            public final <T extends ViewModel> T create(Class<T> modelClass) {
                Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                if (Intrinsics.areEqual(modelClass, C2326011FuW.class)) {
                    return new C2326011FuW(neiApi);
                }
                return (T) super.create(modelClass);
            }
        }).get(C2326011FuW.class);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        C2317371Fga.LIZLLL(true);
        DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
        String[] strArr = (String[]) aLambdaS575S0200000_50.l1;
        final IAVEffectService.IAVEffectReadyCallback iAVEffectReadyCallback = (IAVEffectService.IAVEffectReadyCallback) aLambdaS575S0200000_50.l0;
        downloadableModelSupport.fetchResourcesNeededByRequirements(strArr, new IFetchModelListener() { // from class: X.1FJm
            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onFailed(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                IAVEffectService.IAVEffectReadyCallback<String[]> iAVEffectReadyCallback2 = iAVEffectReadyCallback;
                if (iAVEffectReadyCallback2 != null) {
                    iAVEffectReadyCallback2.finish(null);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.IFetchModelListener
            public final void onSuccess(String[] requirements) {
                Intrinsics.checkNotNullParameter(requirements, "requirements");
                IAVEffectService.IAVEffectReadyCallback<String[]> iAVEffectReadyCallback2 = iAVEffectReadyCallback;
                if (iAVEffectReadyCallback2 != null) {
                    iAVEffectReadyCallback2.finish(requirements);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Map<String, Object> map;
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        C2307681FEl c2307681FEl = (C2307681FEl) aLambdaS575S0200000_50.l1;
        String str = c2307681FEl.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c2307681FEl.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c2307681FEl.LIZJ;
        C853280XSp c853280XSp = (C853280XSp) aLambdaS575S0200000_50.l0;
        if (c853280XSp != null) {
            map = c853280XSp.LIZ;
        } else {
            map = null;
        }
        HomepageGuideComponentMobHelper.LIZLLL(str, str3, "deformation_lottie", str4, null, null, map);
        C2307681FEl c2307681FEl2 = (C2307681FEl) aLambdaS575S0200000_50.l1;
        String str5 = c2307681FEl2.LIZJ;
        String str6 = c2307681FEl2.LJIIIIZZ;
        if (str6 != null) {
            str2 = str6;
        }
        HomeTabLottieMobHelper.LIZ(str5, str2, c2307681FEl2.LIZ, "bottom_tab", HomeTabLottieMobHelper.LottieError.SUCCESS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        ((com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper) aLambdaS575S0200000_50.l1).LIZJ();
        com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper liveLifeEngineHelper = (com.ss.android.ugc.aweme.live.dsl.LiveLifeEngineHelper) aLambdaS575S0200000_50.l1;
        liveLifeEngineHelper.getClass();
        C2320431FlW c2320431FlWLIZIZ = Hive.INSTANCE.loadService(IGXEngineRegisterCenter.class).LIZIZ(true);
        c2320431FlWLIZIZ.addOnSuccess(new C2320711Fly(liveLifeEngineHelper));
        c2320431FlWLIZIZ.LIZJ();
        ((Function0) aLambdaS575S0200000_50.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Object obj;
        Map map = (Map) aLambdaS575S0200000_50.l0;
        String str = null;
        if (map != null) {
            obj = map.get("shelf_id");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, C1GAC.LIZ(((GoodsShelvesListFragment) aLambdaS575S0200000_50.l1).r).toString())) {
            Object obj2 = ((Map) aLambdaS575S0200000_50.l0).get("product_id");
            GoodsShelvesListFragment goodsShelvesListFragment = (GoodsShelvesListFragment) aLambdaS575S0200000_50.l1;
            if (obj2 instanceof String) {
                str = (String) obj2;
            }
            goodsShelvesListFragment.BV(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Object obj;
        Map map = (Map) aLambdaS575S0200000_50.l0;
        String str = null;
        if (map != null) {
            obj = map.get("shelf_id");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, C1GAC.LIZ(((GoodsShelvesPagingFragment) aLambdaS575S0200000_50.l1).n).toString())) {
            Object obj2 = ((Map) aLambdaS575S0200000_50.l0).get("product_id");
            GoodsShelvesPagingFragment goodsShelvesPagingFragment = (GoodsShelvesPagingFragment) aLambdaS575S0200000_50.l1;
            if (obj2 instanceof String) {
                str = (String) obj2;
            }
            goodsShelvesPagingFragment.BV(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        try {
            return FastJSONObject.anyToJSONObject((Gson) ((PluginTraceService) aLambdaS575S0200000_50.l0).LIZIZ.getValue(), ((PluginTraceService.TraceRecorder) aLambdaS575S0200000_50.l1).LIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.tra2.PluginTraceService$TraceRecorder$chainJson$2", "inv1", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        if (((C1F9G) aLambdaS575S0200000_50.l1).LJFF.LJIJI((Effect) aLambdaS575S0200000_50.l0)) {
            ((C1F9G) aLambdaS575S0200000_50.l1).LJ((Effect) aLambdaS575S0200000_50.l0);
        } else {
            final C1F9G c1f9g = (C1F9G) aLambdaS575S0200000_50.l1;
            Effect effect = (Effect) aLambdaS575S0200000_50.l0;
            C0GDR c0gdr = c1f9g.LJFF;
            c1f9g.LJI.d("download befview sticker");
            c0gdr.LJJJLZIJ(effect, new IFetchEffectListener() { // from class: X.1F9F
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onStart(Effect effect2) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(Effect effect2) {
                    Effect effect3 = effect2;
                    if (effect3 != null) {
                        c1f9g.LJ(effect3);
                    } else {
                        c1f9g.LIZLLL(new com.ss.android.ugc.effectmanager.common.task.ExceptionResult(90001), "download befview sticker failed 1");
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                public final void onFail(Effect effect2, com.ss.android.ugc.effectmanager.common.task.ExceptionResult e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    c1f9g.LIZLLL(e, "download befview sticker failed 2");
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Boolean boolValueOf;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0RWK c0rwkLJIIJ;
        InterfaceC700130RRo interfaceC700130RRo = ((BaseStickerSourceManager) aLambdaS575S0200000_50.l1).LJFF;
        if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0rwkLJIIJ = iStickerRepositoryLJJIJIIJIL.LJIIJ()) != null) {
            boolValueOf = Boolean.valueOf(c0rwkLJIIJ.LIZIZ((Effect) aLambdaS575S0200000_50.l0, true));
        } else {
            boolValueOf = null;
        }
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            ((BaseStickerSourceManager) aLambdaS575S0200000_50.l1).LIZJ.LJJJJJL.invoke((Effect) aLambdaS575S0200000_50.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Context context = (Context) aLambdaS575S0200000_50.l0;
        TagStickerPanel tagStickerPanel = (TagStickerPanel) aLambdaS575S0200000_50.l1;
        TagStickerController tagStickerController = tagStickerPanel.a;
        C743150Syk config = tagStickerPanel.b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagStickerController, "tagStickerController");
        Intrinsics.checkNotNullParameter(config, "config");
        return new C1G4H(context, tagStickerController, config);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        View view;
        WeakReference<View> weakReference = ((BSTNode) aLambdaS575S0200000_50.l1).LJII;
        if (weakReference != null && (view = weakReference.get()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("曝光:");
            sb.append(((ExposureComputeResult) aLambdaS575S0200000_50.l0).getExposurePercent());
            view.setTag(R.id.cb0, StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        String string;
        if (Intrinsics.areEqual(((RecyclerView) aLambdaS575S0200000_50.l0).getAdapter(), ((InfiniCameraPositionTagContainerView) aLambdaS575S0200000_50.l1).n)) {
            InfiniCameraPositionTagContainerView infiniCameraPositionTagContainerView = (InfiniCameraPositionTagContainerView) aLambdaS575S0200000_50.l1;
            Editable text = infiniCameraPositionTagContainerView.c.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            infiniCameraPositionTagContainerView.LJ(string, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        int[] iArr = ((HashTagExtraStyleFetcher) aLambdaS575S0200000_50.l1).LIZJ.LIZJ;
        if (iArr == null) {
            return new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS575S0200000_50.l0).getResources(), R.color.__res_0x7f060549), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS575S0200000_50.l0).getResources(), R.color.__res_0x7f06054a), 0};
        }
        return iArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        int[] iArr = ((MentionExtraStyleFetcher) aLambdaS575S0200000_50.l1).LIZJ.LIZJ;
        if (iArr == null) {
            return new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS575S0200000_50.l0).getResources(), R.color.__res_0x7f060550), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(((Context) aLambdaS575S0200000_50.l0).getResources(), R.color.__res_0x7f060552), 0};
        }
        return iArr;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        BaseNetworkTask baseNetworkTask = (BaseNetworkTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = baseNetworkTask.LJIIJJI.LIZ(baseNetworkTask.LJIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        BaseNetworkTask baseNetworkTask2 = (BaseNetworkTask) aLambdaS575S0200000_50.l1;
        baseNetworkTask2.LJIIJJI.LIZJ(baseNetworkTask2.LJIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        BaseNetworkTask baseNetworkTask = (BaseNetworkTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = baseNetworkTask.LJIIJJI.LIZ(baseNetworkTask.LJIIL);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess(aLambdaS575S0200000_50.l0);
        }
        BaseNetworkTask baseNetworkTask2 = (BaseNetworkTask) aLambdaS575S0200000_50.l1;
        baseNetworkTask2.LJIIJJI.LIZJ(baseNetworkTask2.LJIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2315321FdH c2315321FdH = (C2315321FdH) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = c2315321FdH.LJIIIZ.LJJJ.LIZ(c2315321FdH.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(((C2315321FdH) aLambdaS575S0200000_50.l1).LJIIJ, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        C2315321FdH c2315321FdH2 = (C2315321FdH) aLambdaS575S0200000_50.l1;
        c2315321FdH2.LJIIIZ.LJJJ.LIZJ(c2315321FdH2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2315321FdH c2315321FdH = (C2315321FdH) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = c2315321FdH.LJIIIZ.LJJJ.LIZ(c2315321FdH.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((List) aLambdaS575S0200000_50.l0);
        }
        C2315321FdH c2315321FdH2 = (C2315321FdH) aLambdaS575S0200000_50.l1;
        c2315321FdH2.LJIIIZ.LJJJ.LIZJ(c2315321FdH2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        DownloadProviderEffectTask downloadProviderEffectTask = (DownloadProviderEffectTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadProviderEffectTask.LJIIIZ.LJJJ.LIZ(downloadProviderEffectTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(((DownloadProviderEffectTask) aLambdaS575S0200000_50.l1).LJIIJ, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        DownloadProviderEffectTask downloadProviderEffectTask2 = (DownloadProviderEffectTask) aLambdaS575S0200000_50.l1;
        downloadProviderEffectTask2.LJIIIZ.LJJJ.LIZJ(downloadProviderEffectTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        DownloadProviderEffectTask downloadProviderEffectTask = (DownloadProviderEffectTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadProviderEffectTask.LJIIIZ.LJJJ.LIZ(downloadProviderEffectTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((ProviderEffect) aLambdaS575S0200000_50.l0);
        }
        DownloadProviderEffectTask downloadProviderEffectTask2 = (DownloadProviderEffectTask) aLambdaS575S0200000_50.l1;
        downloadProviderEffectTask2.LJIIIZ.LJJJ.LIZJ(downloadProviderEffectTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchCategoryEffectCacheTask fetchCategoryEffectCacheTask = (FetchCategoryEffectCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchCategoryEffectCacheTask.LJIIIZ.LJJJ.LIZ(fetchCategoryEffectCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchCategoryEffectCacheTask fetchCategoryEffectCacheTask2 = (FetchCategoryEffectCacheTask) aLambdaS575S0200000_50.l1;
        fetchCategoryEffectCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchCategoryEffectCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchCategoryEffectCacheTask fetchCategoryEffectCacheTask = (FetchCategoryEffectCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchCategoryEffectCacheTask.LJIIIZ.LJJJ.LIZ(fetchCategoryEffectCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((CategoryPageModel) aLambdaS575S0200000_50.l0);
        }
        FetchCategoryEffectCacheTask fetchCategoryEffectCacheTask2 = (FetchCategoryEffectCacheTask) aLambdaS575S0200000_50.l1;
        fetchCategoryEffectCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchCategoryEffectCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchCategoryInfoCacheTask fetchCategoryInfoCacheTask = (FetchCategoryInfoCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchCategoryInfoCacheTask.LJIIIZ.LJJJ.LIZ(fetchCategoryInfoCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchCategoryInfoCacheTask fetchCategoryInfoCacheTask2 = (FetchCategoryInfoCacheTask) aLambdaS575S0200000_50.l1;
        fetchCategoryInfoCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchCategoryInfoCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchCategoryInfoCacheTask fetchCategoryInfoCacheTask = (FetchCategoryInfoCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchCategoryInfoCacheTask.LJIIIZ.LJJJ.LIZ(fetchCategoryInfoCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess((CategoryInfoModelList) aLambdaS575S0200000_50.l0);
        }
        FetchCategoryInfoCacheTask fetchCategoryInfoCacheTask2 = (FetchCategoryInfoCacheTask) aLambdaS575S0200000_50.l1;
        fetchCategoryInfoCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchCategoryInfoCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        FetchCategoryPagingEffectCacheTask fetchCategoryPagingEffectCacheTask = (FetchCategoryPagingEffectCacheTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = fetchCategoryPagingEffectCacheTask.LJIIIZ.LJJJ.LIZ(fetchCategoryPagingEffectCacheTask.LJIIJJI);
        if (iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(null, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        FetchCategoryPagingEffectCacheTask fetchCategoryPagingEffectCacheTask2 = (FetchCategoryPagingEffectCacheTask) aLambdaS575S0200000_50.l1;
        fetchCategoryPagingEffectCacheTask2.LJIIIZ.LJJJ.LIZJ(fetchCategoryPagingEffectCacheTask2.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        String strOptString;
        String event = ((EventModelV1) aLambdaS575S0200000_50.l0).getEvent();
        if (event != null) {
            Lazy lazy = SettingsManager.LIZ;
            if (SettingsManager.LIZJ.LIZ().LIZIZ().contains(event)) {
                boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(event, "bst", false, 2, null);
                JSONObject ext_json = ((EventModelV1) aLambdaS575S0200000_50.l0).getExt_json();
                if (ext_json != null && (((strOptString = ext_json.optString("btm")) != null || (strOptString = ext_json.optString("btm_id")) != null) && strOptString.length() != 0)) {
                    Iterator it = ((ArrayList) ((AlogUploadService) aLambdaS575S0200000_50.l1).LIZJ).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (StringsKt__StringsJVMKt.startsWith$default(strOptString, (String) it.next(), false, 2, null)) {
                            ((ArrayList) ((AlogUploadService) aLambdaS575S0200000_50.l1).LIZIZ).add(new AlogUploadService.AppLogEvent(strOptString, zEndsWith$default));
                            break;
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1F2v, android.view.ViewTreeObserver$OnWindowFocusChangeListener] */
    public static /* bridge */ /* synthetic */ Object invoke$12(final ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        PipelineManager$monitorWindowOfSubPipeline$1 pipelineManager$monitorWindowOfSubPipeline$1 = (PipelineManager$monitorWindowOfSubPipeline$1) aLambdaS575S0200000_50.l1;
        ?? r1 = new ViewTreeObserver.OnWindowFocusChangeListener() { // from class: X.1F2v
            @Override // android.view.ViewTreeObserver.OnWindowFocusChangeListener
            public final void onWindowFocusChanged(boolean z) {
                if (z) {
                    PipelineManager$monitorWindowOfSubPipeline$1 pipelineManager$monitorWindowOfSubPipeline$12 = (PipelineManager$monitorWindowOfSubPipeline$1) this.a.l1;
                    pipelineManager$monitorWindowOfSubPipeline$12.LIZJ.LJIIIIZZ(pipelineManager$monitorWindowOfSubPipeline$12.LIZLLL);
                    return;
                }
                PipelineManager$monitorWindowOfSubPipeline$1 pipelineManager$monitorWindowOfSubPipeline$13 = (PipelineManager$monitorWindowOfSubPipeline$1) this.a.l1;
                PipelineManager pipelineManager = pipelineManager$monitorWindowOfSubPipeline$13.LIZJ;
                Pipeline pipeline = pipelineManager$monitorWindowOfSubPipeline$13.LIZLLL;
                pipelineManager.getClass();
                if (!pipeline.LJIJ || !pipeline.LJIJI) {
                    return;
                }
                pipeline.LJII();
            }
        };
        pipelineManager$monitorWindowOfSubPipeline$1.LIZIZ = r1;
        ((ViewTreeObserver) aLambdaS575S0200000_50.l0).addOnWindowFocusChangeListener(r1);
        View view = ((PipelineManager$monitorWindowOfSubPipeline$1) aLambdaS575S0200000_50.l1).LIZLLL.LIZIZ;
        if (view != null && view.hasWindowFocus()) {
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(57));
            ViewTreeObserverOnWindowFocusChangeListenerC2304661F2v viewTreeObserverOnWindowFocusChangeListenerC2304661F2v = ((PipelineManager$monitorWindowOfSubPipeline$1) aLambdaS575S0200000_50.l1).LIZIZ;
            if (viewTreeObserverOnWindowFocusChangeListenerC2304661F2v != null) {
                viewTreeObserverOnWindowFocusChangeListenerC2304661F2v.onWindowFocusChanged(true);
                return Unit.INSTANCE;
            }
            return null;
        }
        com.bytedance.android.bst.api.ext.ExtKt.LIZJ("PipelineManager", AFLambdaS348S0000000_50.get$arr$(58));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Object objCreateFailure;
        try {
            ExtKt.LJ(new ALambdaS881S0100000_50(aLambdaS575S0200000_50, 37));
            ViewTreeTravel viewTreeTravel = (ViewTreeTravel) aLambdaS575S0200000_50.l1;
            C2304551F2k c2304551F2k = (C2304551F2k) aLambdaS575S0200000_50.l0;
            viewTreeTravel.getClass();
            ExtKt.LJ(new ALambdaS575S0200000_50(ViewTreeTravel.LIZIZ(c2304551F2k), aLambdaS575S0200000_50, 14));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bst.im.pip1.ViewTreeTravel$startTravel$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ("ViewTreeTravel", new ALambdaS833S0100000_2(thM1869exceptionOrNullimpl, 3));
            ExtKt.LIZ(new ALambdaS881S0100000_50(thM1869exceptionOrNullimpl, 38));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        EventState eventState;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleEvent finish, eventType=");
        sb.append(((ALambdaS34S1400000_7) ((ALambdaS891S0100000_7) aLambdaS575S0200000_50.l1).l0).s0);
        sb.append(", trigger=");
        sb.append(((C0E62) ((ALambdaS34S1400000_7) ((ALambdaS891S0100000_7) aLambdaS575S0200000_50.l1).l0).l2).LJIJ());
        sb.append(", nodeKey=");
        sb.append(((C0E62) ((ALambdaS34S1400000_7) ((ALambdaS891S0100000_7) aLambdaS575S0200000_50.l1).l0).l2).LJIJJ());
        sb.append(", result.state=");
        C0E66 c0e66 = (C0E66) aLambdaS575S0200000_50.l0;
        Boolean boolValueOf = null;
        if (c0e66 != null) {
            eventState = c0e66.LIZ;
        } else {
            eventState = null;
        }
        sb.append(eventState);
        sb.append("  isBreakNext=");
        C0E66 c0e662 = (C0E66) aLambdaS575S0200000_50.l0;
        if (c0e662 != null) {
            boolValueOf = Boolean.valueOf(c0e662.LIZIZ);
        }
        sb.append(boolValueOf);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        String str = ((C717220Ry1) aLambdaS575S0200000_50.l0).LIZ;
        if (str != null && !TextUtils.equals(str, ((EffectPlatformProvider) aLambdaS575S0200000_50.l1).LIZ)) {
            EffectConfig.Builder builderLIZ = ((EffectPlatformProvider) aLambdaS575S0200000_50.l1).LIZ();
            C717220Ry1 c717220Ry1 = (C717220Ry1) aLambdaS575S0200000_50.l0;
            String accessKey = c717220Ry1.LIZ;
            Intrinsics.checkNotNull(accessKey);
            builderLIZ.getClass();
            Intrinsics.checkNotNullParameter(accessKey, "accessKey");
            builderLIZ.LIZ = accessKey;
            String str2 = c717220Ry1.LIZIZ;
            if (str2 == null) {
                str2 = "6.1.0";
            }
            builderLIZ.appVersion(str2);
            builderLIZ.appID(c717220Ry1.LIZJ);
            return new EffectPlatform(builderLIZ.build());
        }
        return (EffectPlatform) ((EffectPlatformProvider) aLambdaS575S0200000_50.l1).LIZLLL.getValue();
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Integer num;
        int iIntValue;
        Map map = (Map) aLambdaS575S0200000_50.l0;
        Object obj = null;
        if (map != null) {
            obj = map.get("shelf_id");
        }
        if (Intrinsics.areEqual(obj, C1GAC.LIZ(((LiveLocalLifeGoodsAdapter) aLambdaS575S0200000_50.l1).f11038m).toString())) {
            Object obj2 = ((Map) aLambdaS575S0200000_50.l0).get("refresh_index");
            if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null && (iIntValue = num.intValue()) >= 0) {
                ((LiveLocalLifeGoodsAdapter) aLambdaS575S0200000_50.l1).notifyItemChanged(iIntValue);
            } else {
                ((LiveLocalLifeGoodsAdapter) aLambdaS575S0200000_50.l1).LLLLLJLJLL();
                ((LiveLocalLifeGoodsAdapter) aLambdaS575S0200000_50.l1).notifyDataSetChanged();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        boolean z;
        try {
            PluginTraceService.TraceRecorder<?> traceRecorder = ((PluginTraceService.TraceRecorder) aLambdaS575S0200000_50.l0).LIZJ;
            if (traceRecorder != null) {
                Object value = traceRecorder.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                String str = (String) value;
                if (str != null) {
                    if ((C01RJ.LIZ() & 8) != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        str = null;
                    }
                    if (str != null) {
                        return str;
                    }
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis());
            sb.append(((PluginTraceService) aLambdaS575S0200000_50.l1).LIZ.incrementAndGet());
            String str2 = ((PluginTraceService.TraceRecorder) aLambdaS575S0200000_50.l0).LIZIZ;
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            return Md5Utils.hexDigest(sb.toString());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.tra2.PluginTraceService$TraceRecorder$traceId$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            return "trace_id_error";
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        MemoryInfo memory;
        long j;
        ActivityManager activityManager;
        C2311191FRy c2311191FRy = ((AVPerfInfo) aLambdaS575S0200000_50.l1).LIZLLL;
        Context contextLIZIZ = AVPerfMonitorUtils.LIZIZ();
        if (contextLIZIZ == null) {
            memory = new MemoryInfo();
        } else {
            memory = PerfCollectUtils.getMemory(contextLIZIZ);
            Intrinsics.checkNotNullExpressionValue(memory, "getMemory(...)");
        }
        c2311191FRy.LIZ = memory;
        Context contextLIZIZ2 = AVPerfMonitorUtils.LIZIZ();
        ActivityManager.MemoryInfo memoryInfo = null;
        if (contextLIZIZ2 != null) {
            Object systemService = contextLIZIZ2.getSystemService("activity");
            if ((systemService instanceof ActivityManager) && (activityManager = (ActivityManager) systemService) != null) {
                memoryInfo = new ActivityManager.MemoryInfo();
                try {
                    activityManager.getMemoryInfo(memoryInfo);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pe.mon.avp1", "gacmem2i", "java/lang/Exception", ProfileManager.VERSION);
                    C1DSV.LIZIZ(O.C("[AVPerfBaseMonitor:getActivityMemoryInfo] ", e.getMessage()));
                }
            }
        }
        C2311191FRy c2311191FRy2 = ((AVPerfInfo) aLambdaS575S0200000_50.l1).LIZLLL;
        long j2 = -1;
        if (memoryInfo != null) {
            j = memoryInfo.availMem;
        } else {
            j = -1;
        }
        c2311191FRy2.LIZIZ = j;
        if (memoryInfo != null) {
            j2 = memoryInfo.totalMem;
        }
        c2311191FRy2.LIZJ = j2;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$53(kotlin.jvm.internal.ALambdaS575S0200000_50 r6) {
        /*
            java.lang.Object r5 = r6.l1
            com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo r5 = (com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo) r5
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor r0 = (com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor) r0
            r0.getClass()
            android.content.Context r1 = com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerfMonitorUtils.LIZIZ()     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L37
            java.lang.String r0 = "power"
            java.lang.Object r1 = r1.getSystemService(r0)     // Catch: java.lang.Throwable -> L24
            boolean r0 = r1 instanceof android.os.PowerManager     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L37
            android.os.PowerManager r1 = (android.os.PowerManager) r1     // Catch: java.lang.Throwable -> L24
            if (r1 == 0) goto L37
            boolean r0 = r1.isPowerSaveMode()     // Catch: java.lang.Throwable -> L24
            goto L38
        L24:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.pe.mon.avp1"
            java.lang.String r0 = "ispowsamod1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L37:
            r0 = 0
        L38:
            r5.LJ = r0
            java.lang.Object r1 = r6.l1
            com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo r1 = (com.ss.android.ugc.aweme.shortvideo.performance.entity.AVPerfInfo) r1
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor r0 = (com.ss.android.ugc.aweme.shortvideo.performance.monitor.AVPerfBaseMonitor) r0
            kotlin.Lazy r0 = r0.LIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.tools.monitor.battery.AVBatteryManager r0 = (com.ss.android.ugc.tools.monitor.battery.AVBatteryManager) r0
            X.0Htf r0 = r0.LIZ()
            r1.LJFF = r0
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS575S0200000_50.invoke$53(kotlin.jvm.internal.ALambdaS575S0200000_50):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        UniversalPendantManager universalPendantManager = (UniversalPendantManager) aLambdaS575S0200000_50.l1;
        C1FPK c1fpk = universalPendantManager.d;
        String aid = null;
        if (c1fpk == null) {
            return null;
        }
        Aweme aweme = (Aweme) aLambdaS575S0200000_50.l0;
        C1FQ9 c1fq9 = universalPendantManager.f12748t;
        FragmentActivity context = universalPendantManager.a;
        View content = c1fpk.getContent();
        Intrinsics.checkNotNullExpressionValue(content, "<get-content>(...)");
        if (aweme != null) {
            aid = aweme.getAid();
        }
        c1fq9.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11669d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (c1fq9.LIZ(context) && !Intrinsics.areEqual(aid, c1fq9.LIZIZ)) {
            C836280WkZ c836280WkZ = new C836280WkZ(context, string, content);
            c1fq9.LIZ = c836280WkZ;
            C836280WkZ.LIZIZ(c836280WkZ);
            c1fq9.LIZIZ = aid;
            Keva keva = c1fq9.LIZJ;
            keva.storeInt("REMINDED_POPUP_SHOWED_TIME", keva.getInt("REMINDED_POPUP_SHOWED_TIME", 0) + 1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        List<SlipEffect> list = (List) aLambdaS575S0200000_50.l0;
        BaseStickerSourceManager baseStickerSourceManager = (BaseStickerSourceManager) aLambdaS575S0200000_50.l1;
        for (SlipEffect slipEffect : list) {
            if (slipEffect instanceof SlipEffect.SlipHotEffect) {
                baseStickerSourceManager.LJJIIZI(((SlipEffect.SlipHotEffect) slipEffect).LIZ);
            } else if (slipEffect instanceof C2301281Evj) {
                baseStickerSourceManager.LJJIIZI(((C2301281Evj) slipEffect).LIZ);
            } else {
                if (slipEffect instanceof C2301241Evf) {
                    C2301241Evf c2301241Evf = (C2301241Evf) slipEffect;
                    Effect effect = c2301241Evf.LIZ;
                    if ((effect instanceof ImageEffect) || GenericTemplateExtKt.isGenericTemplate(effect)) {
                        baseStickerSourceManager.LJJIIZI(c2301241Evf.LIZ);
                    }
                }
                if (slipEffect instanceof C2301251Evg) {
                    baseStickerSourceManager.LJJIIZI(((C2301251Evg) slipEffect).LIZ);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        String str;
        C689040Qtf<Boolean> c689040Qtf = ((UploadPicStickerARPresenter) aLambdaS575S0200000_50.l1).n;
        if (c689040Qtf != null && Intrinsics.areEqual(c689040Qtf.getValue(), Boolean.FALSE)) {
            UploadPicStickerARPresenter uploadPicStickerARPresenter = (UploadPicStickerARPresenter) aLambdaS575S0200000_50.l1;
            uploadPicStickerARPresenter.n.observe(uploadPicStickerARPresenter.d, new AObjectS357S0200000_50(uploadPicStickerARPresenter, (List) aLambdaS575S0200000_50.l0, 2));
        } else {
            UploadPicStickerARPresenter uploadPicStickerARPresenter2 = (UploadPicStickerARPresenter) aLambdaS575S0200000_50.l1;
            List list = (List) aLambdaS575S0200000_50.l0;
            if (C0RQX.LJIL(uploadPicStickerARPresenter2.T)) {
                str = "pitaya_use_sticker";
            } else {
                str = null;
            }
            uploadPicStickerARPresenter2.LJIIL(str, list);
            UploadPicStickerARPresenter uploadPicStickerARPresenter3 = (UploadPicStickerARPresenter) aLambdaS575S0200000_50.l1;
            List list2 = (List) aLambdaS575S0200000_50.l0;
            EffectSdkInfo effectSdkInfo = uploadPicStickerARPresenter3.P0;
            if (effectSdkInfo != null && effectSdkInfo.LIZIZ) {
                ThreadExtensionKt.LIZLLL(2000L, new ALambdaS575S0200000_50(uploadPicStickerARPresenter3, (UploadPicStickerARPresenter) list2, (List<MediaData>) 66));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Context context = (Context) aLambdaS575S0200000_50.l0;
        C1340550ksc c1340550ksc = C1340550ksc.LIZ;
        String createPageSchema = CameraPositionConfig.INSTANCE.getConfig().getCreatePageSchema();
        HashMap map = new HashMap();
        C2313271FZy c2313271FZy = (C2313271FZy) aLambdaS575S0200000_50.l1;
        map.put("creation_id", c2313271FZy.LIZ);
        map.put("pic_id", c2313271FZy.LIZIZ);
        C1881870yxi c1881870yxi = c2313271FZy.LIZJ;
        if (c1881870yxi != null) {
            map.put("shoot_position_cover_path", c1881870yxi.LIZ);
            map.put("cover_height", String.valueOf(c1881870yxi.LIZJ));
            map.put("cover_width", String.valueOf(c1881870yxi.LIZIZ));
        }
        map.put("track_info", GsonUtil.toJson(c2313271FZy.LIZLLL));
        c1340550ksc.getClass();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, C1340550ksc.LJ(createPageSchema, map));
        smartRouteBuildRoute.withAnimation(R.anim.bottom_in, 0);
        smartRouteBuildRoute.open();
        CreativeMonitorExperiment.LJII("click_create_shoot_position_entrance", new ALambdaS934S0100000_50((C2313271FZy) aLambdaS575S0200000_50.l1, 258));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        Pair[] pairArr = new Pair[2];
        String stringExtra = ((C1FHH) aLambdaS575S0200000_50.l0).LIZIZ.getIntent().getStringExtra("dynamic_activity_info");
        if (stringExtra == null) {
            stringExtra = "{}";
        }
        pairArr[0] = TuplesKt.to("activity_source", new JSONObject(stringExtra));
        C1FHL c1fhl = (C1FHL) aLambdaS575S0200000_50.l1;
        C1FHH c1fhh = (C1FHH) aLambdaS575S0200000_50.l0;
        c1fhl.getClass();
        pairArr[1] = TuplesKt.to("trackInfo", C1FHL.LIZIZ(c1fhh));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        companion.getClass();
        return LynxInitDataWrapper.Companion.LIZ(mapMutableMapOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C1FGX c1fgxLIZJ;
        PagerAdapter adapter;
        ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter;
        InterfaceC734580Skv interfaceC734580Skv = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).k;
        if (interfaceC734580Skv != null && (c1fgxLIZJ = interfaceC734580Skv.LIZJ()) != null) {
            ViewPager viewPager = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).f13874Y;
            C1FGF c1fgfLJJ = null;
            if (viewPager != null) {
                adapter = viewPager.getAdapter();
            } else {
                adapter = null;
            }
            C1FGH c1fgh = (C1FGH) adapter;
            Integer num = (Integer) aLambdaS575S0200000_50.l0;
            if (c1fgh != null && (c1fgfLJJ = c1fgh.LJJ(num.intValue())) != null && (readTextPageRecyclerViewAdapter = c1fgfLJJ.o) != null) {
                readTextPageRecyclerViewAdapter.o = -1;
                readTextPageRecyclerViewAdapter.LLLLJI();
            }
            if (c1fgxLIZJ.getHasReadTextAudio() && c1fgfLJJ != null) {
                c1fgfLJJ.LIZ(4, c1fgxLIZJ.getSpeakerID());
                c1fgfLJJ.LIZIZ(c1fgxLIZJ.getSpeakerID());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$81(kotlin.jvm.internal.ALambdaS575S0200000_50 r4) {
        /*
            java.lang.Object r0 = r4.l1
            com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter r0 = (com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter) r0
            com.bytedance.objectcontainer.ObjectContainer r2 = r0.a
            java.lang.Class<X.0GOi> r1 = X.InterfaceC419010GOi.class
            r0 = 0
            java.lang.Object r1 = r2.LJII(r0, r1)
            java.lang.String r0 = "this.get(ALSInternalLazy…ApiComponent::class.java)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0GOi r1 = (X.InterfaceC419010GOi) r1
            java.lang.Class<X.0QtA> r0 = X.InterfaceC688730QtA.class
            X.0Ety r0 = r1.B41(r0)
            X.0QxA r0 = (X.InterfaceC691210QxA) r0
            if (r0 == 0) goto L47
            java.lang.Object r2 = r4.l1
            com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter r2 = (com.ss.android.ugc.gamora.recorder.setting.RecordSettingPanelAdapter) r2
            boolean r1 = r0.sF()
            r0 = 1
            if (r1 != r0) goto L47
            android.content.Context r4 = r2.getContext()
            android.content.Context r3 = r2.getContext()
            java.lang.Object[] r2 = new java.lang.Object[r0]
            java.lang.String r1 = com.ss.android.ugc.aweme.property.ToolsLivePhotoName.LIZ()
            r0 = 0
            r2[r0] = r1
            r0 = 2131841729(0x7f1152c1, float:1.9316774E38)
            java.lang.String r0 = r3.getString(r0, r2)
            com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory.LIZJ(r4, r0)
        L44:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L47:
            java.lang.Object r0 = r4.l0
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            int r0 = r0.getCheckedRadioButtonId()
            r2 = 2131398207(0x7f0a8e3f, float:1.8417205E38)
            r1 = 2131398208(0x7f0a8e40, float:1.8417207E38)
            if (r0 != r1) goto L5f
            java.lang.Object r0 = r4.l0
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r0.check(r2)
            goto L44
        L5f:
            if (r0 != r2) goto L44
            java.lang.Object r0 = r4.l0
            android.widget.RadioGroup r0 = (android.widget.RadioGroup) r0
            r0.check(r1)
            goto L44
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS575S0200000_50.invoke$81(kotlin.jvm.internal.ALambdaS575S0200000_50):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        DownloadEffectTask downloadEffectTask = (DownloadEffectTask) aLambdaS575S0200000_50.l1;
        EffectDownloadManager effectDownloadManager = downloadEffectTask.LJIIJ.LJJIZ;
        Effect effect = downloadEffectTask.LJIIIZ;
        ExceptionResult exceptionResult = (ExceptionResult) aLambdaS575S0200000_50.l0;
        effectDownloadManager.getClass();
        EffectDownloadManager.LIZIZ(effect, exceptionResult);
        DownloadEffectTask downloadEffectTask2 = (DownloadEffectTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadEffectTask2.LJIIJ.LJJJ.LIZ(downloadEffectTask2.LJIIJJI);
        if ((iEffectPlatformBaseListenerLIZ instanceof InterfaceC2315761Fdz) && iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onFail(((DownloadEffectTask) aLambdaS575S0200000_50.l1).LJIIIZ, (ExceptionResult) aLambdaS575S0200000_50.l0);
        }
        if (((ExceptionResult) aLambdaS575S0200000_50.l0).LIZ != 10019) {
            DownloadEffectTask downloadEffectTask3 = (DownloadEffectTask) aLambdaS575S0200000_50.l1;
            downloadEffectTask3.LJIIJ.LJJJ.LIZJ(downloadEffectTask3.LJIIJJI);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        String strExpectedMd5;
        DownloadEffectTask downloadEffectTask = (DownloadEffectTask) aLambdaS575S0200000_50.l1;
        EffectDownloadManager effectDownloadManager = downloadEffectTask.LJIIJ.LJJIZ;
        Effect effect = downloadEffectTask.LJIIIZ;
        effectDownloadManager.getClass();
        if (effect != null && (strExpectedMd5 = EffectKt.expectedMd5(effect)) != null) {
            C2315211Fd6<InterfaceC2315761Fdz> c2315211Fd6 = EffectDownloadManager.LIZJ.get(strExpectedMd5);
            if (c2315211Fd6 != null) {
                Iterator<InterfaceC2315761Fdz> it = c2315211Fd6.iterator();
                while (it.hasNext()) {
                    it.next().onSuccess(effect);
                }
            }
            EffectDownloadManager.LIZJ.remove(strExpectedMd5);
            EffectDownloadManager.LIZIZ.remove(strExpectedMd5);
        }
        DownloadEffectTask downloadEffectTask2 = (DownloadEffectTask) aLambdaS575S0200000_50.l1;
        IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadEffectTask2.LJIIJ.LJJJ.LIZ(downloadEffectTask2.LJIIJJI);
        if ((iEffectPlatformBaseListenerLIZ instanceof InterfaceC2315761Fdz) && iEffectPlatformBaseListenerLIZ != null) {
            iEffectPlatformBaseListenerLIZ.onSuccess(((C2316131Fea) aLambdaS575S0200000_50.l0).LIZ);
        }
        DownloadEffectTask downloadEffectTask3 = (DownloadEffectTask) aLambdaS575S0200000_50.l1;
        downloadEffectTask3.LJIIJ.LJJJ.LIZJ(downloadEffectTask3.LJIIJJI);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2315741Fdx c2315741Fdx = DownloadInfoProviderEffectTask.LJIIL;
        DownloadInfoProviderEffectTask downloadInfoProviderEffectTask = (DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1;
        c2315741Fdx.LIZ();
        try {
            ArrayList<C0G3E> arrayListRemove = DownloadInfoProviderEffectTask.LJIILIIL.remove(downloadInfoProviderEffectTask.LJIIJ.getId());
            c2315741Fdx.LIZIZ();
            DownloadInfoProviderEffectTask downloadInfoProviderEffectTask2 = (DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1;
            IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadInfoProviderEffectTask2.LJIIIZ.LJJJ.LIZ(downloadInfoProviderEffectTask2.LJIIJJI);
            if (iEffectPlatformBaseListenerLIZ != null) {
                iEffectPlatformBaseListenerLIZ.onFail(((DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1).LJIIJ, (ExceptionResult) aLambdaS575S0200000_50.l0);
            }
            DownloadInfoProviderEffectTask downloadInfoProviderEffectTask3 = (DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1;
            downloadInfoProviderEffectTask3.LJIIIZ.LJJJ.LIZJ(downloadInfoProviderEffectTask3.LJIIJJI);
            ArrayList<C0G3E> arrayList = arrayListRemove;
            if (arrayList != null) {
                DownloadInfoProviderEffectTask downloadInfoProviderEffectTask4 = (DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1;
                ExceptionResult exceptionResult = (ExceptionResult) aLambdaS575S0200000_50.l0;
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    ((IEffectPlatformBaseListener) it.next()).onFail(downloadInfoProviderEffectTask4.LJIIJ, exceptionResult);
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            c2315741Fdx.LIZIZ();
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        C2315741Fdx c2315741Fdx = DownloadInfoProviderEffectTask.LJIIL;
        DownloadInfoProviderEffectTask downloadInfoProviderEffectTask = (DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1;
        c2315741Fdx.LIZ();
        try {
            ArrayList<C0G3E> arrayListRemove = DownloadInfoProviderEffectTask.LJIILIIL.remove(downloadInfoProviderEffectTask.LJIIJ.getId());
            c2315741Fdx.LIZIZ();
            DownloadInfoProviderEffectTask downloadInfoProviderEffectTask2 = (DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1;
            IEffectPlatformBaseListener iEffectPlatformBaseListenerLIZ = downloadInfoProviderEffectTask2.LJIIIZ.LJJJ.LIZ(downloadInfoProviderEffectTask2.LJIIJJI);
            if (iEffectPlatformBaseListenerLIZ != null) {
                iEffectPlatformBaseListenerLIZ.onSuccess((ProviderEffect) aLambdaS575S0200000_50.l0);
            }
            DownloadInfoProviderEffectTask downloadInfoProviderEffectTask3 = (DownloadInfoProviderEffectTask) aLambdaS575S0200000_50.l1;
            downloadInfoProviderEffectTask3.LJIIIZ.LJJJ.LIZJ(downloadInfoProviderEffectTask3.LJIIJJI);
            ArrayList<C0G3E> arrayList = arrayListRemove;
            if (arrayList != null) {
                ProviderEffect providerEffect = (ProviderEffect) aLambdaS575S0200000_50.l0;
                Iterator<T> it = arrayList.iterator();
                while (it.hasNext()) {
                    ((IEffectPlatformBaseListener) it.next()).onSuccess(providerEffect);
                }
            }
            return Unit.INSTANCE;
        } catch (Throwable th) {
            c2315741Fdx.LIZIZ();
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        boolean z;
        Object obj;
        Object obj2;
        String str;
        Object obj3;
        Map<String, ? extends Object> map;
        Map<String, ? extends Object> map2 = ((IMDynamicContainerView) aLambdaS575S0200000_50.l1).Q;
        if (map2 != null && map2.containsKey("raw_data_extra")) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "{}";
        String str3 = null;
        if (z || ((map = ((IMDynamicContainerView) aLambdaS575S0200000_50.l1).Q) != null && map.containsKey("update_data_extra"))) {
            Map<String, ? extends Object> map3 = ((IMDynamicContainerView) aLambdaS575S0200000_50.l1).Q;
            if (map3 != null) {
                obj = map3.get("update_data_extra");
            } else {
                obj = null;
            }
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                Map<String, ? extends Object> map4 = ((IMDynamicContainerView) aLambdaS575S0200000_50.l1).Q;
                if (map4 != null) {
                    obj2 = map4.get("raw_data_extra");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
            }
            if (str == null) {
                str = "{}";
            }
            JSONObject jSONObject = new JSONObject(str);
            LynxInitDataWrapper lynxInitDataWrapper = (LynxInitDataWrapper) aLambdaS575S0200000_50.l0;
            if (lynxInitDataWrapper != null) {
                lynxInitDataWrapper.put("__serverDataExtra", jSONObject);
            }
        }
        Map<String, ? extends Object> map5 = ((IMDynamicContainerView) aLambdaS575S0200000_50.l1).Q;
        if (map5 != null && map5.containsKey("bulletContentCache")) {
            Map<String, ? extends Object> map6 = ((IMDynamicContainerView) aLambdaS575S0200000_50.l1).Q;
            if (map6 != null) {
                obj3 = map6.get("bulletContentCache");
            } else {
                obj3 = null;
            }
            if (obj3 instanceof String) {
                str3 = (String) obj3;
            }
            if (str3 != null) {
                str2 = str3;
            }
            JSONObject jSONObject2 = new JSONObject(str2);
            LynxInitDataWrapper lynxInitDataWrapper2 = (LynxInitDataWrapper) aLambdaS575S0200000_50.l0;
            if (lynxInitDataWrapper2 != null) {
                lynxInitDataWrapper2.put("__serverDataStorage", jSONObject2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        int i;
        String id;
        String text;
        String activityName;
        String cycleId;
        int size;
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到【动态Settings的数据变更回调】: doInit 2: ");
        sb.append((ArrayList) aLambdaS575S0200000_50.l0);
        sb.append(" 指纹信息: ");
        LuckyActivityStageManager.INSTANCE.getClass();
        sb.append(LuckyActivityStageManager.LJ());
        campaignLogger.i("selector", StringBuilderCache.release(sb));
        MultiResourcesSelector multiResourcesSelector = (MultiResourcesSelector) aLambdaS575S0200000_50.l1;
        ResourceMaterial resourceMaterial = multiResourcesSelector.LJI;
        ArrayList arrayList = (ArrayList) aLambdaS575S0200000_50.l0;
        ServerTimeUtil.LIZ.getClass();
        long jLIZ = ServerTimeUtil.LIZ();
        if (arrayList != null && !arrayList.isEmpty()) {
            i = 0;
        } else {
            i = 1;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("timestamp", Long.valueOf(jLIZ));
        long j = jLIZ - MultiResourcesSelector.LJIIL;
        if (j <= 0) {
            j = -1;
        }
        linkedHashMap.put("last_interval", Long.valueOf(j));
        linkedHashMap.put("activity_id", multiResourcesSelector.LIZ.getActivityId());
        if (resourceMaterial == null || (id = resourceMaterial.getId()) == null) {
            id = "";
        }
        linkedHashMap.put("material_id", id);
        if (resourceMaterial != null && (capsuleContent = resourceMaterial.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null) {
            text = defaultContent.getText();
        } else {
            text = null;
        }
        linkedHashMap.put(MiPushMessage.KEY_CONTENT, text);
        if (resourceMaterial != null) {
            activityName = resourceMaterial.getActivityName();
        } else {
            activityName = null;
        }
        linkedHashMap.put("activity_name", activityName);
        if (resourceMaterial != null) {
            cycleId = resourceMaterial.getCycleId();
        } else {
            cycleId = null;
        }
        linkedHashMap.put("cid", cycleId);
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = -1;
        }
        linkedHashMap.put("change_size", Integer.valueOf(size));
        linkedHashMap.putAll(JsonExtKt.toMap(LuckyActivityStageManager.LJ()));
        C2310611FPs.LIZ(null, i, "pendant_activity_stage_changed_callback", linkedHashMap);
        MultiResourcesSelector.LIZ((MultiResourcesSelector) aLambdaS575S0200000_50.l1, true, 3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        String strLIZIZ;
        AppLogEmitter appLogEmitter = (AppLogEmitter) aLambdaS575S0200000_50.l1;
        C1F24 c1f24 = (C1F24) aLambdaS575S0200000_50.l0;
        appLogEmitter.getClass();
        String str = c1f24.LIZ;
        if (Intrinsics.areEqual(str, EventType.INSTANCE.getCLICK())) {
            strLIZIZ = c1f24.LIZJ.LIZJ.LIZIZ().LIZ();
        } else {
            if (Intrinsics.areEqual(str, EventType.LIZIZ)) {
                strLIZIZ = c1f24.LIZJ.LIZJ.LIZIZ().LIZIZ();
            }
            return Unit.INSTANCE;
        }
        if (strLIZIZ != null) {
            AppLogEmitter appLogEmitter2 = (AppLogEmitter) aLambdaS575S0200000_50.l1;
            C1F24 c1f242 = (C1F24) aLambdaS575S0200000_50.l0;
            appLogEmitter2.getClass();
            try {
                Map mapLIZJ = AppLogEmitter.LIZJ(c1f242);
                String json = GsonProtectorUtils.toJson(ExtKt.LIZIZ, c1f242.LIZJ.LIZIZ);
                Intrinsics.checkExpressionValueIsNotNull(json, "gson.toJson(this)");
                Map<String, Object> map = BtmExtKt.toMap(new JSONObject(json));
                HashMap<String, Object> extraInfo = c1f242.LIZJ.LIZIZ.getExtraInfo();
                Map<Object, Object> map2 = c1f242.LJFF;
                Map<Object, Object> map3 = c1f242.LJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                ParamsMergeStrategy paramsMergeStrategy = c1f242.LIZLLL;
                if (paramsMergeStrategy == ParamsMergeStrategy.EXTRA_INNER_BASE) {
                    linkedHashMap.putAll(extraInfo);
                    linkedHashMap.putAll(map3);
                    linkedHashMap.putAll(map);
                } else if (paramsMergeStrategy == ParamsMergeStrategy.MANUAL_INNER_BASE) {
                    linkedHashMap.putAll(map2);
                    linkedHashMap.putAll(map3);
                    linkedHashMap.putAll(map);
                }
                linkedHashMap.putAll(mapLIZJ);
                com.bytedance.android.bst.api.ext.ExtKt.LIZJ("AlogEmitter", new ALambdaS881S0100000_50(aLambdaS575S0200000_50, 17));
                IBstReporter iBstReporter = ((C1F24) aLambdaS575S0200000_50.l0).LJI;
                if (iBstReporter != null) {
                    iBstReporter.report(strLIZIZ, linkedHashMap);
                } else {
                    C2303321Ez1.LJFF.LIZ().onEventV3(new EventModelV3(strLIZIZ, new JSONObject(linkedHashMap)));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bst.im.alogemit.AppLogEmitter", "mergeModelParams", "java/lang/Exception", ProfileManager.VERSION);
                com.bytedance.android.bst.api.ext.ExtKt.LIZJ("AlogEmitter", new ALambdaS850S0100000_19(e, 9));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        boolean z;
        C1FCM c1fcm;
        int i;
        if (!Intrinsics.areEqual(((DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1).w, ((C700330RSi) aLambdaS575S0200000_50.l0).LIZ)) {
            ((DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1).D = DiyPropParser.LJI(((C700330RSi) aLambdaS575S0200000_50.l0).LIZ.getUnzipPath());
            ((DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1).E = DiyPropParser.LJIIIIZZ(((C700330RSi) aLambdaS575S0200000_50.l0).LIZ.getUnzipPath());
            DiyPropUploadVideoHandler diyPropUploadVideoHandler = (DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1;
            diyPropUploadVideoHandler.getClass();
            diyPropUploadVideoHandler.f12847t = "";
            DiyPropUploadVideoHandler diyPropUploadVideoHandler2 = (DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1;
            Effect effect = ((C700330RSi) aLambdaS575S0200000_50.l0).LIZ;
            diyPropUploadVideoHandler2.w = effect;
            Function1<Effect, Boolean> function1 = diyPropUploadVideoHandler2.q;
            if (function1 != null && (c1fcm = diyPropUploadVideoHandler2.u) != null) {
                boolean zBooleanValue = function1.invoke(effect).booleanValue();
                View view = c1fcm.LJIIZILJ;
                if (zBooleanValue) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
        DiyPropUploadVideoHandler diyPropUploadVideoHandler3 = (DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1;
        Effect effect2 = diyPropUploadVideoHandler3.w;
        if (effect2 != null) {
            IEffectController iEffectController = diyPropUploadVideoHandler3.o;
            String unzipPath = effect2.getUnzipPath();
            JsonObject jsonObject = new JsonObject();
            if (diyPropUploadVideoHandler3.f12847t.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            jsonObject.addProperty("selectNewAsset", Boolean.valueOf(z));
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            iEffectController.setRenderCacheString(unzipPath, string);
        }
        ((DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1).LJIIIZ();
        ((DiyPropUploadVideoHandler) aLambdaS575S0200000_50.l1).f12845J = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Context context = (Context) aLambdaS575S0200000_50.l0;
        C1340550ksc c1340550ksc = C1340550ksc.LIZ;
        String detailPageSchema = CameraPositionConfig.INSTANCE.getConfig().getDetailPageSchema();
        HashMap map = new HashMap();
        AbstractC2313241FZv abstractC2313241FZv = (AbstractC2313241FZv) aLambdaS575S0200000_50.l1;
        map.put("enter_from", abstractC2313241FZv.LIZ);
        map.put("from_entrance", abstractC2313241FZv.LIZIZ);
        if (abstractC2313241FZv instanceof C2313251FZw) {
            C2313251FZw c2313251FZw = (C2313251FZw) abstractC2313241FZv;
            map.put("source_enter_from", c2313251FZw.LIZJ);
            map.put("creation_id", c2313251FZw.LIZLLL);
            map.put("shoot_position_id", c2313251FZw.LJ);
            String str = c2313251FZw.LJFF;
            if (str != null) {
                map.put("selected_shoot_position_id", str);
            }
            map.put("page_mode", "preview");
        } else if (abstractC2313241FZv instanceof C2313231FZu) {
            C2313231FZu c2313231FZu = (C2313231FZu) abstractC2313241FZv;
            map.put("shoot_position_id", c2313231FZu.LIZJ);
            map.put("group_id", c2313231FZu.LIZLLL);
            map.put("from_author_id", c2313231FZu.LJ);
            map.put("tag_type", c2313231FZu.LJFF);
            map.put("qingyan_item_upload_source", c2313231FZu.LJI);
            map.put("to_app_name", c2313231FZu.LJII);
            map.put("page_mode", "consume");
        } else {
            throw new NoWhenBranchMatchedException();
        }
        c1340550ksc.getClass();
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, C1340550ksc.LJ(detailPageSchema, map));
        smartRouteBuildRoute.withAnimation(R.anim.bottom_in, 0);
        smartRouteBuildRoute.open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        LynxInitDataWrapper.Companion companion = LynxInitDataWrapper.Companion;
        Pair[] pairArr = new Pair[6];
        String stringExtra = ((C1FHM) aLambdaS575S0200000_50.l0).getActivity().getIntent().getStringExtra("dynamic_activity_info");
        if (stringExtra == null) {
            stringExtra = "{}";
        }
        pairArr[0] = TuplesKt.to("activity_source", new JSONObject(stringExtra));
        C1FHL c1fhl = (C1FHL) aLambdaS575S0200000_50.l1;
        C1FHM c1fhm = (C1FHM) aLambdaS575S0200000_50.l0;
        c1fhl.getClass();
        pairArr[1] = TuplesKt.to("trackInfo", C1FHL.LIZIZ(c1fhm));
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        pairArr[2] = TuplesKt.to("topMargin", Integer.valueOf(C427150GiE.LIZJ(((C1FHM) aLambdaS575S0200000_50.l0).getActivity(), aVScreenAdaptPresenter.LIZLLL())));
        pairArr[3] = TuplesKt.to("bottomMargin", Integer.valueOf(C427150GiE.LIZJ(((C1FHM) aLambdaS575S0200000_50.l0).getActivity(), aVScreenAdaptPresenter.LIZIZ())));
        pairArr[4] = TuplesKt.to("navHeight", Integer.valueOf(C427150GiE.LIZJ(((C1FHM) aLambdaS575S0200000_50.l0).getActivity(), aVScreenAdaptPresenter.LJIIIIZZ())));
        pairArr[5] = TuplesKt.to("dynamic_animate_enable", Integer.valueOf(((C1FHM) aLambdaS575S0200000_50.l0).getActivity().getIntent().getIntExtra("dynamic_animate_enable", 0)));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        companion.getClass();
        return LynxInitDataWrapper.Companion.LIZ(mapMutableMapOf);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        Pipeline pipeline = ((ViewTreeTravel) ((ALambdaS575S0200000_50) aLambdaS575S0200000_50.l1).l1).LJI;
        pipeline.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(pipeline.LJIIIZ);
        Pipeline pipeline2 = ((ViewTreeTravel) ((ALambdaS575S0200000_50) aLambdaS575S0200000_50.l1).l1).LJI;
        List list = (List) aLambdaS575S0200000_50.l0;
        pipeline2.getClass();
        Pipeline.LJ(list, arrayList);
        List<WeakReference<View>> list2 = ((ViewTreeTravel) ((ALambdaS575S0200000_50) aLambdaS575S0200000_50.l1).l1).LJI.LJI;
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                arrayList2.add(obj);
            }
        }
        List list3 = (List) aLambdaS575S0200000_50.l0;
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            Object obj2 = ((Reference) it2.next()).get();
            if (obj2 != null) {
                arrayList3.add(obj2);
            }
        }
        boolean zLIZJ = ExtKt.LIZJ(arrayList3, arrayList2);
        Iterator<C1F36> it3 = ((ViewTreeTravel) ((ALambdaS575S0200000_50) aLambdaS575S0200000_50.l1).l1).LIZLLL.iterator();
        while (it3.hasNext()) {
            it3.next().onFinished(((ViewTreeTravel) ((ALambdaS575S0200000_50) aLambdaS575S0200000_50.l1).l1).LJ);
        }
        com.bytedance.android.bst.api.ext.ExtKt.bstLog("ViewTreeTravel", "view tree travel finished");
        ViewTreeTravel viewTreeTravel = (ViewTreeTravel) ((ALambdaS575S0200000_50) aLambdaS575S0200000_50.l1).l1;
        viewTreeTravel.LJ = false;
        if (!zLIZJ) {
            Pipeline pipeline3 = viewTreeTravel.LJI;
            List list4 = (List) aLambdaS575S0200000_50.l0;
            ArrayList arrayList4 = new ArrayList();
            Iterator it4 = list4.iterator();
            while (it4.hasNext()) {
                Object obj3 = ((Reference) it4.next()).get();
                if (obj3 != null) {
                    arrayList4.add(obj3);
                }
            }
            if (pipeline3.LIZJ() != null) {
                List<WeakReference<View>> list5 = pipeline3.LJI;
                ArrayList arrayList5 = new ArrayList();
                Iterator<T> it5 = list5.iterator();
                while (it5.hasNext()) {
                    Object obj4 = ((Reference) it5.next()).get();
                    if (obj4 != null) {
                        arrayList5.add(obj4);
                    }
                }
                CollectionsKt___CollectionsKt.toList(arrayList5);
                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                Iterator it6 = arrayList4.iterator();
                while (it6.hasNext()) {
                    arrayList6.add(new WeakReference(it6.next()));
                }
                pipeline3.LJI = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
                Iterator it7 = pipeline3.LJJIIJ.LIZ.iterator();
                while (it7.hasNext()) {
                    ((C1F2X) it7.next()).LJIIIIZZ();
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        int i = ((C1FSZ) aLambdaS575S0200000_50.l0).LIZJ.get();
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler prioritySerialTaskScheduler = (com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("task ");
                    sb.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZ);
                    sb.append(" state: unknown, info: ");
                    sb.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZIZ);
                    String strRelease = StringBuilderCache.release(sb);
                    prioritySerialTaskScheduler.getClass();
                    com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler.LJII(strRelease);
                } else {
                    List<C1FSY> list = ((com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LJ().get((C185R) ((C1FSZ) aLambdaS575S0200000_50.l0).LIZIZ);
                    if (list != null) {
                        C1FSZ c1fsz = (C1FSZ) aLambdaS575S0200000_50.l0;
                        for (C1FSY c1fsy : list) {
                            if (c1fsy != null) {
                                c1fsy.LIZ(c1fsz.LIZIZ);
                            }
                        }
                    }
                    com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler prioritySerialTaskScheduler2 = (com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("task ");
                    sb2.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZ);
                    sb2.append(" state: failed, info: ");
                    sb2.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZIZ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    prioritySerialTaskScheduler2.getClass();
                    com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler.LJII(strRelease2);
                }
            } else {
                List<C1FSY> list2 = ((com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LJ().get((C185R) ((C1FSZ) aLambdaS575S0200000_50.l0).LIZIZ);
                if (list2 != null) {
                    C1FSZ c1fsz2 = (C1FSZ) aLambdaS575S0200000_50.l0;
                    for (C1FSY c1fsy2 : list2) {
                        if (c1fsy2 != null) {
                            c1fsy2.onSuccess(c1fsz2.LIZIZ);
                        }
                    }
                }
                com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler prioritySerialTaskScheduler3 = (com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("task ");
                sb3.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZ);
                sb3.append(" state: success, info: ");
                sb3.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZIZ);
                String strRelease3 = StringBuilderCache.release(sb3);
                prioritySerialTaskScheduler3.getClass();
                com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler.LJII(strRelease3);
            }
        } else {
            List<C1FSY> list3 = ((com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LJ().get((C185R) ((C1FSZ) aLambdaS575S0200000_50.l0).LIZIZ);
            if (list3 != null) {
                C1FSZ c1fsz3 = (C1FSZ) aLambdaS575S0200000_50.l0;
                for (C1FSY c1fsy3 : list3) {
                    if (c1fsy3 != null) {
                        c1fsy3.LIZIZ(c1fsz3.LIZIZ);
                    }
                }
            }
            com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler prioritySerialTaskScheduler4 = (com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("task ");
            sb4.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZ);
            sb4.append(" state: running, info: ");
            sb4.append(((C1FSZ) aLambdaS575S0200000_50.l0).LIZIZ);
            String strRelease4 = StringBuilderCache.release(sb4);
            prioritySerialTaskScheduler4.getClass();
            com.ss.android.ugc.aweme.dependence.download.persistence.PrioritySerialTaskScheduler.LJII(strRelease4);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        int i = ((C1FSQ) aLambdaS575S0200000_50.l0).LIZJ.get();
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    PrioritySerialTaskScheduler prioritySerialTaskScheduler = (PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("task ");
                    sb.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZ);
                    sb.append(" state: unknown, info: ");
                    sb.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZIZ);
                    StringBuilderCache.release(sb);
                    prioritySerialTaskScheduler.getClass();
                } else {
                    List<C1FSV> list = ((PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LIZLLL().get((C185R) ((C1FSQ) aLambdaS575S0200000_50.l0).LIZIZ);
                    if (list != null) {
                        C1FSQ c1fsq = (C1FSQ) aLambdaS575S0200000_50.l0;
                        for (C1FSV c1fsv : list) {
                            if (c1fsv != null) {
                                c1fsv.LIZ(c1fsq.LIZIZ);
                            }
                        }
                    }
                    PrioritySerialTaskScheduler prioritySerialTaskScheduler2 = (PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("task ");
                    sb2.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZ);
                    sb2.append(" state: failed, info: ");
                    sb2.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZIZ);
                    StringBuilderCache.release(sb2);
                    prioritySerialTaskScheduler2.getClass();
                }
            } else {
                List<C1FSV> list2 = ((PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LIZLLL().get((C185R) ((C1FSQ) aLambdaS575S0200000_50.l0).LIZIZ);
                if (list2 != null) {
                    C1FSQ c1fsq2 = (C1FSQ) aLambdaS575S0200000_50.l0;
                    for (C1FSV c1fsv2 : list2) {
                        if (c1fsv2 != null) {
                            c1fsv2.LIZJ(c1fsq2.LIZIZ, c1fsq2.LJFF);
                        }
                    }
                }
                PrioritySerialTaskScheduler prioritySerialTaskScheduler3 = (PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("task ");
                sb3.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZ);
                sb3.append(" state: success, info: ");
                sb3.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZIZ);
                StringBuilderCache.release(sb3);
                prioritySerialTaskScheduler3.getClass();
            }
        } else {
            List<C1FSV> list3 = ((PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1).LIZLLL().get((C185R) ((C1FSQ) aLambdaS575S0200000_50.l0).LIZIZ);
            if (list3 != null) {
                C1FSQ c1fsq3 = (C1FSQ) aLambdaS575S0200000_50.l0;
                for (C1FSV c1fsv3 : list3) {
                    if (c1fsv3 != null) {
                        c1fsv3.LIZIZ(c1fsq3.LIZIZ);
                    }
                }
            }
            PrioritySerialTaskScheduler prioritySerialTaskScheduler4 = (PrioritySerialTaskScheduler) aLambdaS575S0200000_50.l1;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("task ");
            sb4.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZ);
            sb4.append(" state: running, info: ");
            sb4.append(((C1FSQ) aLambdaS575S0200000_50.l0).LIZIZ);
            StringBuilderCache.release(sb4);
            prioritySerialTaskScheduler4.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        final UniversalPendantManager universalPendantManager = (UniversalPendantManager) aLambdaS575S0200000_50.l1;
        universalPendantManager.getClass();
        C1FQF.LJFF().LJIIJ(new C1FQT() { // from class: com.ss.android.ugc.aweme.specact.pendant.manager.UniversalPendantManager$tryRegisterStateObserver$1
            @Override // X.C1FQT
            public final void LIZJ() {
            }

            @Override // X.C1FQT
            public final void onFinish() {
            }

            @Override // X.C1FQT
            public final void onTick(long j) {
            }

            @Override // X.C1FQT
            public final void LIZIZ() {
                universalPendantManager.f = 0;
            }

            @Override // X.C1FQT
            public final void LIZ() {
                ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(universalPendantManager, 278);
                InterfaceC2310731FQe value = universalPendantManager.w.LIZIZ.getValue();
                if (value != null && value.state() == 1) {
                    C1FPK c1fpk = universalPendantManager.d;
                    if (c1fpk != null && c1fpk.getCollapsed()) {
                        UniversalPendantManager universalPendantManager2 = universalPendantManager;
                        C1FPK c1fpk2 = universalPendantManager2.d;
                        if (c1fpk2 != null) {
                            c1fpk2.LJIJJ(new ALambdaS575S0200000_50((Function0) aLambdaS881S0100000_50, (Function0<Unit>) universalPendantManager2, (UniversalPendantManager) 55));
                        }
                    } else {
                        aLambdaS881S0100000_50.invoke();
                    }
                }
                PendantStateManager pendantStateManager = universalPendantManager.w;
                MutableLiveData<InterfaceC2310731FQe> mutableLiveData = pendantStateManager.LIZIZ;
                C2310771FQi c2310771FQi = new C2310771FQi();
                c2310771FQi.LIZ = pendantStateManager.LIZJ;
                mutableLiveData.setValue(c2310771FQi);
            }

            @Override // X.C1FQT
            public final void LIZLLL(Aweme aweme) {
                C1FPK c1fpk;
                ALambdaS575S0200000_50 aLambdaS575S0200000_502 = new ALambdaS575S0200000_50(universalPendantManager, aweme, 56);
                InterfaceC2310731FQe value = universalPendantManager.w.LIZIZ.getValue();
                if (value != null && value.state() == 1) {
                    UniversalPendantManager universalPendantManager2 = universalPendantManager;
                    if (universalPendantManager2.f12748t.LIZ(universalPendantManager2.a) && (c1fpk = universalPendantManager.d) != null && !c1fpk.getCollapsed() && !universalPendantManager.LJJIJIIJIL(null)) {
                        aLambdaS575S0200000_502.invoke();
                    }
                }
            }
        });
        PendantStateManager pendantStateManager = universalPendantManager.w;
        FragmentActivity lifecycleOwner = universalPendantManager.a;
        ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(universalPendantManager, 230);
        pendantStateManager.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        pendantStateManager.LIZIZ.observe(lifecycleOwner, new AObjectS144S0100000_4(aLambdaS934S0100000_50, 262));
        if (PendantCanDrag.LIZ()) {
            AccountService.LIZLLL().userService().addUserChangeListener(universalPendantManager.F);
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        campaignLogger.d("newpendant", "FissionFeedPendantManager on image loaded");
        String str = C2310571FPo.LIZ;
        UniversalPendantManager universalPendantManager2 = (UniversalPendantManager) aLambdaS575S0200000_50.l1;
        C2310571FPo.LJ(0, universalPendantManager2.a, universalPendantManager2.q);
        if (((UniversalPendantManager) aLambdaS575S0200000_50.l1).LJJIIZI(PendantConditionChangeCaller.ON_RESOURCE_LOADED)) {
            ((UniversalPendantManager) aLambdaS575S0200000_50.l1).LJJJJLI();
            if (((Context) aLambdaS575S0200000_50.l0) != null) {
                C2310591FPq c2310591FPq = C19920412q7.LIZ;
                c2310591FPq.getClass();
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(C14HQ.LIZ());
                calendar.set(11, 0);
                calendar.set(12, 0);
                calendar.set(13, 0);
                calendar.set(14, 0);
                c2310591FPq.LJIIL().storeString("last_show_feed_pendant_date", String.valueOf(calendar.getTimeInMillis()));
                Context context = (Context) aLambdaS575S0200000_50.l0;
                Intrinsics.checkNotNullParameter(context, "context");
                c2310591FPq.LJIIL().storeInt("today_showed_time", c2310591FPq.LJIIJJI() + 1);
            }
        } else {
            campaignLogger.d("newpendant", "FissionFeedPendantManager on image loaded, 当前视频是商业化广告");
        }
        final UniversalPendantManager universalPendantManager3 = (UniversalPendantManager) aLambdaS575S0200000_50.l1;
        FragmentActivity fragmentActivity = universalPendantManager3.a;
        C2002107m4.Yk1(fragmentActivity, fragmentActivity, new InterfaceC2137908Ja() { // from class: X.1FQb
            @Override // X.InterfaceC2137908Ja
            public final void Uj(Aweme aweme) {
                universalPendantManager3.LJJJJIZL(aweme);
            }
        });
        Aweme awemeAl1 = C2002107m4.al1(((UniversalPendantManager) aLambdaS575S0200000_50.l1).a);
        if (awemeAl1 != null) {
            ((UniversalPendantManager) aLambdaS575S0200000_50.l1).LJJJJIZL(awemeAl1);
        }
        DialogShowingManager.Companion companion = DialogShowingManager.Companion;
        DialogShowingManager companion2 = companion.getInstance(((UniversalPendantManager) aLambdaS575S0200000_50.l1).a);
        final UniversalPendantManager universalPendantManager4 = (UniversalPendantManager) aLambdaS575S0200000_50.l1;
        companion2.addOnLongPressLayerShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1FQ7
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                if (universalPendantManager4.LJJIIZI(PendantConditionChangeCaller.LONG_PRESS_LAYER)) {
                    universalPendantManager4.LJJJJLI();
                }
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                C1FPK c1fpk = universalPendantManager4.d;
                if (c1fpk != null) {
                    c1fpk.LJIJJLI();
                }
                C1FQ9 c1fq9 = universalPendantManager4.f12748t;
                if (c1fq9 != null) {
                    C836280WkZ c836280WkZ = c1fq9.LIZ;
                    if (c836280WkZ != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c836280WkZ);
                    }
                    c1fq9.LIZ = null;
                }
            }
        });
        DialogShowingManager companion3 = companion.getInstance(((UniversalPendantManager) aLambdaS575S0200000_50.l1).a);
        final UniversalPendantManager universalPendantManager5 = (UniversalPendantManager) aLambdaS575S0200000_50.l1;
        companion3.addOnUploadProgressFragmentShowingListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.1FQ8
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                if (universalPendantManager5.LJJIIZI(PendantConditionChangeCaller.UPLOAD_PROGRESS_FRAGMENT)) {
                    universalPendantManager5.LJJJJLI();
                }
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                C1FPK c1fpk = universalPendantManager5.d;
                if (c1fpk != null) {
                    c1fpk.LJIJJLI();
                }
                C1FQ9 c1fq9 = universalPendantManager5.f12748t;
                C836280WkZ c836280WkZ = c1fq9.LIZ;
                if (c836280WkZ != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(c836280WkZ);
                }
                c1fq9.LIZ = null;
            }
        });
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivity2 = ((UniversalPendantManager) aLambdaS575S0200000_50.l1).a;
        c565630M0g.getClass();
        AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity2);
        UniversalPendantManager universalPendantManager6 = (UniversalPendantManager) aLambdaS575S0200000_50.l1;
        abstractC21647719h2LIZ.wl1(universalPendantManager6.a, new AObserverS276S0100000_50(universalPendantManager6, 5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        List<C1FGE> list;
        PagerAdapter adapter;
        EffectCategoryResponse effectCategoryResponse;
        List mutableList;
        EffectCategoryResponse effectCategoryResponse2;
        List<Effect> totalEffects;
        List mutableList2;
        List<? extends EffectCategoryResponse> list2;
        EffectCategoryResponse effectCategoryResponse3;
        ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) aLambdaS575S0200000_50.l1;
        List<C1FGE> list3 = (List) aLambdaS575S0200000_50.l0;
        readTextEffectScene.v = list3;
        C1FGI c1fgi = readTextEffectScene.d;
        List<C1FGE> listLIZ = null;
        if (c1fgi != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list3) {
                if (StringsKt__StringsJVMKt.startsWith$default(((C744200T1b) obj).LIZ.getName(), "我的声音", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            c1fgi.w8(arrayList.size());
        }
        ReadTextEffectScene readTextEffectScene2 = (ReadTextEffectScene) aLambdaS575S0200000_50.l1;
        if (readTextEffectScene2.v2 == 0 && C1748690vUu.LIZIZ(readTextEffectScene2.r) && C1748690vUu.LIZIZ(((ReadTextEffectScene) aLambdaS575S0200000_50.l1).s)) {
            List<? extends EffectCategoryResponse> list4 = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).s;
            if (list4 != null && (effectCategoryResponse2 = list4.get(0)) != null && (totalEffects = effectCategoryResponse2.getTotalEffects()) != null && (mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) totalEffects)) != null) {
                List list5 = (List) aLambdaS575S0200000_50.l0;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                Iterator it = list5.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((C744200T1b) it.next()).LIZ);
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (!mutableList2.contains(next)) {
                        arrayList3.add(next);
                    }
                }
                mutableList2.addAll(0, arrayList3);
                List<? extends Effect> list6 = CollectionsKt___CollectionsKt.toList(mutableList2);
                if (list6 != null && (list2 = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).s) != null && (effectCategoryResponse3 = list2.get(0)) != null) {
                    effectCategoryResponse3.setTotalEffects(list6);
                }
            }
            ReadTextEffectScene readTextEffectScene3 = (ReadTextEffectScene) aLambdaS575S0200000_50.l1;
            List<C1FGE> list7 = readTextEffectScene3.r;
            if (list7 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list7)) != null) {
                List list8 = (List) aLambdaS575S0200000_50.l0;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : list8) {
                    if (!mutableList.contains(obj2)) {
                        arrayList4.add(obj2);
                    }
                }
                mutableList.addAll(0, arrayList4);
                list = CollectionsKt___CollectionsKt.toList(mutableList);
            } else {
                list = null;
            }
            readTextEffectScene3.r = list;
            ViewPager viewPager = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).f13874Y;
            if (viewPager != null) {
                adapter = viewPager.getAdapter();
            } else {
                adapter = null;
            }
            C1FGH c1fgh = (C1FGH) adapter;
            if (c1fgh != null) {
                ReadTextEffectScene readTextEffectScene4 = (ReadTextEffectScene) aLambdaS575S0200000_50.l1;
                C1FGF c1fgfLJJ = c1fgh.LJJ(1);
                if (c1fgfLJJ != null) {
                    List<? extends EffectCategoryResponse> list9 = readTextEffectScene4.s;
                    if (list9 != null && (effectCategoryResponse = list9.get(0)) != null) {
                        listLIZ = C1FGG.LIZ(effectCategoryResponse);
                    }
                    c1fgfLJJ.LIZJ(listLIZ);
                }
            }
            ReadTextEffectScene readTextEffectScene5 = (ReadTextEffectScene) aLambdaS575S0200000_50.l1;
            List<? extends EffectCategoryResponse> list10 = readTextEffectScene5.s;
            Intrinsics.checkNotNull(list10);
            List<C1FGE> list11 = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).r;
            Intrinsics.checkNotNull(list11);
            readTextEffectScene5.LLLZI(list10, list11);
            TextView textView = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).P0;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ViewPager viewPager2 = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).f13874Y;
            if (viewPager2 != null) {
                viewPager2.setVisibility(0);
            }
            ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).LLLLIILL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS575S0200000_50 aLambdaS575S0200000_50) {
        List<C1FGE> list;
        List<C1FGE> list2;
        PagerAdapter adapter;
        C1FGF c1fgfLJJ;
        List<C1FGE> listLIZ;
        EffectCategoryResponse effectCategoryResponse;
        List mutableList;
        Object next;
        EffectCategoryResponse effectCategoryResponse2;
        List<Effect> totalEffects;
        List mutableList2;
        Object next2;
        List<? extends EffectCategoryResponse> list3;
        EffectCategoryResponse effectCategoryResponse3;
        List mutableList3;
        Object next3;
        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11b7d1, ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).getActivity());
        ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) aLambdaS575S0200000_50.l1;
        C1FGE c1fge = (C1FGE) aLambdaS575S0200000_50.l0;
        List<C1FGE> list4 = readTextEffectScene.r;
        if (list4 != null && (mutableList3 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4)) != null) {
            Iterator it = mutableList3.iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (Intrinsics.areEqual(((C744200T1b) next3).LIZ.getEffectId(), c1fge.LIZ.getEffectId())) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            TypeIntrinsics.asMutableCollection(mutableList3).remove(next3);
            list = CollectionsKt___CollectionsKt.toList(mutableList3);
        } else {
            list = null;
        }
        readTextEffectScene.r = list;
        List<? extends EffectCategoryResponse> list5 = readTextEffectScene.s;
        if (list5 != null && (effectCategoryResponse2 = list5.get(0)) != null && (totalEffects = effectCategoryResponse2.getTotalEffects()) != null && (mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) totalEffects)) != null) {
            Iterator it2 = mutableList2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((Effect) next2).getEffectId(), c1fge.LIZ.getEffectId())) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            TypeIntrinsics.asMutableCollection(mutableList2).remove(next2);
            List<? extends Effect> list6 = CollectionsKt___CollectionsKt.toList(mutableList2);
            if (list6 != null && (list3 = readTextEffectScene.s) != null && (effectCategoryResponse3 = list3.get(0)) != null) {
                effectCategoryResponse3.setTotalEffects(list6);
            }
        }
        List<C1FGE> list7 = readTextEffectScene.v;
        if (list7 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list7)) != null) {
            Iterator it3 = mutableList.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (Intrinsics.areEqual(((C744200T1b) next).LIZ.getEffectId(), c1fge.LIZ.getEffectId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TypeIntrinsics.asMutableCollection(mutableList).remove(next);
            list2 = CollectionsKt___CollectionsKt.toList(mutableList);
        } else {
            list2 = null;
        }
        readTextEffectScene.v = list2;
        ViewPager viewPager = readTextEffectScene.f13874Y;
        if (viewPager != null) {
            adapter = viewPager.getAdapter();
        } else {
            adapter = null;
        }
        C1FGH c1fgh = (C1FGH) adapter;
        if (c1fgh != null && (c1fgfLJJ = c1fgh.LJJ(1)) != null) {
            List<? extends EffectCategoryResponse> list8 = readTextEffectScene.s;
            if (list8 != null && (effectCategoryResponse = list8.get(0)) != null) {
                listLIZ = C1FGG.LIZ(effectCategoryResponse);
            } else {
                listLIZ = null;
            }
            c1fgfLJJ.LIZJ(listLIZ);
        }
        ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).LLL();
        List<C1FGE> list9 = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).v;
        if (list9 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list9) {
                if (StringsKt__StringsJVMKt.startsWith$default(((C744200T1b) obj).LIZ.getName(), "我的声音", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            int size = arrayList.size();
            C1FGI c1fgi = ((ReadTextEffectScene) aLambdaS575S0200000_50.l1).d;
            if (c1fgi != null) {
                c1fgi.w8(size);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0280 A[Catch: NullValueException -> 0x029e, TryCatch #1 {NullValueException -> 0x029e, blocks: (B:83:0x01d8, B:85:0x01e0, B:87:0x01e7, B:89:0x01ef, B:91:0x01f5, B:92:0x01f9, B:94:0x01ff, B:95:0x022b, B:96:0x025d, B:98:0x0265, B:100:0x026c, B:102:0x0274, B:103:0x0278, B:104:0x0280, B:106:0x0288, B:108:0x028e, B:109:0x0292), top: B:119:0x01d8 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084 A[PHI: r5
      0x0084: PHI (r5v3 int) = (r5v2 int), (r5v86 int) binds: [B:21:0x0081, B:15:0x0074] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x025d A[Catch: NullValueException -> 0x029e, TryCatch #1 {NullValueException -> 0x029e, blocks: (B:83:0x01d8, B:85:0x01e0, B:87:0x01e7, B:89:0x01ef, B:91:0x01f5, B:92:0x01f9, B:94:0x01ff, B:95:0x022b, B:96:0x025d, B:98:0x0265, B:100:0x026c, B:102:0x0274, B:103:0x0278, B:104:0x0280, B:106:0x0288, B:108:0x028e, B:109:0x0292), top: B:119:0x01d8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.ALambdaS575S0200000_50 r22) {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS575S0200000_50.invoke$57(kotlin.jvm.internal.ALambdaS575S0200000_50):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$63(kotlin.jvm.internal.ALambdaS575S0200000_50 r7) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS575S0200000_50.invoke$63(kotlin.jvm.internal.ALambdaS575S0200000_50):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.ALambdaS575S0200000_50 r19) {
        /*
            Method dump skipped, instructions count: 755
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS575S0200000_50.invoke$67(kotlin.jvm.internal.ALambdaS575S0200000_50):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(DownloadProviderEffectTask downloadProviderEffectTask, ProviderEffect providerEffect, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadProviderEffectTask;
        this.l0 = providerEffect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS575S0200000_50(String[] strArr, String[] strArr2, IAVEffectService.IAVEffectReadyCallback<String[]> iAVEffectReadyCallback) {
        super(0);
        this.$t = iAVEffectReadyCallback;
        this.l1 = strArr;
        this.l0 = strArr2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(FetchEffectListByIdsTask fetchEffectListByIdsTask, EffectListResponse effectListResponse, int i) {
        super(0);
        this.$t = i;
        this.l1 = fetchEffectListByIdsTask;
        this.l0 = effectListResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(DownloadEffectTask downloadEffectTask, C2316131Fea c2316131Fea, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadEffectTask;
        this.l0 = c2316131Fea;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(WriteUpdateTagTask writeUpdateTagTask, ExceptionResult exceptionResult, int i) {
        super(0);
        this.$t = i;
        this.l1 = writeUpdateTagTask;
        this.l0 = exceptionResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(MFTopTabComponent mFTopTabComponent, C2307681FEl c2307681FEl, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
        this.l0 = c2307681FEl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(UniversalPendantManager universalPendantManager, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = universalPendantManager;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS575S0200000_50(PluginEntrance pluginEntrance, LoadStrategy loadStrategy, int i) {
        super(0);
        this.$t = i;
        this.l1 = pluginEntrance;
        this.l0 = loadStrategy;
    }
}
