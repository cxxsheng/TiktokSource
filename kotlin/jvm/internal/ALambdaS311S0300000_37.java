package kotlin.jvm.internal;

import X.AbstractC1879160ytL;
import X.C1017240cT9;
import X.C1279310jHq;
import X.C1279410jI0;
import X.C1279420jI1;
import X.C1759060vld;
import X.C1868540ycD;
import X.C1868610ycK;
import X.C1869440ydf;
import X.C1869700ye5;
import X.C1869920yeR;
import X.C1873190yji;
import X.C1874860ymP;
import X.C1879100ytF;
import X.C1879240ytT;
import X.C1879250ytU;
import X.C1879630yu6;
import X.C1879900yuX;
import X.C1880220yv3;
import X.C1880310yvC;
import X.C1880570yvc;
import X.C1910210zhQ;
import X.C1910320zhb;
import X.C1910330zhc;
import X.C1910400zhj;
import X.C1911940zkD;
import X.C1911960zkF;
import X.C1912220zkf;
import X.C1912610zlI;
import X.C1912680zlP;
import X.C192199101a;
import X.C376430Eic;
import X.C545170LJo;
import X.C575300Mab;
import X.InterfaceC1868850yci;
import X.InterfaceC1879140ytJ;
import X.InterfaceC1890070zAw;
import X.InterfaceC1912420zkz;
import androidx.core.view.MotionEventCompat;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieResult;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.xelements.ectaggroup.SlcECTagGroupLayoutBuilder;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.android.ecom.arch.slice.render.event.monitor.SlcMonitorEvent;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplateLoadResult;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcTemplateLoadContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.extractor.SingleFrameFeatureExtractor;
import com.bytedance.creationkit.domainservice.extractor.SingleFrameFeatureManager;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.manager.DitoUpdateData;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoLocatePlugin;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.EvilViewStatus;
import com.bytedance.ies.ugc.aweme.evil.debug.devtool.module.log.Level;
import com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoPageInfo;
import com.bytedance.locallife.tempo2.TempoTemplateCard;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.expose.ExposureManager;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imageformat.ImageFormat;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.minigame.merge.miniapp.view.revisit.InspireVideoAdSidebarRevisitView;
import com.minigame.merge.miniapp.view.revisit.InterstitialSidebarRevisitView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.pipelines.MixContentPipelineV2;
import com.ss.android.ugc.aweme.album.importpipeline.processors.MetaInfoProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.VideoCompileProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileReason;
import com.ss.android.ugc.aweme.album.importpipeline.tasks.video.VideoCompileTask;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.storypicture.StoryPictureCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.gif.GifCellUI;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKDefaultApplyGenericTemplateAction;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKProcessorApplyGenericTemplateAction;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.vesdk.VEMomentsAlgorithm;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public class ALambdaS311S0300000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(C575300Mab c575300Mab, AnimatedDrawable2 animatedDrawable2, ImageInfo imageInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = c575300Mab;
        this.l0 = animatedDrawable2;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(C1868540ycD c1868540ycD, EvilView evilView, C1017240cT9 c1017240cT9, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1868540ycD;
        this.l2 = evilView;
        this.l1 = c1017240cT9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(AbstractC1879160ytL abstractC1879160ytL, GenericTemplate genericTemplate, C1879100ytF c1879100ytF, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1879160ytL;
        this.l0 = genericTemplate;
        this.l2 = c1879100ytF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(AbstractC1879160ytL abstractC1879160ytL, GenericTemplate genericTemplate, CKDefaultApplyGenericTemplateAction cKDefaultApplyGenericTemplateAction, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1879160ytL;
        this.l0 = genericTemplate;
        this.l2 = cKDefaultApplyGenericTemplateAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(AbstractC1879160ytL abstractC1879160ytL, GenericTemplate genericTemplate, CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1879160ytL;
        this.l0 = genericTemplate;
        this.l2 = cKProcessorApplyGenericTemplateAction;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(AbstractC1879160ytL abstractC1879160ytL, GenericTemplate genericTemplate, ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1879160ytL;
        this.l0 = genericTemplate;
        this.l2 = applyGenericTemplateActionWithProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(AbstractC1879160ytL abstractC1879160ytL, GenericTemplate genericTemplate, OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC1879160ytL;
        this.l0 = genericTemplate;
        this.l2 = optimizeApplyGenericTemplateActionWithProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, VideoCompileProcessor videoCompileProcessor, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1880220yv3;
        this.l0 = c1879630yu6;
        this.l2 = videoCompileProcessor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, VideoCompileTask videoCompileTask, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1880220yv3;
        this.l0 = c1879630yu6;
        this.l2 = videoCompileTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(C1880570yvc c1880570yvc, MixContentPipelineV2 mixContentPipelineV2, CoroutineScope coroutineScope, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1880570yvc;
        this.l2 = mixContentPipelineV2;
        this.l1 = coroutineScope;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(SlcTemplateContext slcTemplateContext, IAction iAction, Map map, int i) {
        super(0);
        this.$t = i;
        this.l2 = slcTemplateContext;
        this.l1 = iAction;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(SlcECTagGroupLayoutBuilder slcECTagGroupLayoutBuilder, Integer num, Integer num2, int i) {
        super(0);
        this.$t = i;
        this.l2 = slcECTagGroupLayoutBuilder;
        this.l1 = num;
        this.l0 = num2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(SlcGeckoTemplatePageLoader slcGeckoTemplatePageLoader, SlcTemplateLoadContext slcTemplateLoadContext, SlcTemplateLoadResult slcTemplateLoadResult, int i) {
        super(0);
        this.$t = i;
        this.l2 = slcGeckoTemplatePageLoader;
        this.l0 = slcTemplateLoadContext;
        this.l1 = slcTemplateLoadResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(CubeContainerView cubeContainerView, CubeContainerView cubeContainerView2, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super LynxLoadConfig, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = cubeContainerView;
        this.l1 = cubeContainerView2;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(DitoFragment ditoFragment, DitoFragment ditoFragment2, List<BaseDitoModel<?>> list, Pair<? extends List<BaseDitoModel<?>>, ? extends List<DitoUpdateData>> pair) {
        super(0);
        this.$t = pair;
        this.l2 = ditoFragment;
        this.l0 = ditoFragment2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(EvilView evilView, Map map, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l2 = evilView;
        this.l0 = map;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView, com.bytedance.locallife.cube.view.CubeContainerView cubeContainerView2, com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super com.bytedance.locallife.cube.api.config.LynxLoadConfig, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = cubeContainerView;
        this.l1 = cubeContainerView2;
        this.l0 = cubeInternalSchemaModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(com.bytedance.locallife.dito.core.DitoFragment ditoFragment, com.bytedance.locallife.dito.core.DitoFragment ditoFragment2, List<com.bytedance.locallife.dito.model.BaseDitoModel<?>> list, Pair<? extends List<com.bytedance.locallife.dito.model.BaseDitoModel<?>>, ? extends List<com.bytedance.locallife.dito.core.manager.DitoUpdateData>> pair) {
        super(0);
        this.$t = pair;
        this.l2 = ditoFragment;
        this.l0 = ditoFragment2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(DitoViewModel ditoViewModel, DitoViewModel ditoViewModel2, com.bytedance.locallife.dito.model.BaseDitoModel<?> baseDitoModel, BaseDitoView<?> baseDitoView) {
        super(0);
        this.$t = baseDitoView;
        this.l2 = ditoViewModel;
        this.l1 = ditoViewModel2;
        this.l0 = baseDitoModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(TempoView tempoView, TempoTemplateCard tempoTemplateCard, C1869440ydf c1869440ydf, int i) {
        super(0);
        this.$t = i;
        this.l1 = tempoView;
        this.l0 = tempoTemplateCard;
        this.l2 = c1869440ydf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(ProtoNode protoNode, ProtoNode protoNode2, Ref.ObjectRef<String> objectRef, C1869920yeR c1869920yeR) {
        super(0);
        this.$t = c1869920yeR;
        this.l0 = protoNode;
        this.l2 = protoNode2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(InspireVideoAdSidebarRevisitView inspireVideoAdSidebarRevisitView, InspireVideoAdSidebarRevisitView inspireVideoAdSidebarRevisitView2, C192199101a c192199101a, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = inspireVideoAdSidebarRevisitView;
        this.l0 = inspireVideoAdSidebarRevisitView2;
        this.l1 = c192199101a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(InterstitialSidebarRevisitView interstitialSidebarRevisitView, InterstitialSidebarRevisitView interstitialSidebarRevisitView2, C192199101a c192199101a, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = interstitialSidebarRevisitView;
        this.l0 = interstitialSidebarRevisitView2;
        this.l1 = c192199101a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(InterstitialSidebarRevisitView interstitialSidebarRevisitView, InterstitialSidebarRevisitView interstitialSidebarRevisitView2, LottieResult<LottieComposition> lottieResult, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = interstitialSidebarRevisitView;
        this.l1 = interstitialSidebarRevisitView2;
        this.l0 = lottieResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(UrlModel urlModel, AnimatedDrawable2 animatedDrawable2, ImageInfo imageInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = urlModel;
        this.l0 = animatedDrawable2;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(StoryPictureCellUI storyPictureCellUI, AnimatedDrawable2 animatedDrawable2, ImageInfo imageInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = storyPictureCellUI;
        this.l0 = animatedDrawable2;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(GifCellUI gifCellUI, AnimatedDrawable2 animatedDrawable2, ImageInfo imageInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = gifCellUI;
        this.l0 = animatedDrawable2;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(FrescoLoadParams frescoLoadParams, AnimatedDrawable2 animatedDrawable2, ImageInfo imageInfo, int i) {
        super(0);
        this.$t = i;
        this.l2 = frescoLoadParams;
        this.l0 = animatedDrawable2;
        this.l1 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(Status status, GenericTemplate genericTemplate, OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l1 = status;
        this.l0 = genericTemplate;
        this.l2 = optimizeApplyGenericTemplateActionWithProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction, GenericTemplate genericTemplate, TaskStatus taskStatus, int i) {
        super(0);
        this.$t = i;
        this.l2 = cKProcessorApplyGenericTemplateAction;
        this.l0 = genericTemplate;
        this.l1 = taskStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, GenericTemplate genericTemplate, TaskStatus taskStatus, int i) {
        super(0);
        this.$t = i;
        this.l2 = optimizeApplyGenericTemplateActionWithProcess;
        this.l0 = genericTemplate;
        this.l1 = taskStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(Map map, Map<String, Object> map2, DitoLocatePlugin ditoLocatePlugin, C1911940zkD c1911940zkD) {
        super(0);
        this.$t = c1911940zkD;
        this.l0 = map;
        this.l2 = map2;
        this.l1 = ditoLocatePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(Map map, Map<String, Object> map2, com.bytedance.locallife.dito.common.plugin.DitoLocatePlugin ditoLocatePlugin, C1911960zkF c1911960zkF) {
        super(0);
        this.$t = c1911960zkF;
        this.l0 = map;
        this.l2 = map2;
        this.l1 = ditoLocatePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(Ref.ObjectRef objectRef, Ref.ObjectRef<List<?>> objectRef2, ProtoNode protoNode, C1869920yeR c1869920yeR) {
        super(0);
        this.$t = c1869920yeR;
        this.l0 = objectRef;
        this.l1 = objectRef2;
        this.l2 = protoNode;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        IPoiLynxKitDelegate cubeInst = ((com.bytedance.locallife.cube.view.CubeContainerView) aLambdaS311S0300000_37.l2).getCubeInst();
        if (cubeInst != null) {
            cubeInst.load((com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel) aLambdaS311S0300000_37.l1, (Function1) aLambdaS311S0300000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction = (CKProcessorApplyGenericTemplateAction) aLambdaS311S0300000_37.l2;
        if (cKProcessorApplyGenericTemplateAction.LJIIIZ) {
            cKProcessorApplyGenericTemplateAction.LIZLLL((GenericTemplate) aLambdaS311S0300000_37.l0, new C1879250ytU((TaskStatus) aLambdaS311S0300000_37.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate cubeInst = ((CubeContainerView) aLambdaS311S0300000_37.l2).getCubeInst();
        if (cubeInst != null) {
            cubeInst.load((CubeInternalSchemaModel) aLambdaS311S0300000_37.l1, (Function1) aLambdaS311S0300000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2;
        if (optimizeApplyGenericTemplateActionWithProcess.LJIIIZ) {
            optimizeApplyGenericTemplateActionWithProcess.LJFF((GenericTemplate) aLambdaS311S0300000_37.l0, new C1879250ytU((TaskStatus) aLambdaS311S0300000_37.l1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        IEffectPlatformBaseListener iEffectPlatformBaseListener = (IEffectPlatformBaseListener) aLambdaS311S0300000_37.l1;
        if (iEffectPlatformBaseListener != null) {
            iEffectPlatformBaseListener.onFail((String[]) aLambdaS311S0300000_37.l2, new ExceptionResult((Exception) aLambdaS311S0300000_37.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        DefaultPipeLineController defaultPipeLineController = DefaultPipeLineController.LIZ;
        DefaultPipeLineController.LIZJ((EvilView) aLambdaS311S0300000_37.l2, (Map) aLambdaS311S0300000_37.l0, new ALambdaS868S0100000_37(aLambdaS311S0300000_37, 119));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ExposureManager) aLambdaS311S0300000_37.l2).LIZ.LIZJ.LJIIJJI);
        sb.append(":do disExposureAction in disAll,tempoKey:");
        sb.append(((NodeHolder) aLambdaS311S0300000_37.l1).LJ);
        sb.append(",callbackName:");
        sb.append(((C1759060vld) aLambdaS311S0300000_37.l0).LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ExposureManager) aLambdaS311S0300000_37.l2).LIZ.LIZJ.LJIIJJI);
        sb.append(":do disExposureAction,tempoKey:");
        sb.append(((NodeHolder) aLambdaS311S0300000_37.l1).LJ);
        sb.append(",callbackName:");
        sb.append(((C1759060vld) aLambdaS311S0300000_37.l0).LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((InspireVideoAdSidebarRevisitView) aLambdaS311S0300000_37.l2).LIZJ(R.id.qxo);
        Object value = ((LottieResult) aLambdaS311S0300000_37.l1).getValue();
        Intrinsics.checkNotNull(value);
        lottieAnimationView.setComposition((LottieComposition) value);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((InspireVideoAdSidebarRevisitView) aLambdaS311S0300000_37.l2).LIZJ(R.id.qxo), null);
        ((Function0) aLambdaS311S0300000_37.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ((InterstitialSidebarRevisitView) aLambdaS311S0300000_37.l2).LIZJ(R.id.qxo);
        Object value = ((LottieResult) aLambdaS311S0300000_37.l1).getValue();
        Intrinsics.checkNotNull(value);
        lottieAnimationView.setComposition((LottieComposition) value);
        ((Function0) aLambdaS311S0300000_37.l0).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        SingleFrameFeatureExtractor singleFrameFeatureExtractor = (SingleFrameFeatureExtractor) aLambdaS311S0300000_37.l1;
        singleFrameFeatureExtractor.getClass();
        C1874860ymP.LIZLLL("SingleFrameFeature", "release[]");
        singleFrameFeatureExtractor.LIZLLL().countDown();
        ((VEMomentsAlgorithm) singleFrameFeatureExtractor.LJFF.getValue()).destroyAlgorithm();
        singleFrameFeatureExtractor.LJI = null;
        ExecutorService executorService = singleFrameFeatureExtractor.LJIJJLI;
        if (executorService != null) {
            executorService.shutdown();
        }
        singleFrameFeatureExtractor.LJIJJLI = null;
        ((SingleFrameFeatureManager) aLambdaS311S0300000_37.l2).LIZIZ.remove((Asset) aLambdaS311S0300000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        ((GenericTemplate) aLambdaS311S0300000_37.l0).setTask(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        InterfaceC1879140ytJ interfaceC1879140ytJ = ((C1879100ytF) aLambdaS311S0300000_37.l2).LIZIZ;
        if (interfaceC1879140ytJ != null) {
            interfaceC1879140ytJ.LIZIZ((GenericTemplate) aLambdaS311S0300000_37.l0, ((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateStatus TaskStatus=");
        sb.append(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        ((GenericTemplate) aLambdaS311S0300000_37.l0).setTask(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        InterfaceC1879140ytJ interfaceC1879140ytJ = ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2).LIZIZ;
        if (interfaceC1879140ytJ != null) {
            interfaceC1879140ytJ.LIZIZ((GenericTemplate) aLambdaS311S0300000_37.l0, ((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = null;
        if (((IAction) aLambdaS311S0300000_37.l1) instanceof SlcCommonAction) {
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(((SlcCommonAction) ((IAction) aLambdaS311S0300000_37.l1)).getData()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.con5.SlcTemplateContext$reportActionTypeEmptyEvent$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.assertNotPossible(th, AFLambdaS335S0000000_37.get$arr$(28));
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            }
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject((Map) aLambdaS311S0300000_37.l0));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.eco.arc.sl.ren.con5.SlcTemplateContext$reportActionTypeEmptyEvent$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th2, AFLambdaS335S0000000_37.get$arr$(27));
        }
        SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
        new SlcMonitorEvent(slcEventHelper.buildCommonCategory((SlcTemplateContext) aLambdaS311S0300000_37.l2), "bind", "action_type_empty", null, null, slcEventHelper.buildCommonExtraLog((SlcTemplateContext) aLambdaS311S0300000_37.l2), null, null, null, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, 472, null).report();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlcECTagGroupLayoutBuilder,buildLayoutInfo,measureSpec is null,");
        sb.append("lastWidthMeasureSpec:");
        sb.append((Integer) aLambdaS311S0300000_37.l1);
        sb.append(",lastHeightMeasureSpec:");
        sb.append((Integer) aLambdaS311S0300000_37.l0);
        sb.append(',');
        sb.append("biz:");
        sb.append(((SlcECTagGroupLayoutBuilder) aLambdaS311S0300000_37.l2).LJJIIJ.getRenderContext().getBiz());
        sb.append(",templateName:");
        sb.append(((SlcECTagGroupLayoutBuilder) aLambdaS311S0300000_37.l2).LJJIIJ.getTemplateName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        C1910400zhj c1910400zhjKV = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS311S0300000_37.l2).KV();
        List dataList = (List) aLambdaS311S0300000_37.l0;
        c1910400zhjKV.getClass();
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ((ArrayList) c1910400zhjKV.c).clear();
        ((ArrayList) c1910400zhjKV.c).addAll(dataList);
        c1910400zhjKV.notifyDataSetChanged();
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS311S0300000_37.l2).PV().LJLL().setValue((List) aLambdaS311S0300000_37.l0);
        if (((Pair) aLambdaS311S0300000_37.l1).getSecond() == null) {
            ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS311S0300000_37.l2).getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((TempoView) aLambdaS311S0300000_37.l1).getLoadTag());
        sb.append("]update,componentName:");
        C1869700ye5 c1869700ye5 = ((TempoTemplateCard) aLambdaS311S0300000_37.l0).LJFF.get(((C1869440ydf) aLambdaS311S0300000_37.l2).LIZ);
        if (c1869700ye5 != null) {
            str = c1869700ye5.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(",data:");
        sb.append(((C1869440ydf) aLambdaS311S0300000_37.l2).LIZIZ);
        sb.append(",instanceId:");
        sb.append(((C1869440ydf) aLambdaS311S0300000_37.l2).LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repeat result:");
        List list = (List) ((Ref.ObjectRef) aLambdaS311S0300000_37.l0).element;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(",id:");
        sb.append(((ProtoNode) aLambdaS311S0300000_37.l1).getId());
        sb.append(",suffix:");
        sb.append((C1869920yeR) aLambdaS311S0300000_37.l2);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("block node,id:");
        sb.append(((ProtoNode) aLambdaS311S0300000_37.l0).getId());
        sb.append(",superNodeId:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS311S0300000_37.l2).element);
        sb.append(",suffix:(");
        sb.append(((C1869920yeR) aLambdaS311S0300000_37.l1).LIZ);
        sb.append(',');
        sb.append(((C1869920yeR) aLambdaS311S0300000_37.l1).LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        int i;
        Function2[] function2Arr;
        ((SlcGeckoTemplatePageLoader) aLambdaS311S0300000_37.l2).LIZJ.remove(((SlcTemplateLoadContext) aLambdaS311S0300000_37.l0).LJIILL);
        SlcTemplateLoadContext slcTemplateLoadContext = (SlcTemplateLoadContext) aLambdaS311S0300000_37.l0;
        SlcTemplateLoadResult slcTemplateLoadResult = (SlcTemplateLoadResult) aLambdaS311S0300000_37.l1;
        synchronized (slcTemplateLoadContext) {
            Object[] array = slcTemplateLoadContext.LJFF().toArray(new Function2[0]);
            if (array != null) {
                function2Arr = (Function2[]) array;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        }
        for (Function2 function2 : function2Arr) {
            if (function2 != null) {
                function2.invoke(slcTemplateLoadResult, null);
            } else {
                SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(69));
            }
        }
        slcTemplateLoadContext.LJIIIIZZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("basic node,id:");
        sb.append(((ProtoNode) aLambdaS311S0300000_37.l0).getId());
        sb.append(",tag:");
        sb.append(((BaseProtoNode) ((ProtoNode) aLambdaS311S0300000_37.l0)).getTagName());
        sb.append(",superNodeId:");
        sb.append((String) ((Ref.ObjectRef) aLambdaS311S0300000_37.l2).element);
        sb.append(",suffix:(");
        sb.append(((C1869920yeR) aLambdaS311S0300000_37.l1).LIZ);
        sb.append(',');
        sb.append(((C1869920yeR) aLambdaS311S0300000_37.l1).LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        LottieResult<LottieComposition> lottieResultFromUrlSync = LottieCompositionFactory.fromUrlSync(((InspireVideoAdSidebarRevisitView) aLambdaS311S0300000_37.l2).getContext(), ((C192199101a) aLambdaS311S0300000_37.l0).LJ());
        if (lottieResultFromUrlSync.getException() == null && lottieResultFromUrlSync.getValue() != null) {
            BdpPool.runOnMain(new ALambdaS311S0300000_37((InspireVideoAdSidebarRevisitView) aLambdaS311S0300000_37.l2, (InspireVideoAdSidebarRevisitView) lottieResultFromUrlSync, (LottieResult<LottieComposition>) aLambdaS311S0300000_37.l1, (Function0<Unit>) 21));
        } else {
            BdpLogger.e("InspireVideoAdSidebarRevisitView", "load lottie file failed.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        LottieResult<LottieComposition> lottieResultFromUrlSync = LottieCompositionFactory.fromUrlSync(((InterstitialSidebarRevisitView) aLambdaS311S0300000_37.l2).getContext(), ((C192199101a) aLambdaS311S0300000_37.l0).LJ());
        if (lottieResultFromUrlSync.getException() == null && lottieResultFromUrlSync.getValue() != null) {
            BdpPool.runOnMain(new ALambdaS311S0300000_37((InterstitialSidebarRevisitView) aLambdaS311S0300000_37.l2, (InterstitialSidebarRevisitView) lottieResultFromUrlSync, (LottieResult<LottieComposition>) aLambdaS311S0300000_37.l1, (Function0<Unit>) 23));
        } else {
            BdpLogger.e("InterstitialSidebarRevisitView", "load lottie file failed.");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        C376430Eic c376430Eic = new C376430Eic();
        if (C1880310yvC.LIZ((C1880570yvc) aLambdaS311S0300000_37.l0)) {
            List<TarotProcessorScene> list = ((MixContentPipelineV2) aLambdaS311S0300000_37.l2).LJ;
            CoroutineScope coroutineScope = (CoroutineScope) aLambdaS311S0300000_37.l1;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                TarotPipelineProcessor tarotPipelineProcessorLIZ = C1879900yuX.LIZ((TarotProcessorScene) it.next(), coroutineScope);
                if (tarotPipelineProcessorLIZ != null) {
                    c376430Eic.LIZ(tarotPipelineProcessorLIZ);
                }
            }
        } else if (C1880310yvC.LIZIZ((C1880570yvc) aLambdaS311S0300000_37.l0)) {
            List<TarotProcessorScene> list2 = ((MixContentPipelineV2) aLambdaS311S0300000_37.l2).LJFF;
            CoroutineScope coroutineScope2 = (CoroutineScope) aLambdaS311S0300000_37.l1;
            Iterator<T> it2 = list2.iterator();
            while (it2.hasNext()) {
                TarotPipelineProcessor tarotPipelineProcessorLIZ2 = C1879900yuX.LIZ((TarotProcessorScene) it2.next(), coroutineScope2);
                if (tarotPipelineProcessorLIZ2 != null) {
                    c376430Eic.LIZ(tarotPipelineProcessorLIZ2);
                }
            }
        }
        c376430Eic.LIZ(new MetaInfoProcessor((CoroutineScope) aLambdaS311S0300000_37.l1, ((MixContentPipelineV2) aLambdaS311S0300000_37.l2).LJI));
        return c376430Eic;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        String str = ((C1880220yv3) aLambdaS311S0300000_37.l1).LIZ;
        String string = ((C1879630yu6) aLambdaS311S0300000_37.l0).LIZ.toString();
        RenderChangeFrom renderChangeFrom = new RenderChangeFrom(RenderBuz.ALBUM_COMPILE, RenderOp.REPLACE_MATERIAL);
        VideoCompileProcessor videoCompileProcessor = (VideoCompileProcessor) aLambdaS311S0300000_37.l2;
        C1879630yu6 c1879630yu6 = (C1879630yu6) aLambdaS311S0300000_37.l0;
        videoCompileProcessor.getClass();
        int i = c1879630yu6.LIZIZ.LJIILL;
        String str2 = c1879630yu6.LJI().LIZ;
        if (str2 == null) {
            str2 = "";
        }
        VideoQualityChangelogReport.LIZIZ(str, string, renderChangeFrom, C1279310jHq.LIZ(new VideoCompileReason(i, str2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        String str = ((C1880220yv3) aLambdaS311S0300000_37.l1).LIZ;
        String string = ((C1879630yu6) aLambdaS311S0300000_37.l0).LIZ.toString();
        RenderChangeFrom renderChangeFrom = new RenderChangeFrom(RenderBuz.ALBUM_COMPILE, RenderOp.REPLACE_MATERIAL);
        VideoCompileTask videoCompileTask = (VideoCompileTask) aLambdaS311S0300000_37.l2;
        C1879630yu6 c1879630yu6 = (C1879630yu6) aLambdaS311S0300000_37.l0;
        videoCompileTask.getClass();
        int i = c1879630yu6.LIZIZ.LJIILL;
        String str2 = c1879630yu6.LJI().LIZ;
        if (str2 == null) {
            str2 = "";
        }
        VideoQualityChangelogReport.LIZIZ(str, string, renderChangeFrom, C1279310jHq.LIZ(new VideoCompileReason(i, str2)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Long lValueOf;
        UrlModel url;
        Pair[] pairArr = new Pair[2];
        StoryPictureContent storyPictureContent = ((StoryPictureCellUI) aLambdaS311S0300000_37.l2).getStoryPictureContent();
        Boolean boolValueOf = null;
        ImageFormat imageFormat = null;
        if (storyPictureContent != null && (url = storyPictureContent.getUrl()) != null) {
            lValueOf = Long.valueOf(url.getSize());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("size", String.valueOf(lValueOf));
        InterfaceC1890070zAw bitmapFrameCache = ((AnimatedDrawable2) aLambdaS311S0300000_37.l0).getBitmapFrameCache();
        if (bitmapFrameCache != null) {
            ImageInfo imageInfo = (ImageInfo) aLambdaS311S0300000_37.l1;
            if (imageInfo != null) {
                imageFormat = imageInfo.getImageFormat();
            }
            boolValueOf = Boolean.valueOf(bitmapFrameCache.LJI(0, imageFormat, false));
        }
        pairArr[1] = TuplesKt.to("cached", String.valueOf(boolValueOf));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Long lValueOf;
        Pair[] pairArr = new Pair[2];
        UrlModel urlModel = ((FrescoLoadParams) aLambdaS311S0300000_37.l2).LIZJ;
        Boolean boolValueOf = null;
        ImageFormat imageFormat = null;
        if (urlModel != null) {
            lValueOf = Long.valueOf(urlModel.getSize());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("size", String.valueOf(lValueOf));
        InterfaceC1890070zAw bitmapFrameCache = ((AnimatedDrawable2) aLambdaS311S0300000_37.l0).getBitmapFrameCache();
        if (bitmapFrameCache != null) {
            ImageInfo imageInfo = (ImageInfo) aLambdaS311S0300000_37.l1;
            if (imageInfo != null) {
                imageFormat = imageInfo.getImageFormat();
            }
            boolValueOf = Boolean.valueOf(bitmapFrameCache.LJI(0, imageFormat, false));
        }
        pairArr[1] = TuplesKt.to("cached", String.valueOf(boolValueOf));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Long lValueOf;
        Pair[] pairArr = new Pair[2];
        UrlModel urlModel = ((GifCellUI) aLambdaS311S0300000_37.l2).urlModel;
        Boolean boolValueOf = null;
        ImageFormat imageFormat = null;
        if (urlModel != null) {
            lValueOf = Long.valueOf(urlModel.getSize());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("size", String.valueOf(lValueOf));
        InterfaceC1890070zAw bitmapFrameCache = ((AnimatedDrawable2) aLambdaS311S0300000_37.l0).getBitmapFrameCache();
        if (bitmapFrameCache != null) {
            ImageInfo imageInfo = (ImageInfo) aLambdaS311S0300000_37.l1;
            if (imageInfo != null) {
                imageFormat = imageInfo.getImageFormat();
            }
            boolValueOf = Boolean.valueOf(bitmapFrameCache.LJI(0, imageFormat, false));
        }
        pairArr[1] = TuplesKt.to("cached", String.valueOf(boolValueOf));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("size", String.valueOf(((UrlModel) aLambdaS311S0300000_37.l2).getSize()));
        InterfaceC1890070zAw bitmapFrameCache = ((AnimatedDrawable2) aLambdaS311S0300000_37.l0).getBitmapFrameCache();
        Boolean boolValueOf = null;
        ImageFormat imageFormat = null;
        if (bitmapFrameCache != null) {
            ImageInfo imageInfo = (ImageInfo) aLambdaS311S0300000_37.l1;
            if (imageInfo != null) {
                imageFormat = imageInfo.getImageFormat();
            }
            boolValueOf = Boolean.valueOf(bitmapFrameCache.LJI(0, imageFormat, false));
        }
        pairArr[1] = TuplesKt.to("cached", String.valueOf(boolValueOf));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Long lValueOf;
        UrlModel url;
        Pair[] pairArr = new Pair[2];
        StoryPictureContent storyPictureContent = ((C575300Mab) aLambdaS311S0300000_37.l2).T4;
        Boolean boolValueOf = null;
        ImageFormat imageFormat = null;
        if (storyPictureContent != null && (url = storyPictureContent.getUrl()) != null) {
            lValueOf = Long.valueOf(url.getSize());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("size", String.valueOf(lValueOf));
        InterfaceC1890070zAw bitmapFrameCache = ((AnimatedDrawable2) aLambdaS311S0300000_37.l0).getBitmapFrameCache();
        if (bitmapFrameCache != null) {
            ImageInfo imageInfo = (ImageInfo) aLambdaS311S0300000_37.l1;
            if (imageInfo != null) {
                imageFormat = imageInfo.getImageFormat();
            }
            boolValueOf = Boolean.valueOf(bitmapFrameCache.LJI(0, imageFormat, false));
        }
        pairArr[1] = TuplesKt.to("cached", String.valueOf(boolValueOf));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Long lValueOf;
        Pair[] pairArr = new Pair[2];
        UrlModel urlModel = ((FrescoLoadParams) aLambdaS311S0300000_37.l2).LIZJ;
        Boolean boolValueOf = null;
        ImageFormat imageFormat = null;
        if (urlModel != null) {
            lValueOf = Long.valueOf(urlModel.getSize());
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("size", String.valueOf(lValueOf));
        InterfaceC1890070zAw bitmapFrameCache = ((AnimatedDrawable2) aLambdaS311S0300000_37.l0).getBitmapFrameCache();
        if (bitmapFrameCache != null) {
            ImageInfo imageInfo = (ImageInfo) aLambdaS311S0300000_37.l1;
            if (imageInfo != null) {
                imageFormat = imageInfo.getImageFormat();
            }
            boolValueOf = Boolean.valueOf(bitmapFrameCache.LJI(0, imageFormat, false));
        }
        pairArr[1] = TuplesKt.to("cached", String.valueOf(boolValueOf));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CKDefaultApplyAction updateStatus TaskStatus=");
        sb.append(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        sb.append(" title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS311S0300000_37.l0).getGenericTemplateModel();
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZIZ(StringBuilderCache.release(sb));
        ((GenericTemplate) aLambdaS311S0300000_37.l0).setTask(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        ((CKDefaultApplyGenericTemplateAction) aLambdaS311S0300000_37.l2).LIZIZ.LIZIZ((GenericTemplate) aLambdaS311S0300000_37.l0, ((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        String title;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CKProcessorApplyAction updateStatus TaskStatus=");
        sb.append(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        sb.append(" title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS311S0300000_37.l0).getGenericTemplateModel();
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZIZ(StringBuilderCache.release(sb));
        ((GenericTemplate) aLambdaS311S0300000_37.l0).setTask(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        ((CKProcessorApplyGenericTemplateAction) aLambdaS311S0300000_37.l2).LIZIZ.LIZIZ((GenericTemplate) aLambdaS311S0300000_37.l0, ((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS311S0300000_37.l1).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS311S0300000_37.l1).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.APPLY_FAIL, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS311S0300000_37.l1).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, Status.APPLY_FAIL, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2).LJI((GenericTemplate) aLambdaS311S0300000_37.l1, new C1879240ytT(taskStatus, (NPError) aLambdaS311S0300000_37.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskStatus=");
        sb.append(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        log.d("ApplyGenericTemplate", StringBuilderCache.release(sb));
        ((GenericTemplate) aLambdaS311S0300000_37.l0).setTask(((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        InterfaceC1879140ytJ interfaceC1879140ytJ = ((ApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2).LIZIZ;
        if (interfaceC1879140ytJ != null) {
            interfaceC1879140ytJ.LIZIZ((GenericTemplate) aLambdaS311S0300000_37.l0, ((AbstractC1879160ytL) aLambdaS311S0300000_37.l1).LIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        C1910210zhQ c1910210zhQJV = ((DitoFragment) aLambdaS311S0300000_37.l2).JV();
        List dataList = (List) aLambdaS311S0300000_37.l0;
        c1910210zhQJV.getClass();
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ((ArrayList) c1910210zhQJV.c).clear();
        ((ArrayList) c1910210zhQJV.c).addAll(dataList);
        c1910210zhQJV.notifyDataSetChanged();
        ((DitoFragment) aLambdaS311S0300000_37.l2).OV().LJLJLLL().setValue((List) aLambdaS311S0300000_37.l0);
        if (((Pair) aLambdaS311S0300000_37.l1).getSecond() == null) {
            ((DitoFragment) aLambdaS311S0300000_37.l2).getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        boolean z;
        C1279420jI1 data;
        JsonObject jsonObject;
        String str;
        ReadableArray readableArray = (ReadableArray) aLambdaS311S0300000_37.l1;
        ArrayList<Object> arrayListAsArrayList = null;
        if (readableArray != null) {
            arrayListAsArrayList = readableArray.asArrayList();
        }
        if (arrayListAsArrayList != null && !arrayListAsArrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        C1910330zhc treeNode = ((DitoLynxNativeModule) aLambdaS311S0300000_37.l2).getTreeNode();
        if (treeNode != null) {
            for (C1910330zhc c1910330zhc = treeNode.LIZJ; c1910330zhc != null; c1910330zhc = c1910330zhc.LIZJ) {
                DitoNode ditoNode = c1910330zhc.LIZ;
                if (ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null) {
                    if (z) {
                        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                            Intrinsics.checkNotNullExpressionValue(entry, "it.entrySet()");
                            String key = entry.getKey();
                            JsonElement value = entry.getValue();
                            if (!javaOnlyMap.containsKey(key) && value != null) {
                                javaOnlyMap.put(key, value.toString());
                            }
                        }
                    } else if (arrayListAsArrayList != null) {
                        Iterator<Object> it = arrayListAsArrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if ((next instanceof String) && (str = (String) next) != null) {
                                JsonElement jsonElement = jsonObject.get(str);
                                if (!javaOnlyMap.containsKey(str) && jsonElement != null) {
                                    javaOnlyMap.put(str, jsonElement.toString());
                                }
                            }
                        }
                    }
                }
            }
        }
        ((Callback) aLambdaS311S0300000_37.l0).invoke(javaOnlyMap);
        return Unit.INSTANCE;
    }

    public static final Object invoke$13(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        boolean zAreEqual;
        Map<String, Object> data;
        DitoPageInfo ditoPageInfoLIZ = C1912220zkf.LIZ((DitoViewModel) aLambdaS311S0300000_37.l2);
        if (ditoPageInfoLIZ != null && (data = ditoPageInfoLIZ.getData()) != null) {
            zAreEqual = Intrinsics.areEqual(data.get("_dito_enable_preset_height_cache"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            Dito dito = Dito.LIZ;
            InterfaceC1912420zkz interfaceC1912420zkzLJI = C1912680zlP.LJI();
            if (interfaceC1912420zkzLJI != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS311S0300000_37.l1).LIZIZ.LIZIZ);
                sb.append(" 页面特性未开");
                ((C1912610zlI) interfaceC1912420zkzLJI).LIZJ("DitoPresetSizeCacheConfig", StringBuilderCache.release(sb));
            }
            return Boolean.FALSE;
        }
        C1910330zhc c1910330zhc = ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS311S0300000_37.l1).LIZIZ;
        c1910330zhc.getClass();
        if (!Intrinsics.areEqual(C1910330zhc.LJIIIIZZ(c1910330zhc), "body")) {
            Dito dito2 = Dito.LIZ;
            InterfaceC1912420zkz interfaceC1912420zkzLJI2 = C1912680zlP.LJI();
            if (interfaceC1912420zkzLJI2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS311S0300000_37.l1).LIZIZ.LIZIZ);
                sb2.append(" 非body容器");
                ((C1912610zlI) interfaceC1912420zkzLJI2).LIZJ("DitoPresetSizeCacheConfig", StringBuilderCache.release(sb2));
            }
            return Boolean.FALSE;
        }
        DitoNode ditoNode = ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS311S0300000_37.l1).LIZIZ.LIZ;
        if (ditoNode != null && Intrinsics.areEqual(ditoNode.isPresetSizeCacheEnable(), Boolean.FALSE)) {
            Dito dito3 = Dito.LIZ;
            InterfaceC1912420zkz interfaceC1912420zkzLJI3 = C1912680zlP.LJI();
            if (interfaceC1912420zkzLJI3 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS311S0300000_37.l1).LIZIZ.LIZIZ);
                sb3.append(" 组件特性关闭");
                ((C1912610zlI) interfaceC1912420zkzLJI3).LIZJ("DitoPresetSizeCacheConfig", StringBuilderCache.release(sb3));
            }
            return Boolean.FALSE;
        }
        return Boolean.valueOf(((DitoViewModel) aLambdaS311S0300000_37.l2).a.oW((BaseDitoView) aLambdaS311S0300000_37.l0, (com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS311S0300000_37.l1));
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        Status status;
        String title;
        TaskStatus taskStatus;
        TaskStatus task = ((GenericTemplate) aLambdaS311S0300000_37.l1).getTask();
        String template_id = null;
        if (task != null) {
            status = task.getStatus();
        } else {
            status = null;
        }
        if (status != Status.REMOVE_START) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【applyFail】 genericTemplate.task = ");
            sb.append(((GenericTemplate) aLambdaS311S0300000_37.l1).getTask());
            sb.append(", title=");
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS311S0300000_37.l1).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                title = genericTemplateModel.getTitle();
            } else {
                title = null;
            }
            sb.append(title);
            C545170LJo.LIZ(StringBuilderCache.release(sb));
            if (((GenericTemplate) aLambdaS311S0300000_37.l1).getTask() != null) {
                TaskStatus task2 = ((GenericTemplate) aLambdaS311S0300000_37.l1).getTask();
                Intrinsics.checkNotNull(task2);
                taskStatus = TaskStatus.LIZ(task2, 0L, false, Status.APPLY_FAIL, false, false, null, 0L, false, null, 32759);
            } else {
                CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS311S0300000_37.l1).getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    template_id = genericTemplateModel2.getTemplate_id();
                }
                Status status2 = Status.APPLY_FAIL;
                OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2;
                taskStatus = new TaskStatus(0L, template_id, false, status2, false, false, null, 0L, true, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
            }
            ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2).LJFF((GenericTemplate) aLambdaS311S0300000_37.l1, new C1879240ytT(taskStatus, (NPError) aLambdaS311S0300000_37.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        TaskStatus task;
        String title;
        TaskStatus taskStatus;
        CKGenericTemplateModel genericTemplateModel;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【remove】 removeUpdateStatus.task status:");
        sb.append((Status) aLambdaS311S0300000_37.l1);
        sb.append(' ');
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS311S0300000_37.l0;
        String template_id = null;
        if (genericTemplate != null) {
            task = genericTemplate.getTask();
        } else {
            task = null;
        }
        sb.append(task);
        sb.append(", title=");
        GenericTemplate genericTemplate2 = (GenericTemplate) aLambdaS311S0300000_37.l0;
        if (genericTemplate2 != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        GenericTemplate genericTemplate3 = ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2).LIZ.LIZIZ;
        if (genericTemplate3.getTask() != null) {
            TaskStatus task2 = genericTemplate3.getTask();
            Intrinsics.checkNotNull(task2);
            taskStatus = TaskStatus.LIZ(task2, 0L, false, (Status) aLambdaS311S0300000_37.l1, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel2 = genericTemplate3.getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            Status status = (Status) aLambdaS311S0300000_37.l1;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2;
            taskStatus = new TaskStatus(0L, template_id, false, status, false, false, null, 0L, true, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess2 = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS311S0300000_37.l2;
        optimizeApplyGenericTemplateActionWithProcess2.LJFF(optimizeApplyGenericTemplateActionWithProcess2.LIZ.LIZIZ, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS311S0300000_37 aLambdaS311S0300000_37) {
        boolean z;
        C1279410jI0 data;
        JsonObject jsonObject;
        String str;
        ReadableArray readableArray = (ReadableArray) aLambdaS311S0300000_37.l1;
        ArrayList<Object> arrayListAsArrayList = null;
        if (readableArray != null) {
            arrayListAsArrayList = readableArray.asArrayList();
        }
        if (arrayListAsArrayList != null && !arrayListAsArrayList.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        C1910320zhb treeNode = ((com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxNativeModule) aLambdaS311S0300000_37.l2).getTreeNode();
        if (treeNode != null) {
            for (C1910320zhb c1910320zhb = treeNode.LIZJ; c1910320zhb != null; c1910320zhb = c1910320zhb.LIZJ) {
                com.bytedance.ies.ugc.aweme.dito.data.DitoNode ditoNode = c1910320zhb.LIZ;
                if (ditoNode != null && (data = ditoNode.getData()) != null && (jsonObject = data.LIZ) != null) {
                    if (z) {
                        for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                            Intrinsics.checkNotNull(entry);
                            String key = entry.getKey();
                            JsonElement value = entry.getValue();
                            if (!javaOnlyMap.containsKey(key) && value != null) {
                                javaOnlyMap.put(key, value.toString());
                            }
                        }
                    } else if (arrayListAsArrayList != null) {
                        Iterator<Object> it = arrayListAsArrayList.iterator();
                        while (it.hasNext()) {
                            Object next = it.next();
                            if ((next instanceof String) && (str = (String) next) != null) {
                                JsonElement jsonElement = jsonObject.get(str);
                                if (!javaOnlyMap.containsKey(str) && jsonElement != null) {
                                    javaOnlyMap.put(str, jsonElement.toString());
                                }
                            }
                        }
                    }
                }
            }
        }
        ((Callback) aLambdaS311S0300000_37.l0).invoke(javaOnlyMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS311S0300000_37 aLambdaS311S0300000_37) throws JSONException {
        C1868540ycD c1868540ycD = (C1868540ycD) aLambdaS311S0300000_37.l0;
        if (!c1868540ycD.LJIIJJI.a) {
            JSONObject metricsInfo = c1868540ycD.LJIIIZ.LIZIZ();
            EvilView evilView = (EvilView) aLambdaS311S0300000_37.l2;
            C1017240cT9 loadResult = (C1017240cT9) aLambdaS311S0300000_37.l1;
            evilView.getClass();
            Intrinsics.checkNotNullParameter(loadResult, "loadResult");
            Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
            if (evilView.k != EvilViewStatus.LOADED_FAIL) {
                String str = evilView.b;
                Iterator<InterfaceC1868850yci> it = evilView.h.iterator();
                while (it.hasNext()) {
                    it.next().LIZ(str, loadResult, metricsInfo);
                }
            }
            if (C1873190yji.LIZIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("卡片加载成功，性能数据为：");
                sb.append(metricsInfo);
                String strRelease = StringBuilderCache.release(sb);
                C1868610ycK c1868610ycK = ((C1868540ycD) aLambdaS311S0300000_37.l0).LJIIJ;
                if (c1868610ycK != null) {
                    Level level = Level.Info;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                    Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
                    String name = threadCurrentThread.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "Thread.currentThread().name");
                    Thread threadCurrentThread2 = ThreadMethodProxy.currentThread();
                    Intrinsics.checkNotNullExpressionValue(threadCurrentThread2, "Thread.currentThread()");
                    c1868610ycK.LIZIZ(jCurrentTimeMillis, level, TrackLoadSettingsAtom.TYPE, strRelease, name, String.valueOf(threadCurrentThread2.getId()));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS311S0300000_37 r20) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS311S0300000_37.invoke$12(kotlin.jvm.internal.ALambdaS311S0300000_37):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS311S0300000_37 r20) {
        /*
            Method dump skipped, instructions count: 523
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS311S0300000_37.invoke$7(kotlin.jvm.internal.ALambdaS311S0300000_37):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(SingleFrameFeatureExtractor singleFrameFeatureExtractor, SingleFrameFeatureManager singleFrameFeatureManager, Asset asset, int i) {
        super(0);
        this.$t = i;
        this.l1 = singleFrameFeatureExtractor;
        this.l2 = singleFrameFeatureManager;
        this.l0 = asset;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(ReadableArray readableArray, com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxNativeModule ditoLynxNativeModule, Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l1 = readableArray;
        this.l2 = ditoLynxNativeModule;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(ReadableArray readableArray, DitoLynxNativeModule ditoLynxNativeModule, Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l1 = readableArray;
        this.l2 = ditoLynxNativeModule;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(IEffectPlatformBaseListener iEffectPlatformBaseListener, IEffectPlatformBaseListener<String[]> iEffectPlatformBaseListener2, String[] strArr, Exception exc) {
        super(0);
        this.$t = exc;
        this.l1 = iEffectPlatformBaseListener;
        this.l2 = iEffectPlatformBaseListener2;
        this.l0 = strArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(GenericTemplate genericTemplate, ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, NPError nPError, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplate;
        this.l2 = applyGenericTemplateActionWithProcess;
        this.l0 = nPError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(GenericTemplate genericTemplate, OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, NPError nPError, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplate;
        this.l2 = optimizeApplyGenericTemplateActionWithProcess;
        this.l0 = nPError;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS311S0300000_37(InspireVideoAdSidebarRevisitView inspireVideoAdSidebarRevisitView, InspireVideoAdSidebarRevisitView inspireVideoAdSidebarRevisitView2, LottieResult<LottieComposition> lottieResult, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = inspireVideoAdSidebarRevisitView;
        this.l1 = inspireVideoAdSidebarRevisitView2;
        this.l0 = lottieResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS311S0300000_37(ExposureManager exposureManager, NodeHolder nodeHolder, C1759060vld c1759060vld, int i) {
        super(0);
        this.$t = i;
        this.l2 = exposureManager;
        this.l1 = nodeHolder;
        this.l0 = c1759060vld;
    }
}
