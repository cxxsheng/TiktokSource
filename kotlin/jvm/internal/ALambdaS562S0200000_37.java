package kotlin.jvm.internal;

import X.AbstractC1869420ydd;
import X.C041T;
import X.C04B6;
import X.C0QWZ;
import X.C1233480i5v;
import X.C16PI;
import X.C16PJ;
import X.C1868370ybw;
import X.C1868410yc0;
import X.C1868540ycD;
import X.C1868610ycK;
import X.C1873090yjY;
import X.C1873100yjZ;
import X.C1877020ypt;
import X.C1879100ytF;
import X.C1879250ytU;
import X.C1879260ytV;
import X.C1879630yu6;
import X.C1880220yv3;
import X.C1882910yzO;
import X.C1885240z39;
import X.C1886280z4p;
import X.C1886490z5A;
import X.C1895570zJo;
import X.C1895700zK1;
import X.C1896230zKs;
import X.C1897960zNf;
import X.C1898030zNm;
import X.C1898140zNx;
import X.C1898500zOX;
import X.C1900540zRp;
import X.C1900580zRt;
import X.C1906200zax;
import X.C1906210zay;
import X.C1908530zei;
import X.C1910190zhO;
import X.C1910320zhb;
import X.C1910390zhi;
import X.C1910470zhq;
import X.C1912220zkf;
import X.C1914680zod;
import X.C1914690zoe;
import X.C1916390zrO;
import X.C1916670zrq;
import X.C1916950zsI;
import X.C1918120zuB;
import X.C1918150zuE;
import X.C2220671Bp0;
import X.C2268221DjV;
import X.C2320661Flt;
import X.C404190FmI;
import X.C545170LJo;
import X.C694510R5y;
import X.C731830SgU;
import X.C756970Tfw;
import X.C966610b9U;
import X.C966670b9a;
import X.C996070bv0;
import X.C996100bv3;
import X.InterfaceC1871030ygE;
import X.InterfaceC1871460ygv;
import X.InterfaceC1880350yvG;
import X.InterfaceC1886640z5P;
import X.InterfaceC1895210zJE;
import X.InterfaceC1900590zRu;
import X.InterfaceC404300FmT;
import X.InterfaceC404320FmV;
import X.InterfaceC687070QqU;
import X.InterfaceC740260Su5;
import Y.AObjectS174S0100000_37;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.imagex.opt.ECImageMultiSizeReuseOpt;
import com.bytedance.android.ec.core.imagex.tmplConv.ECImageXUrlEditorImpl;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.expr.SlcExprErrorInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcOnBlurAdapterInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.SlcElementContainer;
import com.bytedance.android.ecom.arch.slice.render.elements.asyncimage.SlcAsyncImageElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.image.SlcImageElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.scroll.SlcScrollElementView;
import com.bytedance.android.ecom.arch.slice.render.elements.text.SlcTextElementView;
import com.bytedance.android.ecom.arch.slice.render.event.SlcEventHelper;
import com.bytedance.android.ecom.arch.slice.render.event.monitor.SlcMonitorEvent;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcRenderErrorEvent;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor;
import com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcAnimationHelper;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeControllerBuilder;
import com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout;
import com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoTemplatePageLoader;
import com.bytedance.android.live.core.gl.core.scene.Scene;
import com.bytedance.android.live.core.gl.layer.AnimationLayer;
import com.bytedance.android.live.core.gl.model.Rectangle;
import com.bytedance.android.live.liveinteract.animation.glflymic.GLIconMoveAnimationTasklet;
import com.bytedance.android.live.liveinteract.animation.glflymic.GLMicSeatAnimationTasklet;
import com.bytedance.android.live.liveinteract.animation.glflymic.GLPathAnimationTasklet;
import com.bytedance.android.live.liveinteract.animation.glflymic.GLWebPAnimationTasklet;
import com.bytedance.android.live.soloktv.timeline.SoloKtvTimelineManager;
import com.bytedance.android.ug.Log;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.powerpreload.retrofit.RetrofitTask;
import com.bytedance.ies.ugc.aweme.cube.CubeContainerView;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.config.DitoQualityParamPlugin;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoPageInfo;
import com.bytedance.ies.ugc.aweme.dito.log.error.NoResponseDitoPageException;
import com.bytedance.ies.ugc.aweme.dito.lynx.AbsDitoBaseLynxView;
import com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxNativeModule;
import com.bytedance.ies.ugc.aweme.dito.lynx.DitoLynxView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.model.LynxDitoModel;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoCubeListenerPlugin;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.ies.ugc.aweme.evil.Card;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import com.bytedance.ies.ugc.aweme.evil.debug.api.ITempoTagShowService;
import com.bytedance.ies.ugc.aweme.evil.pipeline.DefaultPipeLineController$load$launch$1;
import com.bytedance.ies.ugc.aweme.evil.pipeline.task.NotificationsTaskKt;
import com.bytedance.ies.ugc.aweme.evil.view.EvilImageView$loadFromURL$controllerListener$1;
import com.bytedance.ies.ugc.aweme.evil.view.TempoHorizontalScrollView;
import com.bytedance.ies.ugc.aweme.evil.view.TempoScrollView;
import com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.locallife.dito.baseview.RoundLinearLayout;
import com.bytedance.locallife.dito.core.manager.DitoDataManager;
import com.bytedance.locallife.poi.poidetail.container.plugin.business.PoiBusinessHomedLiveFloatPlugin;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.expose.ExposureManager;
import com.bytedance.locallife.tempo2.node.BaseProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoNode;
import com.bytedance.locallife.tempo2.node.ProtoVarNode;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.TempoImageView;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.span.NetworkImageSpan;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.google.gson.Gson;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.root.SCSceneStateSaveStrategy;
import com.ss.android.ugc.aweme.album.importpipeline.pipelines.MixContentPipeline;
import com.ss.android.ugc.aweme.album.importpipeline.pipelines.MixContentPipelineV2;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagImages;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.memory.MemoryUtils;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.ugc.PoiUgcRateListScenePlugin;
import com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalAigc;
import com.ss.android.ugc.aweme.property.ToolsTemplateLoadingIntervalKoutu;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterListScene;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterPointKnowledgeViewHolder;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterPointViewHolder;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.Status;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.types.musicinfo.MusicInfoStickerHandler;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.biz.render.RenderOp;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.CKProcessorApplyGenericTemplateAction;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.ApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcess;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.edit.GenericTemplateEditComponent;
import com.ss.android.ugc.aweme.tools.infini.generictemplate.logic.AlbumAutoFilmPreload;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityChangelogReport;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.large.transaction.KevaDiskCache;
import com.ss.bytedance.ies.videoclip.api.export.ExportCallbackHandlerProxy;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import t.TimonTransmit;

/* loaded from: classes32.dex */
public class ALambdaS562S0200000_37 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(C996070bv0 c996070bv0, AbstractC1869420ydd abstractC1869420ydd, int i) {
        super(0);
        this.$t = i;
        this.l1 = c996070bv0;
        this.l0 = abstractC1869420ydd;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(C1880220yv3 c1880220yv3, C1879630yu6 c1879630yu6, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1880220yv3;
        this.l0 = c1879630yu6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(C1885240z39 c1885240z39, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1885240z39;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(C1886280z4p c1886280z4p, ImageRequest imageRequest, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1886280z4p;
        this.l1 = imageRequest;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(C1900580zRt c1900580zRt, C1900540zRp c1900540zRp, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1900580zRt;
        this.l0 = c1900540zRp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(C1908530zei c1908530zei, PoiUgcRateListScenePlugin poiUgcRateListScenePlugin, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1908530zei;
        this.l1 = poiUgcRateListScenePlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(Context context, C1873100yjZ c1873100yjZ, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c1873100yjZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(Context context, Context context2, AbsDitoBaseLynxView<T> absDitoBaseLynxView) {
        super(0);
        this.$t = absDitoBaseLynxView;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(Context context, Context context2, DitoLynxView<T> ditoLynxView) {
        super(0);
        this.$t = ditoLynxView;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(Context context, Context context2, com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView<T> absDitoBaseLynxView) {
        super(0);
        this.$t = absDitoBaseLynxView;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(Context context, Context context2, com.bytedance.locallife.dito.common.lynx.DitoLynxView<T> ditoLynxView) {
        super(0);
        this.$t = ditoLynxView;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(Bitmap bitmap, ALambdaS162S1100000_37 aLambdaS162S1100000_37, int i) {
        super(0);
        this.$t = i;
        this.l0 = bitmap;
        this.l1 = aLambdaS162S1100000_37;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(View view, Function0 function0, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ImageView imageView, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageView;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ImageView imageView, Drawable drawable, int i) {
        super(0);
        this.$t = i;
        this.l1 = imageView;
        this.l0 = drawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ImageView imageView, CloseableImage closeableImage, int i) {
        super(0);
        this.$t = i;
        this.l0 = imageView;
        this.l1 = closeableImage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ECImageXUrlEditorImpl.ECImageXTmplParamsEditor eCImageXTmplParamsEditor, ECImageXUrlEditorImpl eCImageXUrlEditorImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = eCImageXTmplParamsEditor;
        this.l1 = eCImageXUrlEditorImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcRenderContext slcRenderContext, SlcOnBlurAdapterInfo slcOnBlurAdapterInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcRenderContext;
        this.l0 = slcOnBlurAdapterInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcRenderContext slcRenderContext, SlcKeyboardMonitor.IKeyboardBehaviorListener iKeyboardBehaviorListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcRenderContext;
        this.l0 = iKeyboardBehaviorListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcTemplateContext slcTemplateContext, SlcExprErrorInfo slcExprErrorInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcTemplateContext;
        this.l0 = slcExprErrorInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcTemplateContext slcTemplateContext, SlcRenderErrorEvent slcRenderErrorEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcTemplateContext;
        this.l0 = slcRenderErrorEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcElementContainer slcElementContainer, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcElementContainer;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcAsyncImageElementView slcAsyncImageElementView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcAsyncImageElementView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcImageElementView slcImageElementView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcImageElementView;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcTextElementView slcTextElementView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcTextElementView;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcYogaLayout slcYogaLayout, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcYogaLayout;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcGeckoTemplatePageLoader slcGeckoTemplatePageLoader, SlcCreateViewInfo slcCreateViewInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcGeckoTemplatePageLoader;
        this.l0 = slcCreateViewInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GLIconMoveAnimationTasklet gLIconMoveAnimationTasklet, Rectangle rectangle, int i) {
        super(0);
        this.$t = i;
        this.l1 = gLIconMoveAnimationTasklet;
        this.l0 = rectangle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GLMicSeatAnimationTasklet gLMicSeatAnimationTasklet, Rectangle rectangle, int i) {
        super(0);
        this.$t = i;
        this.l1 = gLMicSeatAnimationTasklet;
        this.l0 = rectangle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GLPathAnimationTasklet gLPathAnimationTasklet, Rectangle rectangle, int i) {
        super(0);
        this.$t = i;
        this.l1 = gLPathAnimationTasklet;
        this.l0 = rectangle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GLWebPAnimationTasklet gLWebPAnimationTasklet, Rectangle rectangle, int i) {
        super(0);
        this.$t = i;
        this.l1 = gLWebPAnimationTasklet;
        this.l0 = rectangle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SoloKtvTimelineManager soloKtvTimelineManager, ExportCallbackHandlerProxy exportCallbackHandlerProxy, int i) {
        super(0);
        this.$t = i;
        this.l1 = soloKtvTimelineManager;
        this.l0 = exportCallbackHandlerProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(DitoQualityParamPlugin ditoQualityParamPlugin, AObjectS174S0100000_37 aObjectS174S0100000_37, int i) {
        super(0);
        this.$t = i;
        this.l0 = ditoQualityParamPlugin;
        this.l1 = aObjectS174S0100000_37;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(DitoFragment ditoFragment, DitoFragment ditoFragment2, List<BaseDitoModel<?>> list) {
        super(0);
        this.$t = list;
        this.l1 = ditoFragment;
        this.l0 = ditoFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(DitoViewModel ditoViewModel, C1914680zod c1914680zod, int i) {
        super(0);
        this.$t = i;
        this.l1 = ditoViewModel;
        this.l0 = c1914680zod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(DitoViewModel ditoViewModel, DitoViewModel ditoViewModel2, BaseDitoModel<?> baseDitoModel) {
        super(0);
        this.$t = baseDitoModel;
        this.l1 = ditoViewModel;
        this.l0 = ditoViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(DitoLynxNativeModule ditoLynxNativeModule, Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l1 = ditoLynxNativeModule;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(BaseDitoModel baseDitoModel, BaseDitoModel<?> baseDitoModel2, DitoViewModel ditoViewModel) {
        super(0);
        this.$t = ditoViewModel;
        this.l0 = baseDitoModel;
        this.l1 = baseDitoModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(LynxDitoModel lynxDitoModel, DitoViewModel ditoViewModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxDitoModel;
        this.l0 = ditoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(DitoCubeListenerPlugin ditoCubeListenerPlugin, IPoiLynxKitDelegate iPoiLynxKitDelegate, int i) {
        super(0);
        this.$t = i;
        this.l1 = ditoCubeListenerPlugin;
        this.l0 = iPoiLynxKitDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(DefaultPipeLineController$load$launch$1.AnonymousClass4 anonymousClass4, ConcurrentHashMap concurrentHashMap, int i) {
        super(0);
        this.$t = i;
        this.l1 = anonymousClass4;
        this.l0 = concurrentHashMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(EvilImageView$loadFromURL$controllerListener$1 evilImageView$loadFromURL$controllerListener$1, Animatable animatable, int i) {
        super(0);
        this.$t = i;
        this.l1 = evilImageView$loadFromURL$controllerListener$1;
        this.l0 = animatable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(FmpCalculator fmpCalculator, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = fmpCalculator;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(FmpCalculator fmpCalculator, LynxBaseUI lynxBaseUI, int i) {
        super(0);
        this.$t = i;
        this.l1 = fmpCalculator;
        this.l0 = lynxBaseUI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule ditoLynxNativeModule, Callback callback, int i) {
        super(0);
        this.$t = i;
        this.l1 = ditoLynxNativeModule;
        this.l0 = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(com.bytedance.locallife.dito.common.model.LynxDitoModel lynxDitoModel, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxDitoModel;
        this.l0 = ditoViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin ditoCubeListenerPlugin, com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate iPoiLynxKitDelegate, int i) {
        super(0);
        this.$t = i;
        this.l1 = ditoCubeListenerPlugin;
        this.l0 = iPoiLynxKitDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(com.bytedance.locallife.dito.common.plugin.DitoQualityParamPlugin ditoQualityParamPlugin, AObjectS174S0100000_37 aObjectS174S0100000_37, int i) {
        super(0);
        this.$t = i;
        this.l0 = ditoQualityParamPlugin;
        this.l1 = aObjectS174S0100000_37;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(com.bytedance.locallife.dito.core.DitoFragment ditoFragment, com.bytedance.locallife.dito.core.DitoFragment ditoFragment2, List<com.bytedance.locallife.dito.model.BaseDitoModel<?>> list) {
        super(0);
        this.$t = list;
        this.l1 = ditoFragment;
        this.l0 = ditoFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(com.bytedance.locallife.dito.core.DitoFragment ditoFragment, com.bytedance.locallife.dito.core.DitoFragment ditoFragment2, CopyOnWriteArrayList<com.bytedance.locallife.dito.model.BaseDitoModel<?>> copyOnWriteArrayList) {
        super(0);
        this.$t = copyOnWriteArrayList;
        this.l1 = ditoFragment;
        this.l0 = ditoFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(DitoDataManager ditoDataManager, DitoDataManager ditoDataManager2, com.bytedance.locallife.dito.model.BaseDitoModel<?> baseDitoModel) {
        super(0);
        this.$t = baseDitoModel;
        this.l1 = ditoDataManager;
        this.l0 = ditoDataManager2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(TempoView tempoView, C996100bv3 c996100bv3, int i) {
        super(0);
        this.$t = i;
        this.l1 = tempoView;
        this.l0 = c996100bv3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ExposureManager exposureManager, NodeHolder nodeHolder, int i) {
        super(0);
        this.$t = i;
        this.l1 = exposureManager;
        this.l0 = nodeHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(BaseProtoNode baseProtoNode, StretchNode stretchNode, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseProtoNode;
        this.l0 = stretchNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(TempoImageView tempoImageView, Throwable th, int i) {
        super(0);
        this.$t = i;
        this.l1 = tempoImageView;
        this.l0 = th;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(NetworkImageSpan networkImageSpan, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = networkImageSpan;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ImageInfo imageInfo, TempoImageView tempoImageView, int i) {
        super(0);
        this.$t = i;
        this.l0 = imageInfo;
        this.l1 = tempoImageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(MixContentPipeline mixContentPipeline, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = mixContentPipeline;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(MixContentPipelineV2 mixContentPipelineV2, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = mixContentPipelineV2;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(TemplateTagImages templateTagImages, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = templateTagImages;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(MemoryUtils memoryUtils, MemoryUtils memoryUtils2, ArrayList<WeakReference<Activity>> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l1 = memoryUtils;
        this.l0 = memoryUtils2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ChapterPointKnowledgeViewHolder chapterPointKnowledgeViewHolder, C1897960zNf c1897960zNf, int i) {
        super(0);
        this.$t = i;
        this.l1 = chapterPointKnowledgeViewHolder;
        this.l0 = c1897960zNf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ChapterPointViewHolder chapterPointViewHolder, C1897960zNf c1897960zNf, int i) {
        super(0);
        this.$t = i;
        this.l1 = chapterPointViewHolder;
        this.l0 = c1897960zNf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GenericTemplate genericTemplate, C1879100ytF c1879100ytF, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplate;
        this.l1 = c1879100ytF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GenericTemplate genericTemplate, ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplate;
        this.l1 = applyGenericTemplateActionWithProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GenericTemplate genericTemplate, OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess, int i) {
        super(0);
        this.$t = i;
        this.l0 = genericTemplate;
        this.l1 = optimizeApplyGenericTemplateActionWithProcess;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(MusicInfoStickerHandler musicInfoStickerHandler, C2320661Flt c2320661Flt, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicInfoStickerHandler;
        this.l0 = c2320661Flt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction, Status status, int i) {
        super(0);
        this.$t = i;
        this.l1 = cKProcessorApplyGenericTemplateAction;
        this.l0 = status;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess, Status status, int i) {
        super(0);
        this.$t = i;
        this.l1 = applyGenericTemplateActionWithProcess;
        this.l0 = status;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(GenericTemplateEditComponent genericTemplateEditComponent, TaskStatus taskStatus, int i) {
        super(0);
        this.$t = i;
        this.l1 = genericTemplateEditComponent;
        this.l0 = taskStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, C1877020ypt c1877020ypt, int i) {
        super(0);
        this.$t = i;
        this.l1 = editEffectPanelPerfMonitor;
        this.l0 = c1877020ypt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(EditEffectPanelPerfMonitor editEffectPanelPerfMonitor, EditEffectPanelPerfMonitor editEffectPanelPerfMonitor2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l1 = editEffectPanelPerfMonitor;
        this.l0 = editEffectPanelPerfMonitor2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ExportCallbackHandlerProxy exportCallbackHandlerProxy, BPEAException bPEAException, int i) {
        super(0);
        this.$t = i;
        this.l0 = exportCallbackHandlerProxy;
        this.l1 = bPEAException;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ExportCallbackHandlerProxy exportCallbackHandlerProxy, Exception exc, int i) {
        super(0);
        this.$t = i;
        this.l0 = exportCallbackHandlerProxy;
        this.l1 = exc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(Integer num, ChapterListScene chapterListScene, int i) {
        super(0);
        this.$t = i;
        this.l0 = num;
        this.l1 = chapterListScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(List list, List<C1882910yzO> list2, C756970Tfw c756970Tfw) {
        super(0);
        this.$t = c756970Tfw;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(List list, List<GenericTemplate> list2, AlbumAutoFilmPreload albumAutoFilmPreload) {
        super(0);
        this.$t = albumAutoFilmPreload;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(Map.Entry entry, ALambdaS868S0100000_37 aLambdaS868S0100000_37, int i) {
        super(0);
        this.$t = i;
        this.l0 = entry;
        this.l1 = aLambdaS868S0100000_37;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(Map map, BaseSlcViewManager baseSlcViewManager, int i) {
        super(0);
        this.$t = i;
        this.l0 = map;
        this.l1 = baseSlcViewManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(Map map, Map<String, ? extends Object> map2, ProtoNode protoNode) {
        super(0);
        this.$t = protoNode;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(Map map, Map<String, StretchNode> map2, ConcurrentHashMap<String, NodeHolder> concurrentHashMap) {
        super(0);
        this.$t = concurrentHashMap;
        this.l1 = map;
        this.l0 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(ALambdaS921S0100000_37 aLambdaS921S0100000_37, C1233480i5v c1233480i5v, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS921S0100000_37;
        this.l0 = c1233480i5v;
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

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((SlcAsyncImageElementView) aLambdaS562S0200000_37.l1).LIZIZ((Canvas) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        super/*android.widget.ImageView*/.onDraw((Canvas) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$123(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((ImageView) aLambdaS562S0200000_37.l1).setImageDrawable((Drawable) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$124(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((ImageView) aLambdaS562S0200000_37.l1).setImageBitmap((Bitmap) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        super/*android.widget.HorizontalScrollView*/.dispatchDraw((Canvas) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((SlcTextElementView) aLambdaS562S0200000_37.l1).LIZJ((Canvas) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        super/*android.view.ViewGroup*/.dispatchDraw((Canvas) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(final ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        TimonTransmit.android_view_View_post((View) aLambdaS562S0200000_37.l1, new Runnable() { // from class: X.0ygD
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (((View) this.a.l1).isAttachedToWindow()) {
                    ((Function0) this.a.l0).invoke();
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return new TempoHorizontalScrollView((Context) aLambdaS562S0200000_37.l0, ((C1873090yjY) aLambdaS562S0200000_37.l1).c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return new TempoScrollView((Context) aLambdaS562S0200000_37.l0, ((C1873090yjY) aLambdaS562S0200000_37.l1).c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return ((SlcRenderErrorEvent) aLambdaS562S0200000_37.l0).buildParam((SlcTemplateContext) aLambdaS562S0200000_37.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return new C1916950zsI((PoiBusinessHomedLiveFloatPlugin) aLambdaS562S0200000_37.l1, (PoiBundle) aLambdaS562S0200000_37.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        super/*android.view.ViewGroup*/.dispatchDraw((Canvas) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return new com.bytedance.locallife.tempo2.view.TempoHorizontalScrollView((Context) aLambdaS562S0200000_37.l0, ((C1873100yjZ) aLambdaS562S0200000_37.l1).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return new com.bytedance.locallife.tempo2.view.TempoScrollView((Context) aLambdaS562S0200000_37.l0, ((C1873100yjZ) aLambdaS562S0200000_37.l1).a);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        SlcAsyncImageElementView slcAsyncImageElementView = (SlcAsyncImageElementView) aLambdaS562S0200000_37.l1;
        return new SlcPipelineDraweeControllerBuilder(slcAsyncImageElementView.d, slcAsyncImageElementView.c);
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((MemoryUtils) aLambdaS562S0200000_37.l1).LJI((ArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$103(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((ChapterPointKnowledgeViewHolder) aLambdaS562S0200000_37.l1).c.LIZ.invoke((C1897960zNf) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$104(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((ChapterPointViewHolder) aLambdaS562S0200000_37.l1).c.LJI.invoke((C1897960zNf) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$105(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((ChapterPointViewHolder) aLambdaS562S0200000_37.l1).c.LIZ.invoke((C1897960zNf) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$106(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((MusicInfoStickerHandler) aLambdaS562S0200000_37.l1).f.getRecordCallbackRegistry().LJII((C2320661Flt) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$122(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((ImageView) aLambdaS562S0200000_37.l0).setImageBitmap(((CloseableBitmap) ((CloseableImage) aLambdaS562S0200000_37.l1)).getUnderlyingBitmap());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$125(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        boolean z;
        if (((EditEffectPanelPerfMonitor) aLambdaS562S0200000_37.l1).LJIILIIL >= 0 && ((C1877020ypt) aLambdaS562S0200000_37.l0).LJJIJLIJ >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$126(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        boolean z;
        if (((EditEffectPanelPerfMonitor) aLambdaS562S0200000_37.l1).LJIILJJIL >= 0 && ((C1877020ypt) aLambdaS562S0200000_37.l0).LJJIL >= 0) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ExportCallbackHandlerProxy exportCallbackHandlerProxy = (ExportCallbackHandlerProxy) aLambdaS562S0200000_37.l0;
        if (exportCallbackHandlerProxy != null) {
            exportCallbackHandlerProxy.onFailed(6, "saveFileToGallery error: stream error", (Exception) aLambdaS562S0200000_37.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((SoloKtvTimelineManager) aLambdaS562S0200000_37.l1).getClass();
        ExportCallbackHandlerProxy exportCallbackHandlerProxy = (ExportCallbackHandlerProxy) aLambdaS562S0200000_37.l0;
        if (exportCallbackHandlerProxy != null) {
            exportCallbackHandlerProxy.onCompleted();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h.LIZ(((DitoFragment) aLambdaS562S0200000_37.l1).SV(), "background", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h.LIZ(((DitoFragment) aLambdaS562S0200000_37.l1).TV(), "float", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h.LIZ(((DitoFragment) aLambdaS562S0200000_37.l1).UV(), "footer", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h.LIZ(((DitoFragment) aLambdaS562S0200000_37.l1).WV(), "header", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((SlcRenderContext) aLambdaS562S0200000_37.l1).checkInitKeyboardMonitor$slice_render_release();
        SlcKeyboardMonitor slcKeyboardMonitor = ((SlcRenderContext) aLambdaS562S0200000_37.l1).keyboardMonitor;
        if (slcKeyboardMonitor != null) {
            slcKeyboardMonitor.LIZ.remove((SlcKeyboardMonitor.IKeyboardBehaviorListener) aLambdaS562S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return new CubeContainerView((Context) aLambdaS562S0200000_37.l0, ((DitoLynxView) aLambdaS562S0200000_37.l1).getAttrs(), ((DitoLynxView) aLambdaS562S0200000_37.l1).getDefStyleAttr());
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Function0<Unit> onLoadSuccess = ((EvilImageView$loadFromURL$controllerListener$1) aLambdaS562S0200000_37.l1).LIZ.getOnLoadSuccess();
        if (onLoadSuccess != null) {
            onLoadSuccess.invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        return new com.bytedance.locallife.cube.view.CubeContainerView((Context) aLambdaS562S0200000_37.l0, ((com.bytedance.locallife.dito.common.lynx.DitoLynxView) aLambdaS562S0200000_37.l1).getAttrs(), ((com.bytedance.locallife.dito.common.lynx.DitoLynxView) aLambdaS562S0200000_37.l1).getDefStyleAttr());
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h.LIZ(((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).TV(), "background", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h.LIZ(((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).VV(), "float", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h.LIZ(((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).WV(), "footer", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h.LIZ(((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).YV(), "header", (CopyOnWriteArrayList) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((DitoDataManager) aLambdaS562S0200000_37.l1).LIZ.h.LJ((com.bytedance.locallife.dito.model.BaseDitoModel) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((TempoView) aLambdaS562S0200000_37.l1).x.LIZIZ((C996100bv3) aLambdaS562S0200000_37.l0, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((TempoView) aLambdaS562S0200000_37.l1).x.LIZIZ((C996100bv3) aLambdaS562S0200000_37.l0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Function1<Throwable, Unit> onLoadFail = ((TempoImageView) aLambdaS562S0200000_37.l1).getOnLoadFail();
        if (onLoadFail != null) {
            onLoadFail.invoke((Throwable) aLambdaS562S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Function1<ImageInfo, Unit> onLoadSuccess = ((TempoImageView) aLambdaS562S0200000_37.l1).getOnLoadSuccess();
        if (onLoadSuccess != null) {
            onLoadSuccess.invoke((ImageInfo) aLambdaS562S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Function1<Throwable, Unit> onLoadFail = ((TempoImageView) aLambdaS562S0200000_37.l1).getOnLoadFail();
        if (onLoadFail != null) {
            onLoadFail.invoke((Throwable) aLambdaS562S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        KevaDiskCache kevaDiskCache = C1898500zOX.LIZ;
        SCSceneStateSaveStrategy sCSceneStateSaveStrategy = (SCSceneStateSaveStrategy) aLambdaS562S0200000_37.l1;
        C1898500zOX.LIZ(sCSceneStateSaveStrategy.LIZ, sCSceneStateSaveStrategy.LIZIZ, (Bundle) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        MixContentPipeline mixContentPipeline = (MixContentPipeline) aLambdaS562S0200000_37.l1;
        return new C1880220yv3(mixContentPipeline.LIZ, (Context) aLambdaS562S0200000_37.l0, mixContentPipeline.LIZIZ, mixContentPipeline.LIZJ, mixContentPipeline.LIZLLL, new InterfaceC1880350yvG() { // from class: X.0yv8
            @Override // X.InterfaceC1880350yvG
            public final void LIZ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LIZJ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LIZLLL(C1880220yv3 context, String taskName, Throwable throwable) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LJ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
            }

            @Override // X.InterfaceC1880350yvG
            public void onTaskEvent(C1880220yv3 context, String taskName, String taskEvent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
                Intrinsics.checkNotNullParameter(taskEvent, "taskEvent");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LIZIZ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
                C0UAS c0uas = C0UAS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTaskSkip() taskName = ");
                sb.append(taskName);
                ToolsLogUtil.i(c0uas, StringBuilderCache.release(sb));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        MixContentPipelineV2 mixContentPipelineV2 = (MixContentPipelineV2) aLambdaS562S0200000_37.l1;
        return new C1880220yv3(mixContentPipelineV2.LIZ, (Context) aLambdaS562S0200000_37.l0, mixContentPipelineV2.LIZIZ, mixContentPipelineV2.LIZJ, mixContentPipelineV2.LIZLLL, new InterfaceC1880350yvG() { // from class: X.0yv9
            @Override // X.InterfaceC1880350yvG
            public final void LIZ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LIZJ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LIZLLL(C1880220yv3 context, String taskName, Throwable throwable) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
                Intrinsics.checkNotNullParameter(throwable, "throwable");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LJ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
            }

            @Override // X.InterfaceC1880350yvG
            public void onTaskEvent(C1880220yv3 context, String taskName, String taskEvent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
                Intrinsics.checkNotNullParameter(taskEvent, "taskEvent");
            }

            @Override // X.InterfaceC1880350yvG
            public final void LIZIZ(C1880220yv3 context, String taskName) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(taskName, "taskName");
                C0UAS c0uas = C0UAS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onTaskSkip() taskName = ");
                sb.append(taskName);
                ToolsLogUtil.i(c0uas, StringBuilderCache.release(sb));
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        InterfaceC404320FmV interfaceC404320FmV;
        InterfaceC404300FmT interfaceC404300FmT = ((ECImageXUrlEditorImpl.ECImageXTmplParamsEditor) aLambdaS562S0200000_37.l0).LJII;
        if (interfaceC404300FmT instanceof C404190FmI) {
            return ((ECImageXUrlEditorImpl) aLambdaS562S0200000_37.l1).LJ();
        }
        if (!(interfaceC404300FmT instanceof InterfaceC404320FmV) || (interfaceC404320FmV = (InterfaceC404320FmV) interfaceC404300FmT) == null) {
            return null;
        }
        return interfaceC404320FmV.LIZIZ();
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        DitoFragment ditoFragmentLIZIZ;
        Context context;
        Throwable th = ((C1908530zei) aLambdaS562S0200000_37.l0).LIZJ;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            if (C041T.LIZ(apiServerException.getErrorMsg()) && (ditoFragmentLIZIZ = ((PoiUgcRateListScenePlugin) aLambdaS562S0200000_37.l1).LIZIZ()) != null && (context = ditoFragmentLIZIZ.getContext()) != null) {
                DmtToast.makeNeutralToast(context, apiServerException.getErrorMsg()).show();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$102(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        CreativeStyleToastFactory.LIZJ(C0QWZ.LIZ(), ContextCompat.getString(((ChapterPointKnowledgeViewHolder) aLambdaS562S0200000_37.l1).itemView.getContext(), R.string.__res_0x7f111190));
        ((ChapterPointKnowledgeViewHolder) aLambdaS562S0200000_37.l1).c.LJI.invoke((C1897960zNf) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        SlcImageElementView slcImageElementView = new SlcImageElementView((Context) aLambdaS562S0200000_37.l0);
        slcImageElementView.setSlcScaleType("fit_xy");
        ((C1885240z39) aLambdaS562S0200000_37.l1).addView(slcImageElementView, new ViewGroup.LayoutParams(-2, -2));
        slcImageElementView.setVisibility(8);
        return slcImageElementView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$120(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        InterfaceC740260Su5 interfaceC740260Su5I0;
        C694510R5y<TaskStatus> c694510R5yEO;
        if (((GenericTemplateEditComponent) aLambdaS562S0200000_37.l1).D == Status.PREPROCESS_START && (interfaceC740260Su5I0 = ((GenericTemplateEditComponent) aLambdaS562S0200000_37.l1).I0()) != null && (c694510R5yEO = interfaceC740260Su5I0.eO()) != null) {
            c694510R5yEO.LJI((TaskStatus) aLambdaS562S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$127(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        EditEffectPanelPerfMonitor editEffectPanelPerfMonitor = (EditEffectPanelPerfMonitor) aLambdaS562S0200000_37.l1;
        String str = (String) ((LinkedHashMap) editEffectPanelPerfMonitor.LJII).get("time_stamp_fetch_recommend_list_data_end");
        if (str == null) {
            str = "0";
        }
        editEffectPanelPerfMonitor.LJIILJJIL(Long.parseLong(str), (Map) aLambdaS562S0200000_37.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$128(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C756970Tfw c756970Tfw = (C756970Tfw) aLambdaS562S0200000_37.l0;
        Iterator it = ((List) aLambdaS562S0200000_37.l1).iterator();
        while (it.hasNext()) {
            CreativeMonitorExperiment.LJII("als_component_pref_first_frame", new ALambdaS510S0200000_37(c756970Tfw, (C1882910yzO) it.next(), 99));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((C1895570zJo) ((ALambdaS162S1100000_37) aLambdaS562S0200000_37.l1).l1).LJIIJJI((Bitmap) aLambdaS562S0200000_37.l0);
        SlcViewExtensionsKt.LIZ.put(((ALambdaS162S1100000_37) aLambdaS562S0200000_37.l1).s0, new WeakReference<>((Bitmap) aLambdaS562S0200000_37.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1895700zK1 c1895700zK1 = new C1895700zK1();
        c1895700zK1.LIZ = "animation";
        c1895700zK1.LIZIZ = (String) ((Map.Entry) aLambdaS562S0200000_37.l0).getKey();
        return c1895700zK1.LIZ(((SlcAnimationHelper) ((ALambdaS868S0100000_37) aLambdaS562S0200000_37.l1).l0).LIZJ.getTemplateContext());
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("the loadTemplate method is not called in the main thread,biz:");
        sb.append(((SlcGeckoTemplatePageLoader) aLambdaS562S0200000_37.l1).LJI);
        sb.append(",url:");
        sb.append(((SlcCreateViewInfo) aLambdaS562S0200000_37.l0).getUrl());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        GLSurfaceView view;
        AnimationLayer animationLayer = ((GLIconMoveAnimationTasklet) aLambdaS562S0200000_37.l1).LIZJ;
        if (animationLayer != null && (view = animationLayer.getView()) != null) {
            final GLIconMoveAnimationTasklet gLIconMoveAnimationTasklet = (GLIconMoveAnimationTasklet) aLambdaS562S0200000_37.l1;
            final Rectangle rectangle = (Rectangle) aLambdaS562S0200000_37.l0;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0zJJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Scene scene = gLIconMoveAnimationTasklet.LIZJ.getScene();
                    if (scene != null) {
                        scene.removeChild(rectangle);
                    }
                }
            });
        }
        GLIconMoveAnimationTasklet gLIconMoveAnimationTasklet2 = (GLIconMoveAnimationTasklet) aLambdaS562S0200000_37.l1;
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = gLIconMoveAnimationTasklet2.LJFF;
        if (function2 != null) {
            function2.invoke(gLIconMoveAnimationTasklet2, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        GLSurfaceView view;
        AnimationLayer animationLayer = ((GLMicSeatAnimationTasklet) aLambdaS562S0200000_37.l1).LIZJ;
        if (animationLayer != null && (view = animationLayer.getView()) != null) {
            final GLMicSeatAnimationTasklet gLMicSeatAnimationTasklet = (GLMicSeatAnimationTasklet) aLambdaS562S0200000_37.l1;
            final Rectangle rectangle = (Rectangle) aLambdaS562S0200000_37.l0;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0zJK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Scene scene = gLMicSeatAnimationTasklet.LIZJ.getScene();
                    if (scene != null) {
                        scene.removeChild(rectangle);
                    }
                }
            });
        }
        GLMicSeatAnimationTasklet gLMicSeatAnimationTasklet2 = (GLMicSeatAnimationTasklet) aLambdaS562S0200000_37.l1;
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = gLMicSeatAnimationTasklet2.LJIIIIZZ;
        if (function2 != null) {
            function2.invoke(gLMicSeatAnimationTasklet2, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        GLSurfaceView view;
        AnimationLayer animationLayer = ((GLPathAnimationTasklet) aLambdaS562S0200000_37.l1).LIZJ;
        if (animationLayer != null && (view = animationLayer.getView()) != null) {
            final GLPathAnimationTasklet gLPathAnimationTasklet = (GLPathAnimationTasklet) aLambdaS562S0200000_37.l1;
            final Rectangle rectangle = (Rectangle) aLambdaS562S0200000_37.l0;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0zJL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Scene sceneLIZIZ = gLPathAnimationTasklet.LIZIZ();
                    if (sceneLIZIZ != null) {
                        sceneLIZIZ.removeChild(rectangle);
                    }
                }
            });
        }
        GLPathAnimationTasklet gLPathAnimationTasklet2 = (GLPathAnimationTasklet) aLambdaS562S0200000_37.l1;
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = gLPathAnimationTasklet2.LJFF;
        if (function2 != null) {
            function2.invoke(gLPathAnimationTasklet2, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        GLSurfaceView view;
        AnimationLayer animationLayer = ((GLWebPAnimationTasklet) aLambdaS562S0200000_37.l1).LIZJ;
        if (animationLayer != null && (view = animationLayer.getView()) != null) {
            final GLWebPAnimationTasklet gLWebPAnimationTasklet = (GLWebPAnimationTasklet) aLambdaS562S0200000_37.l1;
            final Rectangle rectangle = (Rectangle) aLambdaS562S0200000_37.l0;
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0zJM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Scene sceneLIZIZ = gLWebPAnimationTasklet.LIZIZ();
                    if (sceneLIZIZ != null) {
                        sceneLIZIZ.removeChild(rectangle);
                    }
                }
            });
        }
        GLWebPAnimationTasklet gLWebPAnimationTasklet2 = (GLWebPAnimationTasklet) aLambdaS562S0200000_37.l1;
        Function2<InterfaceC1895210zJE, Boolean, Unit> function2 = gLWebPAnimationTasklet2.LJ;
        if (function2 != null) {
            function2.invoke(gLWebPAnimationTasklet2, Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ExportCallbackHandlerProxy exportCallbackHandlerProxy = (ExportCallbackHandlerProxy) aLambdaS562S0200000_37.l0;
        if (exportCallbackHandlerProxy != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BPEAException ");
            sb.append(((BPEAException) aLambdaS562S0200000_37.l1).getErrorMsg());
            exportCallbackHandlerProxy.onFailed(0, StringBuilderCache.release(sb), (BPEAException) aLambdaS562S0200000_37.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ExportCallbackHandlerProxy exportCallbackHandlerProxy = (ExportCallbackHandlerProxy) aLambdaS562S0200000_37.l0;
        if (exportCallbackHandlerProxy != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BPEAException ");
            sb.append(((BPEAException) aLambdaS562S0200000_37.l1).getErrorMsg());
            exportCallbackHandlerProxy.onFailed(0, StringBuilderCache.release(sb), (BPEAException) aLambdaS562S0200000_37.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        if (!((C1900580zRt) aLambdaS562S0200000_37.l1).LJIIJ.LIZIZ()) {
            InterfaceC1900590zRu interfaceC1900590zRu = ((C1900580zRt) aLambdaS562S0200000_37.l1).LJ;
            if (interfaceC1900590zRu == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSynthesisCallback");
                interfaceC1900590zRu = null;
            }
            interfaceC1900590zRu.LIZ((C1900540zRp) aLambdaS562S0200000_37.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        DitoQualityParamPlugin ditoQualityParamPlugin = (DitoQualityParamPlugin) aLambdaS562S0200000_37.l0;
        ditoQualityParamPlugin.d = DitoExtUtilsKt.LJIJ((ConcurrentHashMap) ditoQualityParamPlugin.LJ().C.getValue());
        ((DitoQualityParamPlugin) aLambdaS562S0200000_37.l0).LJIILL();
        ((DitoQualityParamPlugin) aLambdaS562S0200000_37.l0).LIZ().LJJIJIIJI().removeObserver((AObjectS174S0100000_37) aLambdaS562S0200000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ((SlcRenderContext) aLambdaS562S0200000_37.l1).checkInitKeyboardMonitor$slice_render_release();
        SlcKeyboardMonitor slcKeyboardMonitor = ((SlcRenderContext) aLambdaS562S0200000_37.l1).keyboardMonitor;
        if (slcKeyboardMonitor != null) {
            SlcKeyboardMonitor.IKeyboardBehaviorListener iKeyboardBehaviorListener = (SlcKeyboardMonitor.IKeyboardBehaviorListener) aLambdaS562S0200000_37.l0;
            if (!slcKeyboardMonitor.LIZ.contains(iKeyboardBehaviorListener)) {
                slcKeyboardMonitor.LIZ.add(iKeyboardBehaviorListener);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910190zhO c1910190zhO = ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h;
        C2220671Bp0 c2220671Bp0WV = ((DitoFragment) aLambdaS562S0200000_37.l1).WV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910190zhO.LIZ(c2220671Bp0WV, "header", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910190zhO c1910190zhO = ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h;
        FrameLayout frameLayoutTV = ((DitoFragment) aLambdaS562S0200000_37.l1).TV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910190zhO.LIZ(frameLayoutTV, "float", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910190zhO c1910190zhO = ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h;
        C2220671Bp0 c2220671Bp0UV = ((DitoFragment) aLambdaS562S0200000_37.l1).UV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910190zhO.LIZ(c2220671Bp0UV, "footer", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910190zhO c1910190zhO = ((DitoFragment) aLambdaS562S0200000_37.l1).cW().h;
        FrameLayout frameLayoutSV = ((DitoFragment) aLambdaS562S0200000_37.l1).SV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910190zhO.LIZ(frameLayoutSV, "background", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Map<? extends String, ? extends String> linkedHashMap;
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS562S0200000_37.l1;
        ditoViewModel.x = null;
        Dito dito = Dito.LIZ;
        ConcurrentHashMap<String, String> concurrentHashMap = ditoViewModel.D;
        C1914680zod c1914680zod = (C1914680zod) aLambdaS562S0200000_37.l0;
        if (c1914680zod == null || (linkedHashMap = c1914680zod.LIZIZ) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        concurrentHashMap.putAll(linkedHashMap);
        ((DitoViewModel) aLambdaS562S0200000_37.l1).v = false;
        throw new NullPointerException("dito request ditopage return null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS562S0200000_37 aLambdaS562S0200000_37) throws NoResponseDitoPageException {
        Map<? extends String, ? extends String> linkedHashMap;
        DitoViewModel ditoViewModel = (DitoViewModel) aLambdaS562S0200000_37.l1;
        ditoViewModel.x = null;
        Dito dito = Dito.LIZ;
        ConcurrentHashMap<String, String> concurrentHashMap = ditoViewModel.D;
        C1914680zod c1914680zod = (C1914680zod) aLambdaS562S0200000_37.l0;
        if (c1914680zod == null || (linkedHashMap = c1914680zod.LIZIZ) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        concurrentHashMap.putAll(linkedHashMap);
        throw new NoResponseDitoPageException("dito request ditopage return null", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Activity activity;
        int iLJFF;
        View viewFindViewById;
        Integer numValueOf;
        DitoUIUtils ditoUIUtils = DitoUIUtils.INSTANCE;
        Context context = (Context) aLambdaS562S0200000_37.l0;
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        ditoUIUtils.getClass();
        if (activity != null && (viewFindViewById = activity.findViewById(android.R.id.content)) != null && (numValueOf = Integer.valueOf(viewFindViewById.getHeight())) != null) {
            iLJFF = numValueOf.intValue();
        } else {
            iLJFF = DitoUIUtils.LJFF(((AbsDitoBaseLynxView) aLambdaS562S0200000_37.l1).getDitoViewModel());
        }
        return Integer.valueOf(iLJFF);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$55(kotlin.jvm.internal.ALambdaS562S0200000_37 r3) {
        /*
            java.lang.Object r0 = r3.l0
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
            com.lynx.tasm.ui.image.FlattenUIImage r0 = (com.lynx.tasm.ui.image.FlattenUIImage) r0
            android.graphics.drawable.Drawable r0 = r0.getImageDrawable()
            if (r0 == 0) goto L2b
            java.lang.Object r2 = r3.l1
            com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator r2 = (com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator) r2
            java.lang.Object r0 = r3.l0
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
            com.lynx.tasm.ui.image.FlattenUIImage r0 = (com.lynx.tasm.ui.image.FlattenUIImage) r0
            android.graphics.drawable.Drawable r1 = r0.getImageDrawable()
            java.lang.String r0 = "lynxBaseUI.imageDrawable"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LIZJ(r1)
            if (r0 == 0) goto L2b
            r0 = 1
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2b:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS562S0200000_37.invoke$55(kotlin.jvm.internal.ALambdaS562S0200000_37):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$57(kotlin.jvm.internal.ALambdaS562S0200000_37 r3) {
        /*
            java.lang.Object r0 = r3.l0
            android.view.View r0 = (android.view.View) r0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L2b
            java.lang.Object r2 = r3.l1
            com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator r2 = (com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator) r2
            java.lang.Object r0 = r3.l0
            android.view.View r0 = (android.view.View) r0
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r1 = r0.getDrawable()
            java.lang.String r0 = "view.drawable"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LIZJ(r1)
            if (r0 == 0) goto L2b
            r0 = 1
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L2b:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS562S0200000_37.invoke$57(kotlin.jvm.internal.ALambdaS562S0200000_37):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        int iLJI;
        Activity activity;
        View viewFindViewById;
        Integer numValueOf;
        boolean z = C1910470zhq.LIZ;
        Context context = (Context) aLambdaS562S0200000_37.l0;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(android.R.id.content)) != null && (numValueOf = Integer.valueOf(viewFindViewById.getHeight())) != null) {
            iLJI = numValueOf.intValue();
        } else {
            iLJI = C1910470zhq.LJI(((com.bytedance.locallife.dito.common.lynx.AbsDitoBaseLynxView) aLambdaS562S0200000_37.l1).getDitoViewModel());
        }
        return Integer.valueOf(iLJI);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        com.bytedance.locallife.dito.common.plugin.DitoQualityParamPlugin ditoQualityParamPlugin = (com.bytedance.locallife.dito.common.plugin.DitoQualityParamPlugin) aLambdaS562S0200000_37.l0;
        ditoQualityParamPlugin.d = C1912220zkf.LJIIZILJ((ConcurrentHashMap) ditoQualityParamPlugin.LJI().D.getValue());
        ((com.bytedance.locallife.dito.common.plugin.DitoQualityParamPlugin) aLambdaS562S0200000_37.l0).LJIJI();
        ((com.bytedance.locallife.dito.common.plugin.DitoQualityParamPlugin) aLambdaS562S0200000_37.l0).LJ().LJJIJIIJI().removeObserver((AObjectS174S0100000_37) aLambdaS562S0200000_37.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910390zhi c1910390zhi = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h;
        RoundLinearLayout roundLinearLayoutYV = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).YV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910390zhi.LIZ(roundLinearLayoutYV, "header", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910390zhi c1910390zhi = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h;
        FrameLayout frameLayoutVV = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).VV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910390zhi.LIZ(frameLayoutVV, "float", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910390zhi c1910390zhi = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h;
        RoundLinearLayout roundLinearLayoutWV = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).WV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910390zhi.LIZ(roundLinearLayoutWV, "footer", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1910390zhi c1910390zhi = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).eW().h;
        FrameLayout frameLayoutTV = ((com.bytedance.locallife.dito.core.DitoFragment) aLambdaS562S0200000_37.l1).TV();
        ArrayList arrayList = new ArrayList();
        Collection arrayList2 = (List) aLambdaS562S0200000_37.l0;
        if (arrayList2 == null) {
            arrayList2 = new ArrayList();
        }
        arrayList.addAll(arrayList2);
        c1910390zhi.LIZ(frameLayoutTV, "background", arrayList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Map<? extends String, ? extends String> linkedHashMap;
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS562S0200000_37.l1;
        ditoViewModel.y = null;
        com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
        ConcurrentHashMap<String, String> concurrentHashMap = ditoViewModel.F;
        C1914690zoe c1914690zoe = (C1914690zoe) aLambdaS562S0200000_37.l0;
        if (c1914690zoe == null || (linkedHashMap = c1914690zoe.LIZIZ) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        concurrentHashMap.putAll(linkedHashMap);
        ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS562S0200000_37.l1).v = false;
        throw new NullPointerException("dito request ditopage return null");
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS562S0200000_37 aLambdaS562S0200000_37) throws com.bytedance.locallife.dito.log.error.NoResponseDitoPageException {
        Map<? extends String, ? extends String> linkedHashMap;
        com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel = (com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS562S0200000_37.l1;
        ditoViewModel.y = null;
        com.bytedance.locallife.dito.Dito dito = com.bytedance.locallife.dito.Dito.LIZ;
        ConcurrentHashMap<String, String> concurrentHashMap = ditoViewModel.F;
        C1914690zoe c1914690zoe = (C1914690zoe) aLambdaS562S0200000_37.l0;
        if (c1914690zoe == null || (linkedHashMap = c1914690zoe.LIZIZ) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        concurrentHashMap.putAll(linkedHashMap);
        throw new com.bytedance.locallife.dito.log.error.NoResponseDitoPageException("dito request ditopage return null", null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ExposureManager) aLambdaS562S0200000_37.l1).LIZ.LIZJ.LJIIJJI);
        sb.append(":registerNodeHolder:");
        sb.append(((NodeHolder) aLambdaS562S0200000_37.l0).LJ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((ExposureManager) aLambdaS562S0200000_37.l1).LIZ.LIZJ.LJIIJJI);
        sb.append(":unRegisterNodeHolder:");
        sb.append(((NodeHolder) aLambdaS562S0200000_37.l0).LJ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start load,isPreload:");
        if (((C996070bv0) aLambdaS562S0200000_37.l1).LJII != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(",resource:");
        sb.append((AbstractC1869420ydd) aLambdaS562S0200000_37.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("build view tree,node id:");
        BaseProtoNode baseProtoNode = (BaseProtoNode) aLambdaS562S0200000_37.l1;
        if (baseProtoNode != null) {
            id = baseProtoNode.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(",style:");
        sb.append(((StretchNode) aLambdaS562S0200000_37.l0).getStyleMap());
        sb.append(",attr:");
        sb.append(((StretchNode) aLambdaS562S0200000_37.l0).getAttributeMap());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        VideoQualityChangelogReport.LIZIZ(((C1880220yv3) aLambdaS562S0200000_37.l1).LIZ, ((C1879630yu6) aLambdaS562S0200000_37.l0).LIZ.toString(), new RenderChangeFrom(RenderBuz.VIDEO_TO_IMAGE, RenderOp.REPLACE_MATERIAL), ((C1879630yu6) aLambdaS562S0200000_37.l0).LJI().LIZIZ.LJIILLIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        VideoQualityChangelogReport.LIZIZ(((C1880220yv3) aLambdaS562S0200000_37.l1).LIZ, ((C1879630yu6) aLambdaS562S0200000_37.l0).LIZ.toString(), new RenderChangeFrom(RenderBuz.VIDEO_TO_IMAGE, RenderOp.REPLACE_MATERIAL), ((C1879630yu6) aLambdaS562S0200000_37.l0).LJI().LIZIZ.LJIILLIIL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        List<Bitmap> list;
        C04B6 c04b6 = ((TemplateTagImages) aLambdaS562S0200000_37.l1).a;
        if (c04b6 != null && (list = c04b6.b) != null) {
            C04B6.LIZ(list);
            c04b6.b = null;
        }
        Sequence<View> children = ViewGroupKt.getChildren((TemplateTagImages) aLambdaS562S0200000_37.l1);
        Object obj = aLambdaS562S0200000_37.l0;
        for (KeyEvent.Callback callback : children) {
            if (callback instanceof InterfaceC687070QqU) {
                ((InterfaceC687070QqU) callback).release(obj);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        int i;
        InterfaceC1886640z5P interfaceC1886640z5PLJIIJ = ((C1886280z4p) aLambdaS562S0200000_37.l0).LJIIJ();
        if (interfaceC1886640z5PLJIIJ != null) {
            ECImageMultiSizeReuseOpt eCImageMultiSizeReuseOpt = ECImageMultiSizeReuseOpt.LIZ;
            eCImageMultiSizeReuseOpt.getClass();
            String imageUri = interfaceC1886640z5PLJIIJ.getImageUri();
            if (imageUri != null) {
                String string = ((ImageRequest) aLambdaS562S0200000_37.l1).getSourceUri().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                ResizeOptions resizeOptions = ((ImageRequest) aLambdaS562S0200000_37.l1).getResizeOptions();
                int i2 = 0;
                if (resizeOptions != null) {
                    i = resizeOptions.width;
                } else {
                    i = 0;
                }
                ResizeOptions resizeOptions2 = ((ImageRequest) aLambdaS562S0200000_37.l1).getResizeOptions();
                if (resizeOptions2 != null) {
                    i2 = resizeOptions2.height;
                }
                ECImageMultiSizeReuseOpt.InnerLruCache innerLruCacheLJ = eCImageMultiSizeReuseOpt.LJ();
                if (innerLruCacheLJ != null) {
                    innerLruCacheLJ.putCache(imageUri, C1886490z5A.LIZ(i, i2, interfaceC1886640z5PLJIIJ, string));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        C1897960zNf c1897960zNfLIZ;
        List<C1897960zNf> list;
        Integer num = (Integer) aLambdaS562S0200000_37.l0;
        if (num != null && num.intValue() == 1) {
            ((ChapterListScene) aLambdaS562S0200000_37.l1).getUiActions().LIZIZ.invoke();
        }
        Integer num2 = (Integer) aLambdaS562S0200000_37.l0;
        if (num2 != null && num2.intValue() == 2) {
            Function1<C1897960zNf, Unit> function1 = ((ChapterListScene) aLambdaS562S0200000_37.l1).getUiActions().LIZ;
            C1898140zNx c1898140zNx = ((ChapterListScene) aLambdaS562S0200000_37.l1).k;
            if (c1898140zNx != null && (list = c1898140zNx.a) != null) {
                c1897960zNfLIZ = C1898030zNm.LIZ(list);
            } else {
                c1897960zNfLIZ = null;
            }
            function1.invoke(c1897960zNfLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$107(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String template_id;
        TaskStatus taskStatus;
        GenericTemplate genericTemplate = ((CKProcessorApplyGenericTemplateAction) aLambdaS562S0200000_37.l1).LIZ.LIZ;
        if (genericTemplate.getTask() != null) {
            TaskStatus task = genericTemplate.getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, (Status) aLambdaS562S0200000_37.l0, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction = (CKProcessorApplyGenericTemplateAction) aLambdaS562S0200000_37.l1;
            boolean z = cKProcessorApplyGenericTemplateAction.LJIIL;
            taskStatus = new TaskStatus(0L, template_id, false, (Status) aLambdaS562S0200000_37.l0, false, C1879260ytV.LIZ(cKProcessorApplyGenericTemplateAction.LJIIJJI), null, 0L, true, null, z, ((CKProcessorApplyGenericTemplateAction) aLambdaS562S0200000_37.l1).LJIILIIL, false, false, 0);
        }
        CKProcessorApplyGenericTemplateAction cKProcessorApplyGenericTemplateAction2 = (CKProcessorApplyGenericTemplateAction) aLambdaS562S0200000_37.l1;
        cKProcessorApplyGenericTemplateAction2.LIZLLL(cKProcessorApplyGenericTemplateAction2.LIZ.LIZ, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$108(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String template_id;
        TaskStatus taskStatus;
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, true, Status.PREPROCESS_FAIL, false, false, null, 0L, false, null, 32755);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, true, Status.PREPROCESS_FAIL, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJI((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$109(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.PREPROCESS_SUCCESS, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, Status.PREPROCESS_SUCCESS, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJI((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$110(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String template_id;
        TaskStatus taskStatus;
        TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
        if (task != null) {
            taskStatus = TaskStatus.LIZ(task, 0L, true, Status.PREPROCESS_TIMEOUT, false, false, null, 0L, false, null, 32755);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, true, Status.PREPROCESS_TIMEOUT, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJI((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$111(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        TaskStatus taskStatus;
        String template_id;
        GenericTemplate genericTemplate = ((ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LIZ.LIZIZ;
        if (genericTemplate.getTask() != null) {
            TaskStatus task = genericTemplate.getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, (Status) aLambdaS562S0200000_37.l0, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, (Status) aLambdaS562S0200000_37.l0, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ApplyGenericTemplateActionWithProcess applyGenericTemplateActionWithProcess = (ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1;
        applyGenericTemplateActionWithProcess.LJI(applyGenericTemplateActionWithProcess.LIZ.LIZIZ, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$112(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.APPLY_START, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, Status.APPLY_START, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJI((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$115(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String template_id;
        TaskStatus taskStatus;
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, true, Status.PREPROCESS_FAIL, false, false, null, 0L, !((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJFF, null, 32499);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            Status status = Status.PREPROCESS_FAIL;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1;
            taskStatus = new TaskStatus(0L, template_id, true, status, false, false, null, 0L, !optimizeApplyGenericTemplateActionWithProcess.LJFF, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJFF((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$116(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        TaskStatus taskStatus;
        String template_id;
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.PREPROCESS_SUCCESS, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            Status status = Status.PREPROCESS_SUCCESS;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1;
            taskStatus = new TaskStatus(0L, template_id, false, status, false, false, null, 0L, true, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJFF((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        synchronized (((SlcRenderContext) aLambdaS562S0200000_37.l1)) {
            if (!((SlcRenderContext) aLambdaS562S0200000_37.l1).keyboardMonitorInitialized) {
                ((SlcRenderContext) aLambdaS562S0200000_37.l1).keyboardMonitorInitialized = true;
                SlcOnBlurAdapterInfo slcOnBlurAdapterInfo = (SlcOnBlurAdapterInfo) aLambdaS562S0200000_37.l0;
                View view = slcOnBlurAdapterInfo.LIZIZ;
                if (view != null) {
                    ((SlcRenderContext) aLambdaS562S0200000_37.l1).keyboardMonitor = new SlcKeyboardMonitor(view.getRootView(), slcOnBlurAdapterInfo.LIZJ, slcOnBlurAdapterInfo.LIZLLL);
                    final SlcRenderContext slcRenderContext = (SlcRenderContext) aLambdaS562S0200000_37.l1;
                    SlcKeyboardMonitor slcKeyboardMonitor = slcRenderContext.keyboardMonitor;
                    if (slcKeyboardMonitor != null) {
                        SlcKeyboardMonitor.IKeyboardBehaviorListener iKeyboardBehaviorListener = new SlcKeyboardMonitor.IKeyboardBehaviorListener(slcRenderContext) { // from class: X.0zKy
                            public final SlcRenderContext LIZ;

                            @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
                            public final void onKeyboardShow(int i) {
                            }

                            @Override // com.bytedance.android.ecom.arch.slice.render.util.keyboard.SlcKeyboardMonitor.IKeyboardBehaviorListener
                            public final void onKeyboardHide() {
                                BaseSlcViewManager<?> curFocusedElement$slice_render_release = this.LIZ.getCurFocusedElement$slice_render_release();
                                if (curFocusedElement$slice_render_release != null) {
                                    curFocusedElement$slice_render_release.setFocusState$slice_render_release(false);
                                }
                            }

                            {
                                this.LIZ = slcRenderContext;
                            }
                        };
                        if (!slcKeyboardMonitor.LIZ.contains(iKeyboardBehaviorListener)) {
                            slcKeyboardMonitor.LIZ.add(iKeyboardBehaviorListener);
                        }
                    }
                } else {
                    SlcDebug.assertNotPossible(null, AFLambdaS335S0000000_37.get$arr$(26));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String str = ((C1233480i5v) aLambdaS562S0200000_37.l0).LIZJ;
        if (str == null) {
            str = "";
        }
        IBuilder iBuilderCreateBuilder = ((RetrofitTask) ((ALambdaS921S0100000_37) aLambdaS562S0200000_37.l1).l0).g.createBuilder(str);
        if (iBuilderCreateBuilder != null) {
            iBuilderCreateBuilder.setCommonExtraInfo((C1233480i5v) aLambdaS562S0200000_37.l0);
            IRetrofit iRetrofitBuild = iBuilderCreateBuilder.build();
            if (iRetrofitBuild != null) {
                ((HashMap) RetrofitTask.h.getValue()).put((C1233480i5v) aLambdaS562S0200000_37.l0, iRetrofitBuild);
            }
        }
        return (IRetrofit) ((HashMap) RetrofitTask.h.getValue()).get((C1233480i5v) aLambdaS562S0200000_37.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        DitoViewModel ditoViewModel = ((DitoLynxNativeModule) aLambdaS562S0200000_37.l1).getDitoViewModel();
        if (ditoViewModel != null) {
            Callback callback = (Callback) aLambdaS562S0200000_37.l0;
            DitoLynxNativeModule ditoLynxNativeModule = (DitoLynxNativeModule) aLambdaS562S0200000_37.l1;
            Map map = (Map) ditoViewModel.a.I.getValue();
            map.put("page", ditoViewModel.a.getView());
            for (String str : map.keySet()) {
                javaOnlyMap.put(str, DitoLynxNativeModule.getContainerBoundingRectOnScreen$default(ditoLynxNativeModule, str, map, null, false, 12, null));
            }
            javaOnlyMap.putInt("code", 1);
            callback.invoke(javaOnlyMap);
        } else {
            Callback callback2 = (Callback) aLambdaS562S0200000_37.l0;
            C1916670zrq.LIZ.e("DitoLynxContextModel", "asyncGetContainerBoundingRectToWindow no match view container");
            javaOnlyMap.putInt("code", 0);
            javaOnlyMap.putString("msg", "not attach to dito target");
            callback2.invoke(javaOnlyMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        DitoCubeListenerPlugin ditoCubeListenerPlugin = (DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1;
        View viewRealView = ((IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0).realView();
        ditoCubeListenerPlugin.getClass();
        BaseDitoView baseDitoViewLJI = DitoCubeListenerPlugin.LJI(viewRealView);
        if (baseDitoViewLJI != null) {
            if (Intrinsics.areEqual(baseDitoViewLJI.getDitoViewModel(), ((DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJ())) {
                ((DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LIZ().LJJLIL(1, "component_cube_first_screen").setValue(new Pair(baseDitoViewLJI, (IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
            }
        } else {
            ((DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LIZ().LJJLIL(1, "component_cube_first_screen").setValue(new Pair(null, (IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        DitoCubeListenerPlugin ditoCubeListenerPlugin = (DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1;
        View viewRealView = ((IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0).realView();
        ditoCubeListenerPlugin.getClass();
        BaseDitoView baseDitoViewLJI = DitoCubeListenerPlugin.LJI(viewRealView);
        if (baseDitoViewLJI != null) {
            if (Intrinsics.areEqual(baseDitoViewLJI.getDitoViewModel(), ((DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJ())) {
                ((DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LIZ().LJJLIL(1, "component_cube_load_start").setValue(new Pair(baseDitoViewLJI, (IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
            }
        } else {
            ((DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LIZ().LJJLIL(1, "component_cube_load_start").setValue(new Pair(null, (IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$54(kotlin.jvm.internal.ALambdaS562S0200000_37 r3) {
        /*
            java.lang.Object r0 = r3.l0
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
            com.lynx.tasm.behavior.ui.LynxUI r0 = (com.lynx.tasm.behavior.ui.LynxUI) r0
            android.view.View r0 = r0.getView()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            java.lang.String r1 = "lynxBaseUI.view"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L3f
            java.lang.Object r2 = r3.l1
            com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator r2 = (com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator) r2
            java.lang.Object r0 = r3.l0
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
            com.lynx.tasm.behavior.ui.LynxUI r0 = (com.lynx.tasm.behavior.ui.LynxUI) r0
            android.view.View r0 = r0.getView()
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.graphics.drawable.Drawable r1 = r0.getDrawable()
            java.lang.String r0 = "lynxBaseUI.view.drawable"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LIZJ(r1)
            if (r0 == 0) goto L3f
            r0 = 1
        L3a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3f:
            r0 = 0
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS562S0200000_37.invoke$54(kotlin.jvm.internal.ALambdaS562S0200000_37):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$56(kotlin.jvm.internal.ALambdaS562S0200000_37 r3) {
        /*
            java.lang.Object r0 = r3.l0
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
            com.lynx.tasm.behavior.ui.LynxUI r0 = (com.lynx.tasm.behavior.ui.LynxUI) r0
            android.view.View r0 = r0.getView()
            java.lang.String r1 = "null cannot be cast to non-null type android.widget.ImageView"
            if (r0 == 0) goto L45
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r0 = r0.getDrawable()
            if (r0 == 0) goto L3d
            java.lang.Object r2 = r3.l1
            com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator r2 = (com.bytedance.ies.ugc.aweme.fmp.core.FmpCalculator) r2
            java.lang.Object r0 = r3.l0
            com.lynx.tasm.behavior.ui.LynxBaseUI r0 = (com.lynx.tasm.behavior.ui.LynxBaseUI) r0
            com.lynx.tasm.behavior.ui.LynxUI r0 = (com.lynx.tasm.behavior.ui.LynxUI) r0
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto L3f
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            android.graphics.drawable.Drawable r1 = r0.getDrawable()
            java.lang.String r0 = "(lynxBaseUI.view as ImageView).drawable"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.LIZJ(r1)
            if (r0 == 0) goto L3d
            r0 = 1
        L38:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            return r0
        L3d:
            r0 = 0
            goto L38
        L3f:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
        L45:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS562S0200000_37.invoke$56(kotlin.jvm.internal.ALambdaS562S0200000_37):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$60(kotlin.jvm.internal.ALambdaS562S0200000_37 r14) {
        /*
            com.lynx.react.bridge.JavaOnlyMap r4 = new com.lynx.react.bridge.JavaOnlyMap
            r4.<init>()
            java.lang.Object r0 = r14.l1
            com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule r0 = (com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule) r0
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r1 = r0.getDitoViewModel()
            java.lang.String r6 = "code"
            r5 = 1
            if (r1 == 0) goto L5b
            java.lang.Object r2 = r14.l0
            com.lynx.react.bridge.Callback r2 = (com.lynx.react.bridge.Callback) r2
            java.lang.Object r7 = r14.l1
            com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule r7 = (com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule) r7
            com.bytedance.locallife.dito.core.DitoFragment r0 = r1.a
            java.util.Map r9 = r0.UV()
            com.bytedance.locallife.dito.core.DitoFragment r0 = r1.a
            android.view.View r1 = r0.getView()
            java.lang.String r0 = "page"
            r9.put(r0, r1)
            java.util.Set r0 = r9.keySet()
            java.util.Iterator r1 = r0.iterator()
        L33:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L4c
            java.lang.Object r8 = r1.next()
            java.lang.String r8 = (java.lang.String) r8
            r10 = 0
            r11 = 0
            r12 = 12
            r13 = r10
            com.lynx.react.bridge.WritableMap r0 = com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule.getContainerBoundingRectOnScreen$default(r7, r8, r9, r10, r11, r12, r13)
            r4.put(r8, r0)
            goto L33
        L4c:
            r4.putInt(r6, r5)
            java.lang.Object[] r1 = new java.lang.Object[r5]
            r0 = 0
            r1[r0] = r4
            r2.invoke(r1)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L7a
        L5b:
            java.lang.Object r3 = r14.l0
            com.lynx.react.bridge.Callback r3 = (com.lynx.react.bridge.Callback) r3
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.String r1 = "DitoLynxContextModel"
            java.lang.String r0 = "asyncGetContainerBoundingRectToWindow no match view container"
            r2.e(r1, r0)
            r2 = 0
            r4.putInt(r6, r2)
            java.lang.String r1 = "msg"
            java.lang.String r0 = "not attach to dito target"
            r4.putString(r1, r0)
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r0[r2] = r4
            r3.invoke(r0)
        L7a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS562S0200000_37.invoke$60(kotlin.jvm.internal.ALambdaS562S0200000_37):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin ditoCubeListenerPlugin = (com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1;
        View viewRealView = ((com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0).realView();
        ditoCubeListenerPlugin.getClass();
        com.bytedance.locallife.dito.core.BaseDitoView baseDitoViewLJIIIIZZ = com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin.LJIIIIZZ(viewRealView);
        if (baseDitoViewLJIIIIZZ != null) {
            if (Intrinsics.areEqual(baseDitoViewLJIIIIZZ.getDitoViewModel(), ((com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJI())) {
                ((com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJ().LJJLJ(1, "component_cube_first_screen").setValue(new Pair(baseDitoViewLJIIIIZZ, (com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
            }
        } else {
            ((com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJ().LJJLJ(1, "component_cube_first_screen").setValue(new Pair(null, (com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin ditoCubeListenerPlugin = (com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1;
        View viewRealView = ((com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0).realView();
        ditoCubeListenerPlugin.getClass();
        com.bytedance.locallife.dito.core.BaseDitoView baseDitoViewLJIIIIZZ = com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin.LJIIIIZZ(viewRealView);
        if (baseDitoViewLJIIIIZZ != null) {
            if (Intrinsics.areEqual(baseDitoViewLJIIIIZZ.getDitoViewModel(), ((com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJI())) {
                ((com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJ().LJJLJ(1, "component_cube_load_start").setValue(new Pair(baseDitoViewLJIIIIZZ, (com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
            }
        } else {
            ((com.bytedance.locallife.dito.common.plugin.DitoCubeListenerPlugin) aLambdaS562S0200000_37.l1).LJ().LJJLJ(1, "component_cube_load_start").setValue(new Pair(null, (com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate) aLambdaS562S0200000_37.l0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is var node,varMap:");
        sb.append((Map) aLambdaS562S0200000_37.l1);
        sb.append(",id:");
        sb.append(((ProtoNode) aLambdaS562S0200000_37.l0).getId());
        sb.append(",bodyPostOrderArray:");
        String string = Arrays.toString(((ProtoVarNode) ((ProtoNode) aLambdaS562S0200000_37.l0)).getBodyPostOrderArray().toArray(new String[0]));
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        InterfaceC1871030ygE interfaceC1871030ygE;
        for (Map.Entry entry : ((Map) aLambdaS562S0200000_37.l1).entrySet()) {
            NodeHolder nodeHolder = (NodeHolder) ((ConcurrentHashMap) aLambdaS562S0200000_37.l0).get(entry.getKey());
            KeyEvent.Callback callbackLJIILL = null;
            if (nodeHolder != null) {
                callbackLJIILL = nodeHolder.LJIILL();
            }
            if ((callbackLJIILL instanceof InterfaceC1871030ygE) && (interfaceC1871030ygE = (InterfaceC1871030ygE) callbackLJIILL) != null) {
                interfaceC1871030ygE.setNodeData((StretchNode) entry.getValue());
            }
            NodeHolder nodeHolder2 = (NodeHolder) ((ConcurrentHashMap) aLambdaS562S0200000_37.l0).get(entry.getKey());
            if (nodeHolder2 != null) {
                nodeHolder2.LJIIL();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        int width;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFinalImageSet realWidth = ");
        ImageInfo imageInfo = (ImageInfo) aLambdaS562S0200000_37.l0;
        int height = 0;
        if (imageInfo != null) {
            width = imageInfo.getWidth();
        } else {
            width = 0;
        }
        sb.append(width);
        sb.append(", realHeight = ");
        ImageInfo imageInfo2 = (ImageInfo) aLambdaS562S0200000_37.l0;
        if (imageInfo2 != null) {
            height = imageInfo2.getHeight();
        }
        sb.append(height);
        sb.append(", cost time = ");
        sb.append(System.currentTimeMillis() - ((TempoImageView) aLambdaS562S0200000_37.l1).f8068m);
        sb.append(",thread:");
        sb.append(ThreadMethodProxy.currentThread().getName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Function2<? super Integer, ? super Integer, Unit> function2;
        ((NetworkImageSpan) aLambdaS562S0200000_37.l1).l = new BitmapDrawable(((NetworkImageSpan) aLambdaS562S0200000_37.l1).a.getResources(), (Bitmap) aLambdaS562S0200000_37.l0);
        Bitmap bitmap = (Bitmap) aLambdaS562S0200000_37.l0;
        if (bitmap != null && (function2 = ((NetworkImageSpan) aLambdaS562S0200000_37.l1).i) != null) {
            function2.invoke(Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
        }
        InterfaceC1871460ygv interfaceC1871460ygv = ((NetworkImageSpan) aLambdaS562S0200000_37.l1).f8070m;
        if (interfaceC1871460ygv != null) {
            interfaceC1871460ygv.setText(interfaceC1871460ygv.getText());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$113(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        TaskStatus taskStatus;
        String template_id;
        long jLIZ;
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyGenericTemplate-- apply template: startPreprocess last genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS562S0200000_37.l0).getTask());
        c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            if (Intrinsics.areEqual(task.getProgressSpeed(), 0.1f)) {
                TaskStatus task2 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
                Intrinsics.checkNotNull(task2);
                jLIZ = task2.getFixedDelayInterval();
            } else {
                Iterator<T> it = ((ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LIZ.LIZ.getEditorData().getPackData().iterator();
                int duration = 0;
                while (it.hasNext()) {
                    for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                        if (infiniClipOriginalData.getType() == InfiniResourceMode.VIDEO) {
                            duration += infiniClipOriginalData.getDuration();
                        }
                    }
                }
                jLIZ = (ToolsTemplateLoadingIntervalKoutu.LIZ() * duration) / 1000;
            }
            TaskStatus task3 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task3);
            taskStatus = TaskStatus.LIZ(task3, 0L, false, Status.PREPROCESS_START, false, false, Float.valueOf(0.02f), jLIZ, false, null, 32567);
        } else {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            taskStatus = new TaskStatus(0L, template_id, false, Status.PREPROCESS_START, false, true, null, 0L, true, null, false, false, false, false, 0);
        }
        ((ApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJI((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$114(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String title;
        TaskStatus taskStatus;
        C731830SgU c731830SgU = C731830SgU.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("default template: startTask last genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS562S0200000_37.l0).getTask());
        sb.append(", title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
        String template_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        c731830SgU.LJIIJ(StringBuilderCache.release(sb));
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.TASK_START, false, false, null, 0L, false, null, 32707);
        } else {
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            taskStatus = new TaskStatus(0L, template_id, false, Status.TASK_START, false, false, null, 0L, true, null, false, false, false, false, 0);
        }
        C1879100ytF c1879100ytF = (C1879100ytF) aLambdaS562S0200000_37.l1;
        GenericTemplate genericTemplate = (GenericTemplate) aLambdaS562S0200000_37.l0;
        C1879250ytU c1879250ytU = new C1879250ytU(taskStatus);
        c1879100ytF.getClass();
        ThreadExtensionKt.LIZLLL(0L, new ALambdaS311S0300000_37(c1879250ytU, genericTemplate, c1879100ytF, 39));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$117(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String title;
        TaskStatus taskStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【preprocessTimeOut】 genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS562S0200000_37.l0).getTask());
        sb.append(", title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
        String template_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
        if (task != null) {
            taskStatus = TaskStatus.LIZ(task, 0L, true, Status.PREPROCESS_TIMEOUT, false, false, null, 0L, !((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJFF, null, 32499);
        } else {
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            Status status = Status.PREPROCESS_TIMEOUT;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1;
            taskStatus = new TaskStatus(0L, template_id, true, status, false, false, null, 0L, !optimizeApplyGenericTemplateActionWithProcess.LJFF, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJFF((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$118(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String title;
        TaskStatus taskStatus;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【startApply】 genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS562S0200000_37.l0).getTask());
        sb.append(", title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
        String template_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            taskStatus = TaskStatus.LIZ(task, 0L, false, Status.APPLY_START, false, false, null, 0L, false, null, 32759);
        } else {
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            Status status = Status.APPLY_START;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1;
            taskStatus = new TaskStatus(0L, template_id, false, status, false, false, null, 0L, true, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LJFF((GenericTemplate) aLambdaS562S0200000_37.l0, new C1879250ytU(taskStatus));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$121(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String title;
        String title2;
        for (final GenericTemplate genericTemplate : (List) aLambdaS562S0200000_37.l0) {
            if (genericTemplate != null) {
                if (((AlbumAutoFilmPreload) aLambdaS562S0200000_37.l1).LIZLLL) {
                    break;
                }
                if (genericTemplate.getGenericTemplateModel() != null) {
                    ((AlbumAutoFilmPreload) aLambdaS562S0200000_37.l1).getClass();
                    C2268221DjV.LIZ().LJJJLZIJ();
                    AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
                    String template_id = null;
                    if (appGenericTemplateService.isGenericTemplateReady(genericTemplate)) {
                        ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("scene Preload, hit cache, ");
                        CKGenericTemplateModel genericTemplateModel = genericTemplate.getGenericTemplateModel();
                        if (genericTemplateModel != null) {
                            title = genericTemplateModel.getTitle();
                        } else {
                            title = null;
                        }
                        sb.append(title);
                        sb.append(", ");
                        CKGenericTemplateModel genericTemplateModel2 = genericTemplate.getGenericTemplateModel();
                        if (genericTemplateModel2 != null) {
                            template_id = genericTemplateModel2.getTemplate_id();
                        }
                        sb.append(template_id);
                        ToolsLogUtil.i(genericTemplatePerfOpt, StringBuilderCache.release(sb));
                        AlbumAutoFilmPreload albumAutoFilmPreload = (AlbumAutoFilmPreload) aLambdaS562S0200000_37.l1;
                        CKGenericTemplateModel genericTemplateModel3 = genericTemplate.getGenericTemplateModel();
                        Intrinsics.checkNotNull(genericTemplateModel3);
                        albumAutoFilmPreload.LIZ(0, genericTemplateModel3, 0L, "");
                    } else {
                        ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt2 = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("scene Preload, begin preload, ");
                        CKGenericTemplateModel genericTemplateModel4 = genericTemplate.getGenericTemplateModel();
                        if (genericTemplateModel4 != null) {
                            title2 = genericTemplateModel4.getTitle();
                        } else {
                            title2 = null;
                        }
                        sb2.append(title2);
                        sb2.append(", ");
                        CKGenericTemplateModel genericTemplateModel5 = genericTemplate.getGenericTemplateModel();
                        if (genericTemplateModel5 != null) {
                            template_id = genericTemplateModel5.getTemplate_id();
                        }
                        sb2.append(template_id);
                        ToolsLogUtil.i(genericTemplatePerfOpt2, StringBuilderCache.release(sb2));
                        final long jCurrentTimeMillis = System.currentTimeMillis();
                        ((AlbumAutoFilmPreload) aLambdaS562S0200000_37.l1).getClass();
                        C2268221DjV.LIZ().LJJJLZIJ();
                        ResourcePriorityStrategy resourcePriorityStrategy = ResourcePriorityStrategy.InsertFrontOnly;
                        final AlbumAutoFilmPreload albumAutoFilmPreload2 = (AlbumAutoFilmPreload) aLambdaS562S0200000_37.l1;
                        appGenericTemplateService.LJIIIIZZ(genericTemplate, resourcePriorityStrategy, new NPGenericTemplatePresetProcessCallback() { // from class: X.0yok
                            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                            public final void onFailure(NPError nPError) {
                                String title3;
                                String template_id2;
                                super.onFailure(nPError);
                                ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt3 = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("scene Preload, fail , ");
                                CKGenericTemplateModel genericTemplateModel6 = genericTemplate.getGenericTemplateModel();
                                String msg = null;
                                if (genericTemplateModel6 != null) {
                                    title3 = genericTemplateModel6.getTitle();
                                } else {
                                    title3 = null;
                                }
                                sb3.append(title3);
                                sb3.append(", ");
                                CKGenericTemplateModel genericTemplateModel7 = genericTemplate.getGenericTemplateModel();
                                if (genericTemplateModel7 != null) {
                                    template_id2 = genericTemplateModel7.getTemplate_id();
                                } else {
                                    template_id2 = null;
                                }
                                sb3.append(template_id2);
                                ToolsLogUtil.i(genericTemplatePerfOpt3, StringBuilderCache.release(sb3));
                                AlbumAutoFilmPreload albumAutoFilmPreload3 = albumAutoFilmPreload2;
                                CKGenericTemplateModel genericTemplateModel8 = genericTemplate.getGenericTemplateModel();
                                Intrinsics.checkNotNull(genericTemplateModel8);
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("error: ");
                                if (nPError != null) {
                                    msg = nPError.getMsg();
                                }
                                sb4.append(msg);
                                albumAutoFilmPreload3.LIZ(2, genericTemplateModel8, jCurrentTimeMillis2, StringBuilderCache.release(sb4));
                            }

                            @Override // com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback
                            public final void onSuccess(NPPreset nPPreset) {
                                String title3;
                                super.onSuccess(nPPreset);
                                ToolsLogBusiness.GenericTemplatePerfOpt genericTemplatePerfOpt3 = ToolsLogBusiness.GenericTemplatePerfOpt.INSTANCE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("scene Preload,  success ,");
                                CKGenericTemplateModel genericTemplateModel6 = genericTemplate.getGenericTemplateModel();
                                String template_id2 = null;
                                if (genericTemplateModel6 != null) {
                                    title3 = genericTemplateModel6.getTitle();
                                } else {
                                    title3 = null;
                                }
                                sb3.append(title3);
                                sb3.append(", ");
                                CKGenericTemplateModel genericTemplateModel7 = genericTemplate.getGenericTemplateModel();
                                if (genericTemplateModel7 != null) {
                                    template_id2 = genericTemplateModel7.getTemplate_id();
                                }
                                sb3.append(template_id2);
                                ToolsLogUtil.i(genericTemplatePerfOpt3, StringBuilderCache.release(sb3));
                                AlbumAutoFilmPreload albumAutoFilmPreload3 = albumAutoFilmPreload2;
                                CKGenericTemplateModel genericTemplateModel8 = genericTemplate.getGenericTemplateModel();
                                Intrinsics.checkNotNull(genericTemplateModel8);
                                albumAutoFilmPreload3.LIZ(1, genericTemplateModel8, System.currentTimeMillis() - jCurrentTimeMillis, "");
                            }
                        });
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        DitoViewModel ditoViewModel = ((DitoLynxNativeModule) aLambdaS562S0200000_37.l1).getDitoViewModel();
        if (ditoViewModel != null) {
            Callback callback = (Callback) aLambdaS562S0200000_37.l0;
            DitoLynxNativeModule ditoLynxNativeModule = (DitoLynxNativeModule) aLambdaS562S0200000_37.l1;
            Map map = (Map) ditoViewModel.a.I.getValue();
            map.put("page", ditoViewModel.a.getView());
            for (String str : map.keySet()) {
                View view = (View) map.get(str);
                if (view != null) {
                    javaOnlyMap.put(str, DitoLynxNativeModule.getContainerBoundingRectOnParent$default(ditoLynxNativeModule, view, ditoViewModel.a.getView(), false, 4, null));
                } else {
                    JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                    javaOnlyMap2.putInt("code", 0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append(" view is null");
                    javaOnlyMap2.putString("msg", StringBuilderCache.release(sb));
                    javaOnlyMap.put(str, javaOnlyMap2);
                }
            }
            javaOnlyMap.putInt("code", 1);
            callback.invoke(javaOnlyMap);
        } else {
            Callback callback2 = (Callback) aLambdaS562S0200000_37.l0;
            C1916670zrq.LIZ.e("DitoLynxContextModel", "asyncGetContainerBounding no match view container");
            javaOnlyMap.putInt("code", 0);
            javaOnlyMap.putString("msg", "not attach to dito target");
            callback2.invoke(javaOnlyMap);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Object json;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (((LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ() instanceof String) {
            json = String.valueOf(((LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ());
        } else {
            json = "";
            if (((LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ() != null) {
                Gson gson = new Gson();
                Object objLIZJ = ((LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ();
                if (objLIZJ != null) {
                    json = objLIZJ;
                }
                json = GsonProtectorUtils.toJson(gson, json);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===stringifyData,nodeTag:");
        sb.append(((LynxDitoModel) aLambdaS562S0200000_37.l1).LIZIZ.LIZIZ);
        sb.append(",cost:");
        sb.append(jCurrentTimeMillis2);
        c1916670zrq.d("LynxDitoModel", StringBuilderCache.release(sb));
        MutableLiveData mutableLiveDataLJJLIL = ((DitoViewModel) aLambdaS562S0200000_37.l0).g.LJJLIL(0, "LYNX_DATA_DECODE_ACTION");
        LynxDitoModel lynxDitoModel = (LynxDitoModel) aLambdaS562S0200000_37.l1;
        mutableLiveDataLJJLIL.setValue(new C1906200zax(lynxDitoModel.LIZIZ.LIZIZ, jCurrentTimeMillis2, lynxDitoModel.LJIIIIZZ));
        return json;
    }

    public static final Object invoke$47(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String string;
        Map<String, Object> globalTrackParams;
        Object obj;
        List<String> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(((BaseDitoModel) aLambdaS562S0200000_37.l0).LIZIZ.LIZIZ);
        String strLJ = DitoExtUtilsKt.LJ((DitoViewModel) aLambdaS562S0200000_37.l1);
        if (DitoExtUtilsKt.isNotNullOrEmpty(strLJ)) {
            Intrinsics.checkNotNull(strLJ);
            listMutableListOf.add(strLJ);
        }
        if (Intrinsics.areEqual(((DitoViewModel) aLambdaS562S0200000_37.l1).d, "goods_detail_page") && Intrinsics.areEqual(strLJ, PoiBizCode.TRIP.bizCode)) {
            DitoPageInfo ditoPageInfoLIZIZ = DitoExtUtilsKt.LIZIZ((DitoViewModel) aLambdaS562S0200000_37.l1);
            if (ditoPageInfoLIZIZ != null && (globalTrackParams = ditoPageInfoLIZIZ.getGlobalTrackParams()) != null && (obj = globalTrackParams.get("industry_biz_type")) != null) {
                string = obj.toString();
            } else {
                string = null;
            }
            if (DitoExtUtilsKt.isNotNullOrEmpty(string)) {
                listMutableListOf.add(string);
            }
        }
        if (!(listMutableListOf instanceof Collection) || !listMutableListOf.isEmpty()) {
            for (String str : listMutableListOf) {
                if (str == null || str.length() == 0) {
                    return null;
                }
            }
        }
        return CollectionsKt___CollectionsKt.joinToString$default(listMutableListOf, "_", null, null, 0, null, null, 62, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        ThreadLocal<Boolean> threadLocal;
        Function1 function1;
        ITempoTagShowService iTempoTagShowService;
        ThreadLocal<Boolean> threadLocal2;
        C1868540ycD c1868540ycD = (C1868540ycD) ((DefaultPipeLineController$load$launch$1.AnonymousClass4) aLambdaS562S0200000_37.l1).$loadConfig.element;
        if (c1868540ycD != null && (threadLocal2 = c1868540ycD.LIZJ) != null) {
            threadLocal2.set(Boolean.TRUE);
        }
        DefaultPipeLineController$load$launch$1.AnonymousClass4 anonymousClass4 = (DefaultPipeLineController$load$launch$1.AnonymousClass4) aLambdaS562S0200000_37.l1;
        C1868540ycD c1868540ycD2 = (C1868540ycD) anonymousClass4.$loadConfig.element;
        DefaultPipeLineController$load$launch$1 defaultPipeLineController$load$launch$1 = DefaultPipeLineController$load$launch$1.this;
        C1868410yc0.LIZ(c1868540ycD2, defaultPipeLineController$load$launch$1.$rootView, (ConcurrentHashMap) aLambdaS562S0200000_37.l0, (Card) defaultPipeLineController$load$launch$1.$card.element);
        DefaultPipeLineController$load$launch$1.AnonymousClass4 anonymousClass42 = (DefaultPipeLineController$load$launch$1.AnonymousClass4) aLambdaS562S0200000_37.l1;
        C1868540ycD c1868540ycD3 = (C1868540ycD) anonymousClass42.$loadConfig.element;
        DefaultPipeLineController$load$launch$1 defaultPipeLineController$load$launch$12 = DefaultPipeLineController$load$launch$1.this;
        NotificationsTaskKt.LIZ(c1868540ycD3, defaultPipeLineController$load$launch$12.$rootView, (Card) defaultPipeLineController$load$launch$12.$card.element);
        DefaultPipeLineController$load$launch$1.AnonymousClass4 anonymousClass43 = (DefaultPipeLineController$load$launch$1.AnonymousClass4) aLambdaS562S0200000_37.l1;
        C1868540ycD c1868540ycD4 = (C1868540ycD) anonymousClass43.$loadConfig.element;
        DefaultPipeLineController$load$launch$1 defaultPipeLineController$load$launch$13 = DefaultPipeLineController$load$launch$1.this;
        EvilView rootView = defaultPipeLineController$load$launch$13.$rootView;
        final Map data = defaultPipeLineController$load$launch$13.$data;
        C1868370ybw viewLoadConfig = defaultPipeLineController$load$launch$13.$viewLoadConfig;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewLoadConfig, "viewLoadConfig");
        if (c1868540ycD4 != null) {
            C1868610ycK c1868610ycK = c1868540ycD4.LJIIJ;
            if (c1868610ycK != null) {
                c1868540ycD4.LJFF.getClass();
                ITempoTagShowService iTempoTagShowService2 = (ITempoTagShowService) ServiceManager.get().getServiceForReal(ITempoTagShowService.class);
                if (iTempoTagShowService2 != null) {
                    iTempoTagShowService2.LIZIZ(c1868610ycK);
                }
            }
            C1868610ycK c1868610ycK2 = c1868540ycD4.LJIIJ;
            if (c1868610ycK2 != null) {
                new Object() { // from class: X.0ybz
                };
                c1868610ycK2.getClass();
                if (c1868610ycK2.LIZIZ && (iTempoTagShowService = (ITempoTagShowService) ServiceManager.get().getServiceForReal(ITempoTagShowService.class)) != null) {
                    iTempoTagShowService.LIZ();
                }
            }
        }
        DefaultPipeLineController$load$launch$1.AnonymousClass4 anonymousClass44 = (DefaultPipeLineController$load$launch$1.AnonymousClass4) aLambdaS562S0200000_37.l1;
        T t2 = anonymousClass44.$loadConfig.element;
        if (t2 != 0 && (function1 = DefaultPipeLineController$load$launch$1.this.$endCallback) != null) {
            function1.invoke(t2);
        }
        C1868540ycD c1868540ycD5 = (C1868540ycD) ((DefaultPipeLineController$load$launch$1.AnonymousClass4) aLambdaS562S0200000_37.l1).$loadConfig.element;
        if (c1868540ycD5 != null && (threadLocal = c1868540ycD5.LIZJ) != null) {
            threadLocal.set(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String message;
        String message2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fail to execute ");
        sb.append(((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getExpr());
        sb.append(",msg:");
        Throwable throwable = ((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getThrowable();
        if (throwable != null) {
            message = throwable.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        sb.append(",biz:");
        sb.append(((SlcTemplateContext) aLambdaS562S0200000_37.l1).getRenderContext().getBiz());
        sb.append(",template name:");
        sb.append(((SlcTemplateContext) aLambdaS562S0200000_37.l1).getTemplateName());
        sb.append('}');
        String strRelease = StringBuilderCache.release(sb);
        Throwable throwable2 = ((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getThrowable();
        String str = "";
        if (throwable2 == null || (message2 = throwable2.getMessage()) == null) {
            message2 = "";
        }
        C1895700zK1 c1895700zK1 = new C1895700zK1();
        c1895700zK1.LIZIZ = message2;
        c1895700zK1.LIZ = "expr";
        String expr = ((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getExpr();
        if (expr != null) {
            str = expr;
        }
        c1895700zK1.LIZJ = str;
        ((SlcTemplateContext) aLambdaS562S0200000_37.l1).getRenderContext().logEventSync$slice_render_release("slice_normal_error", c1895700zK1.LIZ((SlcTemplateContext) aLambdaS562S0200000_37.l1));
        C1896230zKs.LIZ(new C1896230zKs("EXPRESSION_ERROR", "expr_error", strRelease, ((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getExpr(), null, null, 48), (SlcTemplateContext) aLambdaS562S0200000_37.l1, ((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getThrowable(), false, 4);
        SlcEventHelper slcEventHelper = SlcEventHelper.INSTANCE;
        new SlcMonitorEvent(slcEventHelper.buildCommonCategory((SlcTemplateContext) aLambdaS562S0200000_37.l1), "express", "expr_error", null, null, slcEventHelper.buildCommonExtraLog((SlcTemplateContext) aLambdaS562S0200000_37.l1), ((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getExpr(), strRelease, ((SlcExprErrorInfo) aLambdaS562S0200000_37.l0).getThrowable(), null, null, 1560, null).report();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$59(kotlin.jvm.internal.ALambdaS562S0200000_37 r19) {
        /*
            com.lynx.react.bridge.JavaOnlyMap r6 = new com.lynx.react.bridge.JavaOnlyMap
            r6.<init>()
            r3 = r19
            java.lang.Object r0 = r3.l1
            com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule r0 = (com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule) r0
            com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r10 = r0.getDitoViewModel()
            java.lang.String r7 = "msg"
            r5 = 1
            java.lang.String r8 = "code"
            r4 = 0
            if (r10 == 0) goto L90
            java.lang.Object r9 = r3.l0
            com.lynx.react.bridge.Callback r9 = (com.lynx.react.bridge.Callback) r9
            java.lang.Object r14 = r3.l1
            com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule r14 = (com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule) r14
            com.bytedance.locallife.dito.core.DitoFragment r0 = r10.a
            java.util.Map r2 = r0.UV()
            com.bytedance.locallife.dito.core.DitoFragment r0 = r10.a
            android.view.View r1 = r0.getView()
            java.lang.String r0 = "page"
            r2.put(r0, r1)
            java.util.Set r0 = r2.keySet()
            java.util.Iterator r13 = r0.iterator()
        L38:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto L82
            java.lang.Object r1 = r13.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r15 = r2.get(r1)
            android.view.View r15 = (android.view.View) r15
            if (r15 == 0) goto L63
            com.bytedance.locallife.dito.core.DitoFragment r0 = r10.a
            android.view.View r16 = r0.getView()
            r19 = 0
            r18 = 4
            r17 = r4
            com.lynx.react.bridge.WritableMap r0 = com.bytedance.locallife.dito.common.lynx.DitoLynxNativeModule.getContainerBoundingRectOnParent$default(r14, r15, r16, r17, r18, r19)
            r6.put(r1, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto L38
        L63:
            com.lynx.react.bridge.JavaOnlyMap r12 = new com.lynx.react.bridge.JavaOnlyMap
            r12.<init>()
            r12.putInt(r8, r4)
            java.lang.StringBuilder r11 = com.bytedance.memoryx.StringBuilderCache.get()
            r11.append(r1)
            java.lang.String r0 = " view is null"
            r11.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r11)
            r12.putString(r7, r0)
            r6.put(r1, r12)
            goto L38
        L82:
            r6.putInt(r8, r5)
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r0[r4] = r6
            r9.invoke(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            if (r0 != 0) goto Lac
        L90:
            java.lang.Object r3 = r3.l0
            com.lynx.react.bridge.Callback r3 = (com.lynx.react.bridge.Callback) r3
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.String r1 = "DitoLynxContextModel"
            java.lang.String r0 = "asyncGetContainerBounding no match view container"
            r2.e(r1, r0)
            r6.putInt(r8, r4)
            java.lang.String r0 = "not attach to dito target"
            r6.putString(r7, r0)
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r0[r4] = r6
            r3.invoke(r0)
        Lac:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS562S0200000_37.invoke$59(kotlin.jvm.internal.ALambdaS562S0200000_37):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        Object json;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (((com.bytedance.locallife.dito.common.model.LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ() instanceof String) {
            json = String.valueOf(((com.bytedance.locallife.dito.common.model.LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ());
        } else {
            json = "";
            if (((com.bytedance.locallife.dito.common.model.LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ() != null) {
                Gson gson = new Gson();
                Object objLIZJ = ((com.bytedance.locallife.dito.common.model.LynxDitoModel) aLambdaS562S0200000_37.l1).LIZJ();
                if (objLIZJ != null) {
                    json = objLIZJ;
                }
                json = GsonProtectorUtils.toJson(gson, json);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("===stringifyData,nodeTag:");
        sb.append(((com.bytedance.locallife.dito.common.model.LynxDitoModel) aLambdaS562S0200000_37.l1).LIZIZ.LIZIZ);
        sb.append(",cost:");
        sb.append(jCurrentTimeMillis2);
        c1916390zrO.d("LynxDitoModel", StringBuilderCache.release(sb));
        MutableLiveData mutableLiveDataLJJLJ = ((com.bytedance.locallife.dito.core.viewmodel.DitoViewModel) aLambdaS562S0200000_37.l0).g.LJJLJ(0, "LYNX_DATA_DECODE_ACTION");
        com.bytedance.locallife.dito.common.model.LynxDitoModel lynxDitoModel = (com.bytedance.locallife.dito.common.model.LynxDitoModel) aLambdaS562S0200000_37.l1;
        mutableLiveDataLJJLJ.setValue(new C1906210zay(lynxDitoModel.LIZIZ.LIZIZ, jCurrentTimeMillis2, lynxDitoModel.LJIIIZ));
        return json;
    }

    public static /* bridge */ /* synthetic */ Object invoke$119(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        String title;
        TaskStatus taskStatus;
        int iLIZ;
        long fixedDelayInterval;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【startPreprocess】 genericTemplate.task = ");
        sb.append(((GenericTemplate) aLambdaS562S0200000_37.l0).getTask());
        sb.append(", title=");
        CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
        String template_id = null;
        if (genericTemplateModel != null) {
            title = genericTemplateModel.getTitle();
        } else {
            title = null;
        }
        sb.append(title);
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        if (((GenericTemplate) aLambdaS562S0200000_37.l0).getTask() != null) {
            TaskStatus task = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task);
            if (Intrinsics.areEqual(task.getProgressSpeed(), 0.1f)) {
                TaskStatus task2 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
                Intrinsics.checkNotNull(task2);
                fixedDelayInterval = task2.getFixedDelayInterval();
            } else {
                Iterator<T> it = ((OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1).LIZ.LIZ.getEditorData().getPackData().iterator();
                int duration = 0;
                while (it.hasNext()) {
                    for (InfiniClipOriginalData infiniClipOriginalData : ((InfiniPackData) it.next()).getOriginDataList()) {
                        if (infiniClipOriginalData.getType() == InfiniResourceMode.VIDEO) {
                            duration += infiniClipOriginalData.getDuration();
                        }
                    }
                }
                if (duration > 0) {
                    iLIZ = (ToolsTemplateLoadingIntervalKoutu.LIZ() * duration) / 1000;
                } else {
                    iLIZ = ToolsTemplateLoadingIntervalAigc.LIZ();
                }
                fixedDelayInterval = iLIZ;
            }
            C545170LJo.LIZ("【startPreprocess】 fixedDelayInterval:" + fixedDelayInterval);
            TaskStatus task3 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getTask();
            Intrinsics.checkNotNull(task3);
            taskStatus = TaskStatus.LIZ(task3, 0L, false, Status.PREPROCESS_START, false, false, Float.valueOf(0.02f), fixedDelayInterval, false, null, 32567);
        } else {
            CKGenericTemplateModel genericTemplateModel2 = ((GenericTemplate) aLambdaS562S0200000_37.l0).getGenericTemplateModel();
            if (genericTemplateModel2 != null) {
                template_id = genericTemplateModel2.getTemplate_id();
            }
            Status status = Status.PREPROCESS_START;
            OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1;
            taskStatus = new TaskStatus(0L, template_id, false, status, false, false, null, 0L, true, null, optimizeApplyGenericTemplateActionWithProcess.LIZJ, optimizeApplyGenericTemplateActionWithProcess.LIZLLL, false, false, 0);
        }
        OptimizeApplyGenericTemplateActionWithProcess optimizeApplyGenericTemplateActionWithProcess2 = (OptimizeApplyGenericTemplateActionWithProcess) aLambdaS562S0200000_37.l1;
        optimizeApplyGenericTemplateActionWithProcess2.LJIIIZ = true;
        ThreadExtensionKt.postOnUIThread(300L, new ALambdaS311S0300000_37(optimizeApplyGenericTemplateActionWithProcess2, (GenericTemplate) aLambdaS562S0200000_37.l0, taskStatus, 42));
        return Unit.INSTANCE;
    }

    public static final Object invoke$48(ALambdaS562S0200000_37 aLambdaS562S0200000_37) {
        boolean zAreEqual;
        List<String> listLJJJJL;
        Map<String, Object> data;
        DitoPageInfo ditoPageInfoLIZIZ = DitoExtUtilsKt.LIZIZ((DitoViewModel) aLambdaS562S0200000_37.l1);
        if (ditoPageInfoLIZIZ != null && (data = ditoPageInfoLIZIZ.getData()) != null) {
            zAreEqual = Intrinsics.areEqual(data.get("_dito_enable_preset_height_cache"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((BaseDitoModel) aLambdaS562S0200000_37.l0).LIZIZ.LIZIZ);
            sb.append(" 页面特性未开");
            Log.i("DitoPresetSizeCacheConfig", StringBuilderCache.release(sb));
            return Boolean.FALSE;
        }
        C1910320zhb c1910320zhb = ((BaseDitoModel) aLambdaS562S0200000_37.l0).LIZIZ;
        c1910320zhb.getClass();
        if (!Intrinsics.areEqual(C1910320zhb.LJIIJ(c1910320zhb), "body")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(((BaseDitoModel) aLambdaS562S0200000_37.l0).LIZIZ.LIZIZ);
            sb2.append(" 非body容器");
            Log.i("DitoPresetSizeCacheConfig", StringBuilderCache.release(sb2));
            return Boolean.FALSE;
        }
        DitoNode ditoNode = ((BaseDitoModel) aLambdaS562S0200000_37.l0).LIZIZ.LIZ;
        if (ditoNode != null && Intrinsics.areEqual(ditoNode.isPresetSizeCacheEnable(), Boolean.FALSE)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(((BaseDitoModel) aLambdaS562S0200000_37.l0).LIZIZ.LIZIZ);
            sb3.append(" 组件特性关闭");
            Log.i("DitoPresetSizeCacheConfig", StringBuilderCache.release(sb3));
            return Boolean.FALSE;
        }
        String strLJ = DitoExtUtilsKt.LJ((DitoViewModel) aLambdaS562S0200000_37.l1);
        String str = ((BaseDitoModel) aLambdaS562S0200000_37.l0).LIZIZ.LIZIZ;
        if (Intrinsics.areEqual(((DitoViewModel) aLambdaS562S0200000_37.l1).d, "goods_detail_page")) {
            if (Intrinsics.areEqual(strLJ, PoiBizCode.TRIP.bizCode)) {
                C966670b9a c966670b9a = C966610b9U.LIZJ;
                if (!c966670b9a.LIZIZ.isEmpty()) {
                    return Boolean.valueOf(c966670b9a.LIZIZ.contains(str));
                }
                return Boolean.valueOf(!c966670b9a.LIZJ.contains(str));
            }
            if (Intrinsics.areEqual(strLJ, PoiBizCode.FOOD.bizCode)) {
                String[] strArr = C16PJ.LIZ;
                C16PI c16pi = (C16PI) SettingsManager.getInstance().getValueSafely("poi_trade_setting", C16PI.class, null);
                if (c16pi == null || (listLJJJJL = c16pi.LJJJJL()) == null) {
                    listLJJJJL = C16PJ.LJII;
                }
                return Boolean.valueOf(!listLJJJJL.contains(str));
            }
            if (Intrinsics.areEqual(strLJ, PoiBizCode.DELIVER.bizCode)) {
                C1918150zuE.LIZ.getClass();
                C1918120zuB c1918120zuB = C1918150zuE.LIZIZ;
                if (c1918120zuB.LIZ() == 1) {
                    List<String> listLIZJ = c1918120zuB.LIZJ();
                    if (listLIZJ != null) {
                        return Boolean.valueOf(listLIZJ.contains(str));
                    }
                    return Boolean.FALSE;
                }
                if (c1918120zuB.LIZ() == 2) {
                    List<String> listLIZIZ = c1918120zuB.LIZIZ();
                    if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                        return Boolean.valueOf(!c1918120zuB.LIZIZ().contains(str));
                    }
                    return Boolean.TRUE;
                }
                return Boolean.FALSE;
            }
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0038 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS562S0200000_37 r14) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS562S0200000_37.invoke$7(kotlin.jvm.internal.ALambdaS562S0200000_37):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(C1873090yjY c1873090yjY, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = c1873090yjY;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS562S0200000_37(DitoFragment ditoFragment, DitoFragment ditoFragment2, CopyOnWriteArrayList<BaseDitoModel<?>> copyOnWriteArrayList) {
        super(0);
        this.$t = copyOnWriteArrayList;
        this.l1 = ditoFragment;
        this.l0 = ditoFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(com.bytedance.locallife.dito.core.viewmodel.DitoViewModel ditoViewModel, C1914690zoe c1914690zoe, int i) {
        super(0);
        this.$t = i;
        this.l1 = ditoViewModel;
        this.l0 = c1914690zoe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcScrollElementView slcScrollElementView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcScrollElementView;
        this.l0 = canvas;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SCSceneStateSaveStrategy sCSceneStateSaveStrategy, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = sCSceneStateSaveStrategy;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(TempoImageView tempoImageView, ImageInfo imageInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = tempoImageView;
        this.l0 = imageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(PoiBusinessHomedLiveFloatPlugin poiBusinessHomedLiveFloatPlugin, PoiBundle poiBundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = poiBusinessHomedLiveFloatPlugin;
        this.l0 = poiBundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS562S0200000_37(SlcAsyncImageElementView slcAsyncImageElementView, Canvas canvas, int i) {
        super(0);
        this.$t = i;
        this.l1 = slcAsyncImageElementView;
        this.l0 = canvas;
    }
}
