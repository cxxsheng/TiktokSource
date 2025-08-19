package m.l.lynx.svs.svsimpl.initialize;

import X.C1532430ps6;
import X.C1558930qYq;
import X.C1559140qZB;
import X.C1559240qZL;
import X.C19PI;
import X.C2401111IsM;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.bytedance.android.lotus.ILotusLynxProvider;
import com.bytedance.android.lotus.service.ad.provider.LotusLynxProvider;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.hunter.base.IHunterLynxElementsService;
import com.bytedance.ies.xelement.LynxAudio;
import com.bytedance.ies.xelement.LynxBounceView;
import com.bytedance.ies.xelement.LynxImpressionView;
import com.bytedance.ies.xelement.LynxLottieView;
import com.bytedance.ies.xelement.LynxScrollView;
import com.bytedance.ies.xelement.LynxVideoManager;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.bytedance.ies.xelement.XElementConfigLite;
import com.bytedance.ies.xelement.XElementInitializer;
import com.bytedance.ies.xelement.XElementInitializerLite;
import com.bytedance.ies.xelement.alphavideo.LynxAlphaVideo;
import com.bytedance.ies.xelement.api.IXSyncResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.ies.xelement.banner.LynxSwiperItemView;
import com.bytedance.ies.xelement.banner.LynxSwiperView;
import com.bytedance.ies.xelement.blockevent.LynxBlockTouchView;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.ies.xelement.defaultimpl.player.impl.DefaultLynxAudioPlayerConfig;
import com.bytedance.ies.xelement.defaultimpl.player.impl.ResourceLoaderPlayableTransformer;
import com.bytedance.ies.xelement.input.AutoHeightInputShadowNode;
import com.bytedance.ies.xelement.input.LynxInputView;
import com.bytedance.ies.xelement.input.LynxTextAreaView;
import com.bytedance.ies.xelement.live.LynxLiveView;
import com.bytedance.ies.xelement.localize.LocalizeAdapter;
import com.bytedance.ies.xelement.overlay.LynxOverlayViewProxy;
import com.bytedance.ies.xelement.picker.LynxPickerView;
import com.bytedance.ies.xelement.pickview.LynxPickView;
import com.bytedance.ies.xelement.pickview.LynxPickerViewColumn;
import com.bytedance.ies.xelement.text.inlineimage.LynxInlineImageShadowNode;
import com.bytedance.ies.xelement.text.inlinetext.LynxInlineTextShadowNode;
import com.bytedance.ies.xelement.text.inlinetruncation.LynxInlineTruncationShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextShadowNode;
import com.bytedance.ies.xelement.text.text.LynxTextUI;
import com.bytedance.ies.xelement.video.pro.LynxVideoUI;
import com.bytedance.ies.xelement.webview.api.LynxWebView;
import com.bytedance.lynx.map.LynxMapView;
import com.bytedance.lynx.media.LynxVideoEngineUI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.container.NovelContainerGlobalConfig;
import com.bytedance.novel.open_novel_api.container.INovelContainerGlobalConfig;
import com.bytedance.xelement.markdown.Markdown;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.bytedance.xelement.markdown.MarkdownUI;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.lynx.canvas.UICanvas;
import com.lynx.component.svg.SvgLoader;
import com.lynx.component.svg.UISvg;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.XElementBehavior;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxFlattenUI;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.behavior.ui.canvas.LynxHeliumCanvas;
import com.lynx.tasm.behavior.ui.view.UIView;
import com.lynx.tasm.image.AutoSizeImage;
import com.lynx.tasm.ui.image.FlattenUIImage;
import com.lynx.tasm.ui.image.FrescoInlineImageShadowNode;
import com.lynx.tasm.ui.image.UIFilterImage;
import com.lynx.tasm.ui.image.UIImage;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IRelatedVideoService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.innovation.AdInnovationServiceImpl;
import com.ss.android.ugc.aweme.ad.innovation.IAdInnovationService;
import com.ss.android.ugc.aweme.api.ICJApiService;
import com.ss.android.ugc.aweme.bullet.api.ICommonBehaviorService;
import com.ss.android.ugc.aweme.cjpay.CJApiServiceImpl;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.service.ECAIGuideService;
import com.ss.android.ugc.aweme.commerce.service.aiguide.IECAIGuideService;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeGlueService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.marketing.api.IMarketingXProviderService;
import com.ss.android.ugc.aweme.marketing.impl.xelement.MarketingXProviderService;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.datasource.SimplePlayUrlConstructor;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS389S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import m.l.lynx.svs.lynx.CommonLynxBehaviorService;
import m.l.lynx.svs.svsimpl.initialize.DefaultXResourceLoader;
import m.l.lynx.svs.svsimpl.initialize.xaudio.ActivityMonitorImpl;
import m.l.lynx.svs.svsimpl.initialize.xaudio.LynxMusicMetricsPlugin;

/* loaded from: classes26.dex */
public final class LynxBehaviorProvider {
    public static boolean LIZ;
    public static final List<Behavior> LIZIZ = new ArrayList();

    static {
        LIZIZ();
    }

    @JvmStatic
    public static final void LIZIZ() {
        if (LIZ) {
            return;
        }
        XElementInitializer value = XElementInitializer.LIZIZ.getValue();
        new Object() { // from class: X.0qYo
            public Function1<? super Context, ? extends AbstractC2349481GrH> LIZ;
        };
        AFLambdaS389S0000000_31 provider = AFLambdaS389S0000000_31.get$arr$(112);
        Intrinsics.checkNotNullParameter(provider, "provider");
        C1558930qYq c1558930qYq = new C1558930qYq(provider);
        value.getClass();
        value.LIZ = c1558930qYq;
        XElementInitializerLite companion = XElementInitializerLite.Companion.getInstance();
        XElementConfigLite.Builder builder = new XElementConfigLite.Builder();
        builder.setDeclarativeVideoPlayBoxViewProvider(AFLambdaS389S0000000_31.get$arr$(113));
        companion.setConfig(builder.build());
        LIZ = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final List<Behavior> LIZ(ContextProviderFactory contextProviderFactory) {
        ICommonBehaviorService iCommonBehaviorServiceLIZ;
        IAdInnovationService iAdInnovationServiceLIZIZ;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        Object obj;
        Object objCreateFailure5;
        List<Behavior> listLIZIZ;
        ILiveOuterService iLiveOuterService;
        IECAIGuideService eCAIGuideService;
        Boolean boolValueOf;
        Behavior behavior;
        INovelContainerGlobalConfig iNovelContainerGlobalConfigLIZIZ;
        List<Object> behaviors;
        Behavior behavior2;
        ILotusLynxProvider iLotusLynxProviderLIZ;
        List<Behavior> behaviors2;
        Behavior behavior3;
        List<Object> listLJJLIIIIJ;
        Behavior behavior4;
        IMarketingXProviderService iMarketingXProviderServiceLIZ;
        Boolean boolValueOf2;
        List<Object> behaviors3;
        Behavior behavior5;
        List<Behavior> listEmptyList;
        C1532430ps6 c1532430ps6LJFF;
        Object objCreateFailure6 = null;
        final DefaultXResourceLoader defaultXResourceLoader = new DefaultXResourceLoader(new TaskConfig(""));
        TaskConfig taskConfig = new TaskConfig("");
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(true);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO, LoaderType.BUILTIN));
        taskConfig.setLoaderConfig(customLoaderConfig);
        final DefaultXResourceLoader defaultXResourceLoader2 = new DefaultXResourceLoader(taskConfig);
        List<Behavior> listCreate = new XElementBehavior().create();
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.0qs9
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoSizeImage();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxFlattenUI createFlattenUI(LynxContext lynxContext) {
                return new FlattenUIImage(lynxContext);
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIImage(lynxContext);
            }
        }, new Behavior() { // from class: X.0aXv
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxHeliumCanvas(lynxContext);
            }
        }, new Behavior() { // from class: X.0qZ7
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UICanvas(lynxContext);
            }
        }, new Behavior() { // from class: X.0qrv
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new UIFilterImage(lynxContext);
            }
        }, new Behavior() { // from class: X.0qs2
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new FrescoInlineImageShadowNode();
            }
        }, new Behavior() { // from class: X.0qG7
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxImpressionView(context);
            }
        }, new Behavior() { // from class: X.0qGd
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxVideoManager(lynxContext);
            }
        }, new Behavior() { // from class: X.0qGe
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext lynxContext) {
                return new LynxVideoManagerLite(lynxContext);
            }
        }, new Behavior() { // from class: X.0qYk
            {
                super("x-lottie");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxLottieView lynxLottieView = new LynxLottieView(context);
                lynxLottieView.setResourceLoader(defaultXResourceLoader2);
                return lynxLottieView;
            }
        }, new Behavior() { // from class: X.0qGI
            {
                super("lottie-view");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxBytedLottieView lynxBytedLottieView = new LynxBytedLottieView(context, "");
                lynxBytedLottieView.setResourceLoader(defaultXResourceLoader);
                return lynxBytedLottieView;
            }
        }, new Behavior() { // from class: X.0qHv
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperView(context);
            }
        }, new Behavior() { // from class: X.1Bo7
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxWebView lynxWebView = new LynxWebView(context);
                C2220101Bo5 c2220101Bo5 = new C2220101Bo5();
                c2220101Bo5.LIZIZ.put("default", new C2218111Bks(context));
                lynxWebView.setProvider(c2220101Bo5);
                return lynxWebView;
            }
        }, new Behavior() { // from class: X.0qGh
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxAlphaVideo(context, "");
            }
        }, new Behavior() { // from class: X.0qZW
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(final LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPickerView(context, new LocalizeAdapter() { // from class: X.0X1y
                    @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                    public final Map<String, String> localize() {
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("confirm", context.getResources().getString(R.string.__res_0x7f111e60)), TuplesKt.to("cancel", context.getResources().getString(R.string.__res_0x7f110cca)));
                    }
                });
            }
        }, new Behavior() { // from class: X.0qZX
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(final LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPickerView(context, new LocalizeAdapter() { // from class: X.0X1z
                    @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                    public final Map<String, String> localize() {
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("confirm", context.getResources().getString(R.string.__res_0x7f111e60)), TuplesKt.to("cancel", context.getResources().getString(R.string.__res_0x7f110cca)));
                    }
                });
            }
        }, new Behavior() { // from class: m.l.lynx.svs.svsimpl.initialize.LynxBehaviorProvider$getBehaviors$overrideBehaviors$16
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoHeightInputShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxTextAreaView lynxTextAreaView = new LynxTextAreaView(context);
                lynxTextAreaView.setAdapterProvider(AFLambdaS389S0000000_31.get$arr$(109));
                return lynxTextAreaView;
            }
        }, new Behavior() { // from class: m.l.lynx.svs.svsimpl.initialize.LynxBehaviorProvider$getBehaviors$overrideBehaviors$17
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new AutoHeightInputShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxTextAreaView lynxTextAreaView = new LynxTextAreaView(context);
                lynxTextAreaView.setAdapterProvider(AFLambdaS389S0000000_31.get$arr$(110));
                return lynxTextAreaView;
            }
        }, new Behavior() { // from class: m.l.lynx.svs.svsimpl.initialize.LynxBehaviorProvider$getBehaviors$overrideBehaviors$18
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                LynxTextShadowNode lynxTextShadowNode = new LynxTextShadowNode();
                lynxTextShadowNode.setAdapterProvider(AFLambdaS389S0000000_31.get$arr$(111));
                return lynxTextShadowNode;
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxTextUI(context);
            }
        }, new Behavior() { // from class: X.0qZR
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPickerViewColumn(context, new LocalizeAdapter() { // from class: X.0lio
                    @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                    public final Map<String, String> localize() {
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("confirm", "确认"), TuplesKt.to("cancel", "取消"), TuplesKt.to("wheel_text_bound_text", "星期"));
                    }
                });
            }
        }, new Behavior() { // from class: X.0qZT
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPickerViewColumn(context, new LocalizeAdapter() { // from class: X.0lip
                    @Override // com.bytedance.ies.xelement.localize.LocalizeAdapter
                    public final Map<String, String> localize() {
                        return MapsKt__MapsKt.mapOf(TuplesKt.to("confirm", "确认"), TuplesKt.to("cancel", "取消"), TuplesKt.to("wheel_text_bound_text", "星期"));
                    }
                });
            }
        }, new Behavior() { // from class: X.0qYl
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxPickView(context);
            }
        }, new Behavior() { // from class: X.0qYm
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxBlockTouchView(context);
            }
        }, new Behavior() { // from class: X.0qEB
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UISvg(context);
            }
        }, new Behavior() { // from class: X.1Grb
            {
                super("x-audio");
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxAudio lynxAudio = new LynxAudio(context);
                DefaultXResourceLoader defaultXResourceLoader3 = defaultXResourceLoader2;
                DefaultLynxAudioPlayerConfig defaultLynxAudioPlayerConfig = new DefaultLynxAudioPlayerConfig();
                defaultLynxAudioPlayerConfig.setActivityMonitor(new ActivityMonitorImpl());
                defaultLynxAudioPlayerConfig.setCoverLoader(new C11H9() { // from class: X.0L4t
                    public DataSource<CloseableReference<CloseableImage>> LIZ;
                    public final int LIZIZ = Math.min(DeviceUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) / 3, 300);

                    @Override // X.C11H9
                    public final void cancel() {
                        DataSource<CloseableReference<CloseableImage>> dataSource = this.LIZ;
                        if (dataSource != null) {
                            dataSource.close();
                        }
                        this.LIZ = null;
                    }

                    @Override // X.C11H9
                    public final void LIZ(String url, final Function1<? super Bitmap, Unit> result) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(result, "result");
                        DataSource<CloseableReference<CloseableImage>> dataSource = this.LIZ;
                        if (dataSource != null) {
                            dataSource.close();
                        }
                        ImagePipeline imagePipeline = Fresco.getImagePipeline();
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
                        int i = this.LIZIZ;
                        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i, i));
                        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = imagePipeline.fetchDecodedImage(imageRequestBuilderNewBuilderWithSource.build(), null);
                        dataSourceFetchDecodedImage.subscribe(new BaseBitmapDataSubscriber() { // from class: X.06zE
                            @Override // com.facebook.datasource.BaseDataSubscriber
                            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                                result.invoke(null);
                            }

                            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                            public final void onNewResultImpl(Bitmap bitmap) {
                                result.invoke(bitmap);
                            }
                        }, CallerThreadExecutor.getInstance());
                        this.LIZ = dataSourceFetchDecodedImage;
                    }
                });
                defaultLynxAudioPlayerConfig.setNotificationSmallIconResId(R.drawable.icon);
                defaultLynxAudioPlayerConfig.addPlugin("MUSIC_METRICS", LynxMusicMetricsPlugin.d);
                Context context2 = context.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                defaultLynxAudioPlayerConfig.setTransformer(new ResourceLoaderPlayableTransformer(context2, defaultXResourceLoader3));
                lynxAudio.setPlayerConfig(defaultLynxAudioPlayerConfig);
                return lynxAudio;
            }
        }, new Behavior() { // from class: X.0qEO
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIView(context);
            }
        }, new Behavior() { // from class: X.0aZ6
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
                if (iLiveOuterServiceLLLLLLIL != null) {
                    iLiveOuterServiceLLLLLLIL.LJJIJLIJ();
                    C819710Vyw.LIZ.LIZ();
                }
                return new LynxLiveView(context);
            }
        }, new Behavior() { // from class: X.0qYy
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxMapView(context);
            }
        }, new Behavior() { // from class: X.0qGE
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperView(context);
            }
        }, new Behavior() { // from class: X.0qG0
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxSwiperItemView(context);
            }
        }, new Behavior() { // from class: X.0qE8
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxScrollView(context);
            }
        }, new Behavior() { // from class: X.0qGA
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxBounceView(context);
            }
        }, new Behavior() { // from class: X.0qEE
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxOverlayViewProxy(context);
            }
        }, new Behavior() { // from class: X.1EhN
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineTextShadowNode();
            }
        }, new Behavior() { // from class: X.0qZl
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineImageShadowNode();
            }
        }, new Behavior() { // from class: X.1EhM
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new LynxInlineTruncationShadowNode();
            }
        }, new Behavior() { // from class: X.0qIe
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxInputView(context);
            }
        }, new Behavior() { // from class: X.0qYv
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new LynxVideoEngineUI(context);
            }
        }, new Behavior() { // from class: X.1Ei4
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new MarkdownShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                Markdown.ensureInitialized();
                return new MarkdownUI(context);
            }
        }, SvgLoader.svgBehavior());
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommonBehaviorService.class, false);
        if (serviceFromMap != null) {
            iCommonBehaviorServiceLIZ = (ICommonBehaviorService) serviceFromMap;
        } else {
            iCommonBehaviorServiceLIZ = CommonLynxBehaviorService.LIZ();
        }
        List<?> behaviorList = iCommonBehaviorServiceLIZ.getBehaviorList();
        if (behaviorList != null) {
            for (Object obj2 : behaviorList) {
                if (obj2 instanceof Behavior) {
                    listCreate.add(obj2);
                }
            }
        }
        if (((Boolean) XVideoProOptimize.LIZ.getValue()).booleanValue()) {
            listCreate.add(new Behavior() { // from class: X.0qGT
                @Override // com.lynx.tasm.behavior.Behavior
                public final LynxUI<?> createUI(LynxContext context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    LynxVideoUI lynxVideoUI = new LynxVideoUI(context);
                    lynxVideoUI.setResourceLoader(new IXSyncResourceLoader<XResourceLoadInfo>() { // from class: X.0q3U
                        @Override // com.bytedance.ies.xelement.api.IXSyncResourceLoader
                        public final XResourceLoadInfo loadResource(String resUrl) throws Throwable {
                            String filePath;
                            Intrinsics.checkNotNullParameter(resUrl, "resUrl");
                            Uri uri = Uri.parse(resUrl);
                            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                            XResourceLoadInfo xResourceLoadInfo = new XResourceLoadInfo(uri, null, null, null);
                            Response responseLoadSync$default = ForestLoader.loadSync$default(ForestLoader.INSTANCE, null, resUrl, null, Scene.LYNX_VIDEO, "", null, AFLambdaS389S0000000_31.get$arr$(107), 37, null);
                            if (responseLoadSync$default != null && (filePath = responseLoadSync$default.getFilePath()) != null && filePath.length() != 0) {
                                xResourceLoadInfo.setResourcePath(filePath);
                            }
                            return xResourceLoadInfo;
                        }
                    });
                    lynxVideoUI.setEngineFactory(new IVideoEngineFactory() { // from class: X.15WR
                        @Override // com.ss.android.videoshop.api.IVideoEngineFactory
                        public final TTVideoEngine newVideoEngine(Context context2, int i, PlayEntity playEntity, IVideoContext iVideoContext) {
                            TTVideoEngine tTVideoEngine = new TTVideoEngine(context2, i);
                            tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
                            tTVideoEngine.setIntOption(21, 1);
                            return tTVideoEngine;
                        }
                    });
                    lynxVideoUI.setUrlConstructor(new SimplePlayUrlConstructor());
                    return lynxVideoUI;
                }
            });
        }
        C19PI c19piLJIIIIZZ = CommercializeGlueService.LJJIFFI().LJIIIIZZ();
        if (c19piLJIIIIZZ != null) {
            C1559240qZL.LIZ.getClass();
            listCreate.add(C1559240qZL.LIZ(c19piLJIIIIZZ));
        }
        Object serviceFromMap2 = MonsterSingleTon.getServiceFromMap(IAdInnovationService.class, false);
        if (serviceFromMap2 != null) {
            iAdInnovationServiceLIZIZ = (IAdInnovationService) serviceFromMap2;
        } else {
            iAdInnovationServiceLIZIZ = AdInnovationServiceImpl.LIZIZ();
        }
        C1559140qZB c1559140qZBLIZ = iAdInnovationServiceLIZIZ.LIZ();
        if (c1559140qZBLIZ != null) {
            listCreate.add(c1559140qZBLIZ);
        }
        listCreate.addAll(listMutableListOf);
        try {
            ICJApiService iCJApiServiceLJIIJ = CJApiServiceImpl.LJIIJ();
            if (iCJApiServiceLJIIJ == null || (c1532430ps6LJFF = iCJApiServiceLJIIJ.LJFF()) == null || (listEmptyList = c1532430ps6LJFF.LIZJ(contextProviderFactory)) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            listCreate.addAll(listEmptyList);
        } catch (Exception unused) {
        }
        try {
            listCreate.addAll(ISearchService.Companion.LIZ(ISearchService.LIZ).LLFF().getBehaviors(contextProviderFactory));
        } catch (Exception unused2) {
        }
        try {
            listCreate.addAll(IRelatedVideoService.Companion.get().LIZIZ());
        } catch (Exception unused3) {
        }
        try {
            listCreate.addAll(LVTServiceImpl.LJJI().LIZIZ());
        } catch (Exception unused4) {
        }
        try {
            Object serviceFromMap3 = MonsterSingleTon.getServiceFromMap(IMarketingXProviderService.class, false);
            if (serviceFromMap3 != null) {
                iMarketingXProviderServiceLIZ = (IMarketingXProviderService) serviceFromMap3;
            } else {
                iMarketingXProviderServiceLIZ = MarketingXProviderService.LIZ();
            }
            if (iMarketingXProviderServiceLIZ != null && (behaviors3 = iMarketingXProviderServiceLIZ.getBehaviors()) != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(behaviors3, 10));
                for (Object obj3 : behaviors3) {
                    if (obj3 instanceof Behavior) {
                        behavior5 = (Behavior) obj3;
                    } else {
                        behavior5 = null;
                    }
                    arrayList.add(behavior5);
                }
                boolValueOf2 = Boolean.valueOf(listCreate.addAll(arrayList));
            } else {
                boolValueOf2 = null;
            }
            Result.m1866constructorimpl(boolValueOf2);
        } catch (Throwable th) {
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        try {
            IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
            if (iPoiServiceLLJJJJLIIL != null && (listLJJLIIIIJ = iPoiServiceLLJJJJLIIL.LJJLIIIIJ(AFLambdaS389S0000000_31.get$arr$(108))) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJJLIIIIJ, 10));
                for (Object obj4 : listLJJLIIIIJ) {
                    if (obj4 instanceof Behavior) {
                        behavior4 = (Behavior) obj4;
                    } else {
                        behavior4 = null;
                    }
                    arrayList2.add(behavior4);
                }
                objCreateFailure = Boolean.valueOf(listCreate.addAll(arrayList2));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add poi-element failed! reason:");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            CrashlyticsWrapper.log(6, "LynxBehaviorProvider", StringBuilderCache.release(sb));
        }
        try {
            Set services = ServiceManager.get().getServices(IHunterLynxElementsService.class, true);
            if (services != null) {
                Iterator it = services.iterator();
                while (it.hasNext()) {
                    listCreate.addAll(((IHunterLynxElementsService) it.next()).LIZ());
                }
            }
        } catch (Exception unused5) {
        }
        try {
            List<Object> lynxBehaviors = C2401111IsM.LIZIZ.getLynxBehaviors();
            if (lynxBehaviors != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(lynxBehaviors, 10));
                for (Object obj5 : lynxBehaviors) {
                    if (obj5 instanceof Behavior) {
                        behavior3 = (Behavior) obj5;
                    } else {
                        behavior3 = null;
                    }
                    arrayList3.add(behavior3);
                }
                objCreateFailure2 = Boolean.valueOf(listCreate.addAll(arrayList3));
            } else {
                objCreateFailure2 = null;
            }
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th3) {
            objCreateFailure2 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("add nearby element failed! reason:");
            sb2.append(thM1869exceptionOrNullimpl2.getMessage());
            CrashlyticsWrapper.log(6, "LynxBehaviorProvider", StringBuilderCache.release(sb2));
        }
        try {
            Object serviceFromMap4 = MonsterSingleTon.getServiceFromMap(ILotusLynxProvider.class, false);
            if (serviceFromMap4 != null) {
                iLotusLynxProviderLIZ = (ILotusLynxProvider) serviceFromMap4;
            } else {
                iLotusLynxProviderLIZ = LotusLynxProvider.LIZ();
            }
            if (iLotusLynxProviderLIZ == null || (behaviors2 = iLotusLynxProviderLIZ.getBehaviors()) == null) {
                objCreateFailure3 = null;
            } else {
                objCreateFailure3 = Boolean.valueOf(listCreate.addAll(behaviors2));
            }
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th4) {
            objCreateFailure3 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
        if (thM1869exceptionOrNullimpl3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("add lotus element failed! reason: ");
            sb3.append(thM1869exceptionOrNullimpl3.getMessage());
            CrashlyticsWrapper.log(6, "LynxBehaviorProvider", StringBuilderCache.release(sb3));
        }
        try {
            Object serviceFromMap5 = MonsterSingleTon.getServiceFromMap(INovelContainerGlobalConfig.class, false);
            if (serviceFromMap5 != null) {
                iNovelContainerGlobalConfigLIZIZ = (INovelContainerGlobalConfig) serviceFromMap5;
            } else {
                iNovelContainerGlobalConfigLIZIZ = NovelContainerGlobalConfig.LIZIZ();
            }
            if (iNovelContainerGlobalConfigLIZIZ != null && (behaviors = iNovelContainerGlobalConfigLIZIZ.getBehaviors()) != null) {
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(behaviors, 10));
                for (Object obj6 : behaviors) {
                    if (obj6 instanceof Behavior) {
                        behavior2 = (Behavior) obj6;
                    } else {
                        behavior2 = null;
                    }
                    arrayList4.add(behavior2);
                }
                objCreateFailure4 = Boolean.valueOf(listCreate.addAll(arrayList4));
            } else {
                objCreateFailure4 = null;
            }
            Result.m1866constructorimpl(objCreateFailure4);
        } catch (Throwable th5) {
            objCreateFailure4 = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure4);
        }
        Throwable thM1869exceptionOrNullimpl4 = Result.m1869exceptionOrNullimpl(objCreateFailure4);
        if (thM1869exceptionOrNullimpl4 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("add novel element failed! reason: ");
            sb4.append(thM1869exceptionOrNullimpl4.getMessage());
            CrashlyticsWrapper.log(6, "LynxBehaviorProvider", StringBuilderCache.release(sb4));
        }
        try {
            Object serviceFromMap6 = MonsterSingleTon.getServiceFromMap(IECAIGuideService.class, false);
            if (serviceFromMap6 != null) {
                eCAIGuideService = (IECAIGuideService) serviceFromMap6;
            } else {
                eCAIGuideService = new ECAIGuideService();
            }
            List<Object> behaviors4 = eCAIGuideService.getBehaviors();
            if (behaviors4 != null) {
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(behaviors4, 10));
                for (Object obj7 : behaviors4) {
                    if (obj7 instanceof Behavior) {
                        behavior = (Behavior) obj7;
                    } else {
                        behavior = null;
                    }
                    arrayList5.add(behavior);
                }
                boolValueOf = Boolean.valueOf(listCreate.addAll(arrayList5));
            } else {
                boolValueOf = null;
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th6) {
            Result.m1866constructorimpl(ResultKt.createFailure(th6));
        }
        try {
            final ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                listCreate.add(new Behavior() { // from class: X.0aXs
                    {
                        super("x-entertainment-tag");
                    }

                    @Override // com.lynx.tasm.behavior.Behavior
                    public final LynxUI<?> createUI(LynxContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        return iLiveOuterServiceLLLLLLIL.LLJLLIL().provideTagLynxView(context);
                    }
                });
                List<Behavior> listProvideLynxLiveBehaviors = iLiveOuterServiceLLLLLLIL.provideLynxLiveBehaviors();
                iLiveOuterService = iLiveOuterServiceLLLLLLIL;
                if (listProvideLynxLiveBehaviors != null) {
                    listCreate.addAll(listProvideLynxLiveBehaviors);
                    iLiveOuterService = iLiveOuterServiceLLLLLLIL;
                }
            } else {
                iLiveOuterService = null;
            }
            Result.m1866constructorimpl(iLiveOuterService);
            obj = iLiveOuterService;
        } catch (Throwable th7) {
            Object objCreateFailure7 = ResultKt.createFailure(th7);
            Result.m1866constructorimpl(objCreateFailure7);
            obj = objCreateFailure7;
        }
        Throwable thM1869exceptionOrNullimpl5 = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl5 != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("add live element failed! reason: ");
            sb5.append(thM1869exceptionOrNullimpl5.getMessage());
            CrashlyticsWrapper.log(6, "LynxBehaviorProvider", StringBuilderCache.release(sb5));
        }
        try {
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            if (commentServiceLLLL != null && (listLIZIZ = commentServiceLLLL.LIZIZ()) != null) {
                objCreateFailure5 = Boolean.valueOf(listCreate.addAll(listLIZIZ));
            } else {
                objCreateFailure5 = null;
            }
            Result.m1866constructorimpl(objCreateFailure5);
        } catch (Throwable th8) {
            objCreateFailure5 = ResultKt.createFailure(th8);
            Result.m1866constructorimpl(objCreateFailure5);
        }
        Throwable thM1869exceptionOrNullimpl6 = Result.m1869exceptionOrNullimpl(objCreateFailure5);
        if (thM1869exceptionOrNullimpl6 != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("add comment element failed! reason: ");
            sb6.append(thM1869exceptionOrNullimpl6.getMessage());
            CrashlyticsWrapper.log(6, "LynxBehaviorProvider", StringBuilderCache.release(sb6));
        }
        try {
            List<Behavior> lynxBehaviors2 = MiniGameServiceProxy.inst().getService().getLynxBehaviors();
            if (lynxBehaviors2 != null) {
                objCreateFailure6 = Boolean.valueOf(listCreate.addAll(lynxBehaviors2));
            }
            Result.m1866constructorimpl(objCreateFailure6);
        } catch (Throwable th9) {
            objCreateFailure6 = ResultKt.createFailure(th9);
            Result.m1866constructorimpl(objCreateFailure6);
        }
        Throwable thM1869exceptionOrNullimpl7 = Result.m1869exceptionOrNullimpl(objCreateFailure6);
        if (thM1869exceptionOrNullimpl7 != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("add minigame element failed! reason: ");
            sb7.append(thM1869exceptionOrNullimpl7.getMessage());
            CrashlyticsWrapper.log(6, "LynxBehaviorProvider", StringBuilderCache.release(sb7));
        }
        listCreate.addAll(LIZIZ);
        Intrinsics.checkNotNull(listCreate);
        return listCreate;
    }
}
