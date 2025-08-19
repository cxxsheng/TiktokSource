package kotlin.jvm.internal;

import X.AbstractC1522570pcC;
import X.AbstractC1523690pe0;
import X.C1510510pIk;
import X.C1511100pJh;
import X.C1527140pjZ;
import X.C1530300pof;
import X.C1531650pqq;
import X.C1563960qgx;
import X.C1563980qgz;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.CDNFetcher;
import com.bytedance.forest.model.Request;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.android.rifle.container.RifleContainerActivity;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.strategy.provider.client.JSBCallStrategyProvider;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfig;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequest;
import com.bytedance.ies.bullet.prefetchv2.PrefetchRequestConfig;
import com.bytedance.ies.bullet.prefetchv2.PrefetchTask;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.prefetchv2.SchemaModel;
import com.bytedance.ies.bullet.service.base.PreloadImageConfig;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.LoaderType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.ies.bullet.service.preload.PreLoadService;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.live.lynx.LiveLocalLifeFullScreenLynxDialog;
import com.bytedance.locallife.live.lynx.syncjsb.OpenAndCloseLiveLifePopupMethod;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.bitmaps.PlatformBitmapFactory;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.BasePostprocessor;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.facebook.imageutils.BitmapUtil;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS150S0400000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0400000_31(PrefetchRequestConfig prefetchRequestConfig, PrefetchRequest prefetchRequest, SchemaModel schemaModel, PrefetchConfig prefetchConfig, int i) {
        super(0);
        this.$t = i;
        this.l0 = prefetchRequestConfig;
        this.l2 = prefetchRequest;
        this.l3 = schemaModel;
        this.l1 = prefetchConfig;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS150S0400000_31 aLambdaS150S0400000_31) {
        RifleContainerView rifleContainerView = (RifleContainerView) aLambdaS150S0400000_31.l3;
        Uri uri = (Uri) aLambdaS150S0400000_31.l2;
        RifleLoaderBuilder rifleLoaderBuilder = (RifleLoaderBuilder) aLambdaS150S0400000_31.l1;
        rifleContainerView.loadUri(uri, rifleLoaderBuilder.LIZ, (ContextProviderFactory) aLambdaS150S0400000_31.l0, rifleLoaderBuilder.LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS150S0400000_31 aLambdaS150S0400000_31) {
        IBulletLifeCycle iBulletLifeCycle = (IBulletLifeCycle) aLambdaS150S0400000_31.l0;
        Uri uri = (Uri) aLambdaS150S0400000_31.l2;
        Intrinsics.checkNotNullExpressionValue(uri, "uri");
        iBulletLifeCycle.onLoadModelSuccess(uri, (LynxKitView) aLambdaS150S0400000_31.l3, (SchemaModelUnion) aLambdaS150S0400000_31.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS150S0400000_31 aLambdaS150S0400000_31) {
        ((CDNFetcher) aLambdaS150S0400000_31.l3).getContext$forest_release().LIZIZ(null, new String[]{"cdn_switch_thread_finish"});
        ((CDNFetcher) aLambdaS150S0400000_31.l3).doFetch((Request) aLambdaS150S0400000_31.l1, (Response) aLambdaS150S0400000_31.l2, new ALambdaS915S0100000_31(aLambdaS150S0400000_31, 60));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS150S0400000_31 aLambdaS150S0400000_31) {
        BulletContainerView bulletContainerView = ((RifleContainerActivity) aLambdaS150S0400000_31.l3).getBulletContainerView();
        if (bulletContainerView != null) {
            bulletContainerView.loadUri((Uri) aLambdaS150S0400000_31.l2, (Bundle) aLambdaS150S0400000_31.l0, ((RifleContainerActivity) aLambdaS150S0400000_31.l3).getBulletContext(), (ContextProviderFactory) aLambdaS150S0400000_31.l1, (RifleContainerActivity) aLambdaS150S0400000_31.l3);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS150S0400000_31 aLambdaS150S0400000_31) {
        HashMap mapLIZJ = C1511100pJh.LIZJ("payload", (HashMap) aLambdaS150S0400000_31.l1);
        if (mapLIZJ != null) {
            ((LiveLocalLifeFullScreenLynxDialog) ((OpenAndCloseLiveLifePopupMethod) aLambdaS150S0400000_31.l3).LJ.getValue()).setDialogData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("payload", mapLIZJ)));
        }
        ((LiveLocalLifeFullScreenLynxDialog) ((OpenAndCloseLiveLifePopupMethod) aLambdaS150S0400000_31.l3).LJ.getValue()).setUri((String) ((Ref.ObjectRef) aLambdaS150S0400000_31.l2).element);
        DialogFragment dialogFragment = (DialogFragment) ((OpenAndCloseLiveLifePopupMethod) aLambdaS150S0400000_31.l3).LJ.getValue();
        FragmentManager supportFragmentManager = ((FragmentActivity) aLambdaS150S0400000_31.l0).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "currentActivity.supportFragmentManager");
        dialogFragment.show(supportFragmentManager, "live_local_life_lynx_dialog");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS150S0400000_31 aLambdaS150S0400000_31) {
        HashMap mapLIZJ = C1510510pIk.LIZJ("payload", (HashMap) aLambdaS150S0400000_31.l1);
        if (mapLIZJ != null) {
            ((com.ss.android.ugc.aweme.live.lynx.LiveLocalLifeFullScreenLynxDialog) ((com.ss.android.ugc.aweme.live.lynx.syncjsb.OpenAndCloseLiveLifePopupMethod) aLambdaS150S0400000_31.l3).LJ.getValue()).setDialogData(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("payload", mapLIZJ)));
        }
        ((com.ss.android.ugc.aweme.live.lynx.LiveLocalLifeFullScreenLynxDialog) ((com.ss.android.ugc.aweme.live.lynx.syncjsb.OpenAndCloseLiveLifePopupMethod) aLambdaS150S0400000_31.l3).LJ.getValue()).setUri((String) ((Ref.ObjectRef) aLambdaS150S0400000_31.l2).element);
        DialogFragment dialogFragment = (DialogFragment) ((com.ss.android.ugc.aweme.live.lynx.syncjsb.OpenAndCloseLiveLifePopupMethod) aLambdaS150S0400000_31.l3).LJ.getValue();
        FragmentManager supportFragmentManager = ((FragmentActivity) aLambdaS150S0400000_31.l0).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        dialogFragment.show(supportFragmentManager, "live_local_life_lynx_dialog");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS150S0400000_31 r6) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS150S0400000_31.invoke$3(kotlin.jvm.internal.ALambdaS150S0400000_31):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS150S0400000_31 aLambdaS150S0400000_31) {
        C1563960qgx prefetchCache$anniex_release;
        if (((PrefetchRequestConfig) aLambdaS150S0400000_31.l0).LJIIJJI && (prefetchCache$anniex_release = PrefetchV2.INSTANCE.getPrefetchCache$anniex_release()) != null) {
            prefetchCache$anniex_release.LIZ((PrefetchRequest) aLambdaS150S0400000_31.l2);
        }
        PrefetchTask prefetchTask = new PrefetchTask((PrefetchRequestConfig) aLambdaS150S0400000_31.l0, (PrefetchRequest) aLambdaS150S0400000_31.l2, (SchemaModel) aLambdaS150S0400000_31.l3, (PrefetchConfig) aLambdaS150S0400000_31.l1);
        PrefetchRequest prefetchRequest = (PrefetchRequest) aLambdaS150S0400000_31.l2;
        if (prefetchRequest.LJIIIZ) {
            C1563980qgz.LIZIZ(prefetchRequest);
            C1563960qgx prefetchCache$anniex_release2 = PrefetchV2.INSTANCE.getPrefetchCache$anniex_release();
            if (prefetchCache$anniex_release2 != null) {
                prefetchCache$anniex_release2.LIZ((PrefetchRequest) aLambdaS150S0400000_31.l2);
            }
        }
        synchronized (C1563980qgz.LIZIZ) {
            PrefetchRequest prefetchRequest2 = prefetchTask.LIZJ;
            ConcurrentHashMap<String, PrefetchTask> concurrentHashMap = C1563980qgz.LIZ;
            if (concurrentHashMap.containsKey(prefetchRequest2.LJIIJJI)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已有进行中的prefetch task，跳过, url: ");
                sb.append(prefetchRequest2.LJIIJJI);
                C1530300pof.LIZ(StringBuilderCache.release(sb));
            } else {
                concurrentHashMap.put(prefetchRequest2.LJIIJJI, prefetchTask);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("开始prefetch请求，");
                sb2.append(prefetchTask.LIZJ.LJIIJJI);
                C1530300pof.LIZ(StringBuilderCache.release(sb2));
                prefetchTask.LIZLLL();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v36, types: [T, android.net.Uri] */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS150S0400000_31 aLambdaS150S0400000_31) throws JSONException {
        int i;
        T t2;
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with(((PreLoadService) aLambdaS150S0400000_31.l3).getBid(), "default_bid");
        String url = ((PreloadImageConfig) aLambdaS150S0400000_31.l0).getUrl();
        TaskConfig taskConfig = new TaskConfig("");
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setLoaderSequence(CollectionsKt__CollectionsKt.mutableListOf(LoaderType.GECKO));
        taskConfig.setLoaderConfig(customLoaderConfig);
        taskConfig.setResTag("sub_resource");
        ResourceInfo resourceInfoLoadSync = resourceLoaderServiceWith.loadSync(url, taskConfig);
        if (resourceInfoLoadSync != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS150S0400000_31.l2;
            String filePath = resourceInfoLoadSync.getFilePath();
            if (filePath == null) {
                filePath = "";
            }
            if (new File(filePath).exists()) {
                ResourceType type = resourceInfoLoadSync.getType();
                if (type == null) {
                    i = -1;
                } else {
                    i = C1527140pjZ.LIZ[type.ordinal()];
                }
                if (i == 1) {
                    String string = new Uri.Builder().scheme("asset").authority("").path(resourceInfoLoadSync.getFilePath()).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "{\n                      …                        }");
                    t2 = string;
                } else {
                    String string2 = new Uri.Builder().scheme("file").authority("").path(resourceInfoLoadSync.getFilePath()).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "{\n                      …                        }");
                    t2 = string2;
                }
                objectRef.element = t2;
            }
        }
        if (((CharSequence) ((Ref.ObjectRef) aLambdaS150S0400000_31.l2).element).length() > 0) {
            ((Ref.ObjectRef) aLambdaS150S0400000_31.l1).element = Uri.parse((String) ((Ref.ObjectRef) aLambdaS150S0400000_31.l2).element);
        }
        T imageUri = ((Ref.ObjectRef) aLambdaS150S0400000_31.l1).element;
        Intrinsics.checkNotNullExpressionValue(imageUri, "imageUri");
        Uri uri = (Uri) imageUri;
        PreLoadService preLoadService = (PreLoadService) aLambdaS150S0400000_31.l3;
        T imageUri2 = ((Ref.ObjectRef) aLambdaS150S0400000_31.l1).element;
        Intrinsics.checkNotNullExpressionValue(imageUri2, "imageUri");
        boolean zRequireLowQuality = preLoadService.requireLowQuality((Uri) imageUri2);
        Intrinsics.checkNotNullParameter(uri, "uri");
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
        imageRequestBuilderNewBuilderWithSource.disableMemoryCache();
        if (zRequireLowQuality) {
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(new BasePostprocessor() { // from class: X.0wDk
                @Override // com.facebook.imagepipeline.request.BasePostprocessor, com.facebook.imagepipeline.request.Postprocessor
                public final CloseableReference<Bitmap> process(Bitmap sourceBitmap, PlatformBitmapFactory bitmapFactory) {
                    CloseableReference<Bitmap> closeableReferenceCreateBitmapInternal;
                    Intrinsics.checkNotNullParameter(sourceBitmap, "sourceBitmap");
                    Intrinsics.checkNotNullParameter(bitmapFactory, "bitmapFactory");
                    try {
                        closeableReferenceCreateBitmapInternal = bitmapFactory.createBitmapInternal(sourceBitmap.getWidth(), sourceBitmap.getHeight(), Bitmap.Config.RGB_565);
                        try {
                            new Canvas(closeableReferenceCreateBitmapInternal.get()).drawBitmap(sourceBitmap, 0.0f, 0.0f, (Paint) null);
                            return CloseableReference.cloneOrNull(closeableReferenceCreateBitmapInternal);
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.pre1.PreloadMemoryCache$Companion$makeDefaultRequest$1$1", "pr", "java/lang/Throwable", ProfileManager.VERSION);
                                CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                                return super.process(sourceBitmap, bitmapFactory);
                            } finally {
                                CloseableReference.closeSafely(closeableReferenceCreateBitmapInternal);
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        closeableReferenceCreateBitmapInternal = null;
                    }
                }
            });
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "newBuilderWithSource(uri…  }\n            }.build()");
        final PreLoadService preLoadService2 = (PreLoadService) aLambdaS150S0400000_31.l3;
        final PreloadImageConfig preloadImageConfig = (PreloadImageConfig) aLambdaS150S0400000_31.l0;
        final Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS150S0400000_31.l1;
        C1531650pqq c1531650pqq = preLoadService2.mCache;
        if (c1531650pqq != null && c1531650pqq.LIZ(preloadImageConfig.getUrl()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("image is cached, will not preload, src = ");
            sb.append(preloadImageConfig.getUrl());
            preLoadService2.printInfo(StringBuilderCache.release(sb));
        } else {
            Fresco.getImagePipeline().getDataSourceSupplier(imageRequestBuild, null, ImageRequest.RequestLevel.FULL_FETCH).get().subscribe(new BaseBitmapDataSubscriber() { // from class: X.0pqs
                @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
                public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    PreLoadService preLoadService3 = preLoadService2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preload canceled, src = ");
                    sb2.append(preloadImageConfig.getUrl());
                    sb2.append(", redirectTo: ");
                    sb2.append(objectRef2.element);
                    preLoadService3.printError(StringBuilderCache.release(sb2));
                }

                @Override // com.facebook.datasource.BaseDataSubscriber
                public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                    PreLoadService preLoadService3 = preLoadService2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("preload failed, src = ");
                    sb2.append(preloadImageConfig.getUrl());
                    sb2.append(", redirectTo: ");
                    sb2.append(objectRef2.element);
                    preLoadService3.printError(StringBuilderCache.release(sb2));
                }

                @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
                public final void onNewResultImpl(Bitmap bitmap) {
                    C1531650pqq c1531650pqq2;
                    if (bitmap != null) {
                        PreloadImageConfig preloadImageConfig2 = preloadImageConfig;
                        PreLoadService preLoadService3 = preLoadService2;
                        Ref.ObjectRef<Uri> objectRef3 = objectRef2;
                        if (preloadImageConfig2.getEnableMemory() && (c1531650pqq2 = preLoadService3.mCache) != null) {
                            String string3 = objectRef3.element.toString();
                            Intrinsics.checkNotNullExpressionValue(string3, "imageUri.toString()");
                            C1531660pqr c1531660pqr = new C1531660pqr(Fresco.getImagePipelineFactory().getPlatformBitmapFactory().createBitmap(bitmap), BitmapUtil.getSizeInBytes(bitmap));
                            C1531710pqw c1531710pqw = c1531650pqq2.LIZ;
                            if (c1531710pqw != null) {
                                c1531710pqw.put(string3, c1531660pqr);
                            }
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("preload success, enableMemoryCache: ");
                        sb2.append(preloadImageConfig2.getEnableMemory());
                        sb2.append("，src = ");
                        sb2.append(preloadImageConfig2.getUrl());
                        sb2.append(", redirectTo: ");
                        sb2.append(objectRef3.element);
                        preLoadService3.printInfo(StringBuilderCache.release(sb2));
                    }
                }
            }, new Executor() { // from class: X.0pqp
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS150S0400000_31(HashMap map, HashMap<String, Object> map2, com.ss.android.ugc.aweme.live.lynx.syncjsb.OpenAndCloseLiveLifePopupMethod openAndCloseLiveLifePopupMethod, Ref.ObjectRef<String> objectRef, FragmentActivity fragmentActivity) {
        super(0);
        this.$t = fragmentActivity;
        this.l1 = map;
        this.l3 = map2;
        this.l2 = openAndCloseLiveLifePopupMethod;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS150S0400000_31(HashMap map, HashMap<String, Object> map2, OpenAndCloseLiveLifePopupMethod openAndCloseLiveLifePopupMethod, Ref.ObjectRef<String> objectRef, FragmentActivity fragmentActivity) {
        super(0);
        this.$t = fragmentActivity;
        this.l1 = map;
        this.l3 = map2;
        this.l2 = openAndCloseLiveLifePopupMethod;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS150S0400000_31(PreLoadService preLoadService, PreLoadService preLoadService2, PreloadImageConfig preloadImageConfig, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<Uri> objectRef2) {
        super(0);
        this.$t = objectRef2;
        this.l3 = preLoadService;
        this.l0 = preLoadService2;
        this.l2 = preloadImageConfig;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0400000_31(CDNFetcher cDNFetcher, Request request, Response response, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l3 = cDNFetcher;
        this.l1 = request;
        this.l2 = response;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0400000_31(RifleContainerView rifleContainerView, Uri uri, RifleLoaderBuilder rifleLoaderBuilder, ContextProviderFactory contextProviderFactory, int i) {
        super(0);
        this.$t = i;
        this.l3 = rifleContainerView;
        this.l2 = uri;
        this.l1 = rifleLoaderBuilder;
        this.l0 = contextProviderFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS150S0400000_31(JSBCallStrategyProvider jSBCallStrategyProvider, JSBCallStrategyProvider jSBCallStrategyProvider2, AbstractC1522570pcC<?> abstractC1522570pcC, BaseAspectParams<?> baseAspectParams, AbstractC1523690pe0 abstractC1523690pe0) {
        super(0);
        this.$t = abstractC1523690pe0;
        this.l3 = jSBCallStrategyProvider;
        this.l2 = jSBCallStrategyProvider2;
        this.l0 = abstractC1522570pcC;
        this.l1 = baseAspectParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0400000_31(RifleContainerActivity rifleContainerActivity, Uri uri, Bundle bundle, ContextProviderFactory contextProviderFactory, int i) {
        super(0);
        this.$t = i;
        this.l3 = rifleContainerActivity;
        this.l2 = uri;
        this.l0 = bundle;
        this.l1 = contextProviderFactory;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS150S0400000_31(IBulletLifeCycle iBulletLifeCycle, Uri uri, LynxKitView lynxKitView, SchemaModelUnion schemaModelUnion, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBulletLifeCycle;
        this.l2 = uri;
        this.l3 = lynxKitView;
        this.l1 = schemaModelUnion;
    }
}
