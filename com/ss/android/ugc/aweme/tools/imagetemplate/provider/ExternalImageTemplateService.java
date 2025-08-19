package com.ss.android.ugc.aweme.tools.imagetemplate.provider;

import X.C0SD6;
import X.C0SD9;
import X.C0UBK;
import X.C0UC3;
import X.C544310LGg;
import com.GlobalProxyLancet;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.TextLayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.image.ImageAlbumUseTemplateAnchor;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteEditUseTemplate;
import com.ss.android.ugc.aweme.property.CreateImageAlbumNoteStyle;
import com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService;
import com.ss.android.ugc.aweme.services.imagetemplate.ResourceItem;
import com.ss.android.ugc.aweme.services.imagetemplate.TemplateDataItem;
import com.ss.android.ugc.aweme.services.imagetemplate.TemplateEditConfig;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS110S1000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.TimeoutKt;

/* loaded from: classes5.dex */
public final class ExternalImageTemplateService implements IExternalImageTemplateService {
    public final Lazy LIZ;
    public final C0SD9 LIZIZ;

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService", f = "ExternalImageTemplateService.kt", i = {0}, l = {181}, m = "preLoadTemplateResources", n = {"callback"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$preLoadTemplateResources$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2434021 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public C2434021(Continuation<? super C2434021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ExternalImageTemplateService.this.preLoadTemplateResources(null, 0L, null, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public final boolean enableImageTemplateAnchorInAllPlace() {
        return enableImageTemplateAnchor();
    }

    public final ResourceManager LIZIZ() {
        return (ResourceManager) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public final boolean enableImageTemplateAnchor() {
        if (enableImageTemplateV2() && ImageAlbumUseTemplateAnchor.getEnable()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public final boolean enableImageTemplateV2() {
        if (CreateImageAlbumNoteEditUseTemplate.LIZ() && CreateImageAlbumNoteStyle.LIZ()) {
            return true;
        }
        return false;
    }

    public ExternalImageTemplateService(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS110S1000000_12(enterFrom, 7));
        C0SD6 c0sd6 = new C0SD6();
        c0sd6.LJII = true;
        c0sd6.LJI = true;
        ResourceManager handler = LIZIZ();
        Intrinsics.checkNotNullParameter(handler, "handler");
        c0sd6.LJIIIZ = handler;
        this.LIZIZ = c0sd6.LIZ();
        DavinciAPI.LIZ.LJFF();
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$applyTemplateToImageWithOriginImagePath$1", f = "ExternalImageTemplateService.kt", i = {}, l = {141, 143}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$applyTemplateToImageWithOriginImagePath$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2434011 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IExternalImageTemplateService.TemplateTaskCallback $callback;
        public final /* synthetic */ long $start;
        public final /* synthetic */ TemplateDataItem $templateItem;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2434011(TemplateDataItem templateDataItem, long j, IExternalImageTemplateService.TemplateTaskCallback templateTaskCallback, Continuation<? super C2434011> continuation) {
            super(2, continuation);
            this.$templateItem = templateDataItem;
            this.$start = j;
            this.$callback = templateTaskCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExternalImageTemplateService.this.new C2434011(this.$templateItem, this.$start, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        ExternalImageTemplateService externalImageTemplateService = ExternalImageTemplateService.this;
                        String templateID = this.$templateItem.getTemplateID();
                        Intrinsics.checkNotNull(templateID);
                        final ExternalImageTemplateService externalImageTemplateService2 = ExternalImageTemplateService.this;
                        final long j = this.$start;
                        final IExternalImageTemplateService.TemplateTaskCallback templateTaskCallback = this.$callback;
                        externalImageTemplateService.LIZ(templateID, (C0UBK) obj, new C0UC3<Boolean>() { // from class: X.0L8E
                            @Override // X.C0UC3
                            public final void onComplete(Boolean bool) {
                                boolean zBooleanValue = bool.booleanValue();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(C2268221DjV.LIZ().LIZ().getFileProvider().LJII("img_tpl_res"));
                                sb.append(C542850LAq.LJII(".png"));
                                String strRelease = StringBuilderCache.release(sb);
                                if (zBooleanValue && externalImageTemplateService2.LIZIZ.LJJJIL(strRelease) == 0) {
                                    C544310LGg c544310LGg = C544310LGg.LIZJ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("applyTemplateToImageWithOriginImagePath success, cost = ");
                                    sb2.append(System.currentTimeMillis() - j);
                                    c544310LGg.LJIILIIL(StringBuilderCache.release(sb2));
                                    templateTaskCallback.onComplete(strRelease, true);
                                    return;
                                }
                                C544310LGg c544310LGg2 = C544310LGg.LIZJ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("applyTemplateToImageWithOriginImagePath failed, cost = ");
                                sb3.append(System.currentTimeMillis() - j);
                                c544310LGg2.LJIILIIL(StringBuilderCache.release(sb3));
                                templateTaskCallback.onComplete(null, false);
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                ExternalImageTemplateService externalImageTemplateService3 = ExternalImageTemplateService.this;
                TemplateDataItem templateDataItem = this.$templateItem;
                this.label = 1;
                obj = IExternalImageTemplateService.DefaultImpls.parallelLoadTemplateResources$default(externalImageTemplateService3, templateDataItem, 0L, this, 2, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
            String templateID2 = this.$templateItem.getTemplateID();
            Intrinsics.checkNotNull(templateID2);
            this.label = 2;
            imageTemplateUtils.getClass();
            obj = ImageTemplateUtils.LJII(templateID2, (String) obj, null, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            ExternalImageTemplateService externalImageTemplateService4 = ExternalImageTemplateService.this;
            String templateID3 = this.$templateItem.getTemplateID();
            Intrinsics.checkNotNull(templateID3);
            final ExternalImageTemplateService externalImageTemplateService22 = ExternalImageTemplateService.this;
            final long j2 = this.$start;
            final IExternalImageTemplateService.TemplateTaskCallback templateTaskCallback2 = this.$callback;
            externalImageTemplateService4.LIZ(templateID3, (C0UBK) obj, new C0UC3<Boolean>() { // from class: X.0L8E
                @Override // X.C0UC3
                public final void onComplete(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C2268221DjV.LIZ().LIZ().getFileProvider().LJII("img_tpl_res"));
                    sb.append(C542850LAq.LJII(".png"));
                    String strRelease = StringBuilderCache.release(sb);
                    if (zBooleanValue && externalImageTemplateService22.LIZIZ.LJJJIL(strRelease) == 0) {
                        C544310LGg c544310LGg = C544310LGg.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("applyTemplateToImageWithOriginImagePath success, cost = ");
                        sb2.append(System.currentTimeMillis() - j2);
                        c544310LGg.LJIILIIL(StringBuilderCache.release(sb2));
                        templateTaskCallback2.onComplete(strRelease, true);
                        return;
                    }
                    C544310LGg c544310LGg2 = C544310LGg.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("applyTemplateToImageWithOriginImagePath failed, cost = ");
                    sb3.append(System.currentTimeMillis() - j2);
                    c544310LGg2.LJIILIIL(StringBuilderCache.release(sb3));
                    templateTaskCallback2.onComplete(null, false);
                }
            });
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$applyTemplateToImageWithEditConfig$1", f = "ExternalImageTemplateService.kt", i = {}, l = {95}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$applyTemplateToImageWithEditConfig$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ IExternalImageTemplateService.TemplateTaskCallback $callback;
        public final /* synthetic */ TemplateEditConfig $config;
        public final /* synthetic */ long $start;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TemplateEditConfig templateEditConfig, long j, IExternalImageTemplateService.TemplateTaskCallback templateTaskCallback, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$config = templateEditConfig;
            this.$start = j;
            this.$callback = templateTaskCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExternalImageTemplateService.this.new AnonymousClass1(this.$config, this.$start, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            NLEImage nLEImage;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                C544310LGg.LIZJ.LJIILIIL("CoroutineScope");
                ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
                ResourceManager resourceManagerLIZIZ = ExternalImageTemplateService.this.LIZIZ();
                String templateId = this.$config.getTemplateId();
                long timeout = this.$config.getTimeout();
                this.label = 1;
                imageTemplateUtils.getClass();
                obj = ImageTemplateUtils.LJIIJ(resourceManagerLIZIZ, templateId, timeout, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C0UBK c0ubk = (C0UBK) obj;
            Map<String, String> textReplaceMap = this.$config.getTextReplaceMap();
            if (textReplaceMap != null && !textReplaceMap.isEmpty() && c0ubk != null && (nLEImage = c0ubk.LIZ) != null) {
                LayerVector layerVectorLJFF = nLEImage.LJFF();
                ArrayList arrayList = new ArrayList();
                Iterator<Layer> it = layerVectorLJFF.iterator();
                while (it.hasNext()) {
                    Layer next = it.next();
                    if (Intrinsics.areEqual(next.LJIIIIZZ(), NLEImageSwigJNI.TextLayer_typeName_get())) {
                        arrayList.add(next);
                    }
                }
                TemplateEditConfig templateEditConfig = this.$config;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    TextLayer textLayerLJIILIIL = TextLayer.LJIILIIL((Layer) it2.next());
                    if (textLayerLJIILIIL != null) {
                        Map<String, String> textReplaceMap2 = templateEditConfig.getTextReplaceMap();
                        Intrinsics.checkNotNull(textReplaceMap2);
                        if (textReplaceMap2.containsKey(textLayerLJIILIIL.LJIILJJIL())) {
                            Map<String, String> textReplaceMap3 = templateEditConfig.getTextReplaceMap();
                            Intrinsics.checkNotNull(textReplaceMap3);
                            NLEImageSwigJNI.TextLayer_setText(textLayerLJIILIIL.LIZJ, textLayerLJIILIIL, textReplaceMap3.get(textLayerLJIILIIL.LJIILJJIL()));
                        }
                    }
                }
            }
            ExternalImageTemplateService externalImageTemplateService = ExternalImageTemplateService.this;
            String templateId2 = this.$config.getTemplateId();
            final ExternalImageTemplateService externalImageTemplateService2 = ExternalImageTemplateService.this;
            final long j = this.$start;
            final IExternalImageTemplateService.TemplateTaskCallback templateTaskCallback = this.$callback;
            externalImageTemplateService.LIZ(templateId2, c0ubk, new C0UC3<Boolean>() { // from class: X.0L8F
                @Override // X.C0UC3
                public final void onComplete(Boolean bool) {
                    boolean zBooleanValue = bool.booleanValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C2268221DjV.LIZ().LIZ().getFileProvider().LJII("img_tpl_res"));
                    sb.append(C542850LAq.LJII(".png"));
                    String strRelease = StringBuilderCache.release(sb);
                    if (zBooleanValue && externalImageTemplateService2.LIZIZ.LJJJIL(strRelease) == 0) {
                        C544310LGg c544310LGg = C544310LGg.LIZJ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("applyTemplateToImageWithEditConfig success, cost = ");
                        sb2.append(System.currentTimeMillis() - j);
                        c544310LGg.LJIILIIL(StringBuilderCache.release(sb2));
                        templateTaskCallback.onComplete(strRelease, true);
                        return;
                    }
                    C544310LGg c544310LGg2 = C544310LGg.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("applyTemplateToImageWithEditConfig failed, cost = ");
                    sb3.append(System.currentTimeMillis() - j);
                    c544310LGg2.LJIILIIL(StringBuilderCache.release(sb3));
                    templateTaskCallback.onComplete(null, false);
                }
            });
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$parallelLoadTemplateResources$2", f = "ExternalImageTemplateService.kt", i = {0, 0}, l = {203, 205}, m = "invokeSuspend", n = {"templateDownloadJob", "startTime"}, s = {"L$0", "J$0"})
    /* renamed from: com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$parallelLoadTemplateResources$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        public final /* synthetic */ TemplateDataItem $templateItem;
        public long J$0;
        public /* synthetic */ Object L$0;
        public int label;
        public final /* synthetic */ ExternalImageTemplateService this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TemplateDataItem templateDataItem, ExternalImageTemplateService externalImageTemplateService, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$templateItem = templateDataItem;
            this.this$0 = externalImageTemplateService;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$templateItem, this.this$0, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String templateID;
            long jCurrentTimeMillis;
            Deferred deferredAsync$default;
            Object objAwait = obj;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(objAwait);
                        return objAwait;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                jCurrentTimeMillis = this.J$0;
                deferredAsync$default = (Deferred) this.L$0;
                ResultKt.throwOnFailure(objAwait);
            } else {
                ResultKt.throwOnFailure(objAwait);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                List<ResourceItem> list = this.$templateItem.getList();
                if (list != null && !list.isEmpty() && (templateID = this.$templateItem.getTemplateID()) != null && templateID.length() != 0) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                    deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ExternalImageTemplateService$parallelLoadTemplateResources$2$templateDownloadJob$1(this.this$0, this.$templateItem.getTemplateID(), null), 3, null);
                    Deferred[] deferredArr = {deferredAsync$default, BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new ExternalImageTemplateService$parallelLoadTemplateResources$2$resourcesDownloadJob$1(this.this$0, this.$templateItem, null), 3, null)};
                    this.L$0 = deferredAsync$default;
                    this.J$0 = jCurrentTimeMillis;
                    this.label = 1;
                    if (AwaitKt.awaitAll(deferredArr, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    C544310LGg.LIZJ.LJIILL("templateItem is empty.");
                    return null;
                }
            }
            C544310LGg c544310LGg = C544310LGg.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("parallelLoadTemplateResources success, cost = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c544310LGg.LJIILIIL(StringBuilderCache.release(sb));
            this.L$0 = null;
            this.label = 2;
            objAwait = deferredAsync$default.await(this);
            if (objAwait != coroutine_suspended) {
                return objAwait;
            }
            return coroutine_suspended;
        }
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public final void applyTemplateToImageWithEditConfig(TemplateEditConfig config, IExternalImageTemplateService.TemplateTaskCallback callback) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C544310LGg c544310LGg = C544310LGg.LIZJ;
        c544310LGg.LJIILIIL("applyTemplateToImageWithEditConfig =====> start");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ.LJI(null, null, 0, 0, null);
        this.LIZIZ.LJJII(1920, 1920);
        ImageTemplateUtils imageTemplateUtils = ImageTemplateUtils.LIZ;
        String originImagePath = config.getOriginImagePath();
        imageTemplateUtils.getClass();
        Pair pairLJIIIIZZ = ImageTemplateUtils.LJIIIIZZ(originImagePath);
        if (pairLJIIIIZZ == null) {
            c544310LGg.LJIILL("obtainImageSize failed.");
            callback.onComplete(null, false);
        } else {
            this.LIZIZ.LJIILLIIL(((Number) pairLJIIIIZZ.getFirst()).intValue(), ((Number) pairLJIIIIZZ.getSecond()).intValue(), config.getOriginImagePath());
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AnonymousClass1(config, jCurrentTimeMillis, callback, null), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public final Object parallelLoadTemplateResources(TemplateDataItem templateDataItem, long j, Continuation<? super String> continuation) {
        return TimeoutKt.withTimeoutOrNull(j, new AnonymousClass2(templateDataItem, this, null), continuation);
    }

    public final void LIZ(String str, C0UBK c0ubk, C0UC3<Boolean> c0uc3) {
        if (c0ubk == null) {
            C544310LGg c544310LGg = C544310LGg.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("apply ImageTemplate = ");
            sb.append(str);
            sb.append(" failed, due to imageEditor is not usable or result is null.");
            c544310LGg.LJIILL(StringBuilderCache.release(sb));
            c0uc3.onComplete(Boolean.FALSE);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str2 = LIZIZ().LIZIZ;
        LIZIZ().LIZIZ = c0ubk.LIZIZ;
        boolean zLJIILIIL = this.LIZIZ.LJIILIIL(c0ubk.LIZ);
        if (zLJIILIIL) {
            this.LIZIZ.LJJJLZIJ();
            C544310LGg c544310LGg2 = C544310LGg.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do apply template cost ");
            sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
            c544310LGg2.LJIILIIL(StringBuilderCache.release(sb2));
        } else {
            LIZIZ().LIZIZ = str2;
            C544310LGg c544310LGg3 = C544310LGg.LIZJ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("apply ImageTemplate = ");
            sb3.append(str);
            sb3.append(" failed, due to imageEditor applyTemplate failed.");
            c544310LGg3.LJIILL(StringBuilderCache.release(sb3));
        }
        c0uc3.onComplete(Boolean.valueOf(zLJIILIIL));
    }

    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    public final void applyTemplateToImageWithOriginImagePath(TemplateDataItem templateItem, String originImagePath, IExternalImageTemplateService.TemplateTaskCallback callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(templateItem, "templateItem");
        Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String templateID = templateItem.getTemplateID();
        if (templateID != null && templateID.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C544310LGg.LIZJ.LJIILL("templateID is null!");
            callback.onComplete(null, false);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ.LJI(null, null, 0, 0, null);
        this.LIZIZ.LJJII(1920, 1920);
        ImageTemplateUtils.LIZ.getClass();
        Pair pairLJIIIIZZ = ImageTemplateUtils.LJIIIIZZ(originImagePath);
        if (pairLJIIIIZZ == null) {
            C544310LGg.LIZJ.LJIILL("obtainImageSize failed.");
            callback.onComplete(null, false);
        } else {
            this.LIZIZ.LJIILLIIL(((Number) pairLJIIIIZZ.getFirst()).intValue(), ((Number) pairLJIIIIZZ.getSecond()).intValue(), originImagePath);
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2434011(templateItem, jCurrentTimeMillis, callback, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    @Override // com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object preLoadTemplateResources(java.lang.String r6, long r7, com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService.TemplateTaskCallback r9, kotlin.coroutines.Continuation<? super kotlin.Unit> r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService.C2434021
            if (r0 == 0) goto L47
            r4 = r10
            com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$preLoadTemplateResources$1 r4 = (com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService.C2434021) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L47
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L30
            if (r0 != r2) goto L4d
            java.lang.Object r9 = r4.L$0
            com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService$TemplateTaskCallback r9 = (com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService.TemplateTaskCallback) r9
            kotlin.ResultKt.throwOnFailure(r1)
        L26:
            if (r1 != 0) goto L29
            r2 = 0
        L29:
            r0 = 0
            r9.onComplete(r0, r2)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L30:
            kotlin.ResultKt.throwOnFailure(r1)
            com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils r1 = com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils.LIZ
            com.ss.android.ugc.aweme.tools.imagetemplate.utils.ResourceManager r0 = r5.LIZIZ()
            r4.L$0 = r9
            r4.label = r2
            r1.getClass()
            java.lang.Object r1 = com.ss.android.ugc.aweme.tools.imagetemplate.utils.ImageTemplateUtils.LJIIJ(r0, r6, r7, r4)
            if (r1 != r3) goto L26
            return r3
        L47:
            com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$preLoadTemplateResources$1 r4 = new com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService$preLoadTemplateResources$1
            r4.<init>(r10)
            goto L12
        L4d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.imagetemplate.provider.ExternalImageTemplateService.preLoadTemplateResources(java.lang.String, long, com.ss.android.ugc.aweme.services.imagetemplate.IExternalImageTemplateService$TemplateTaskCallback, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
