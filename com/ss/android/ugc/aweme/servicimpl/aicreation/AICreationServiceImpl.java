package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C0GFA;
import X.C0GFD;
import X.C0GFF;
import X.C0GIJ;
import X.C0GJP;
import X.C0GND;
import X.C0RQX;
import X.C2268221DjV;
import X.C418540GMn;
import X.C424380Gdl;
import X.C699860RQn;
import X.InterfaceC753170TZo;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.AvOutsideServiceImpl;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader$loadImage$2;
import com.ss.android.ugc.aweme.aigc.LoraPortraitCallback;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSceneMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcSourceMobEnum;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcTypeMobEnum;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.ab.RecordInspireApiConfigSettings;
import com.ss.android.ugc.aweme.inspire.model.InspirationDetailScene;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.InspireListResponse;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.property.AICreationLoraSupportLivePhoto;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.AIProfilePortraitCache;
import com.ss.android.ugc.aweme.servicimpl.aicreation.profile.model.LoraRecordRepo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.ab.ToolsAILoraHistoryCategoryDetailDowngradeExp;
import com.ss.android.ugc.gamora.recorder.ab.ToolsAILoraHistoryRecordListDowngradeExp;
import com.ss.android.ugc.gamora.recorder.aicreation.portrait.LoraPortraitFetcherKt;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRequestApi;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS91S1200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes2.dex */
public final class AICreationServiceImpl implements IAICreationService {
    public static final AICreationServiceImpl LIZ = new AICreationServiceImpl();
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static Job LIZJ;

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void clearProfilePortraitCache() {
        Job job = LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        AIProfilePortraitCache.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void preloadPortraitHistoryList() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433581(null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final AigcSceneMobEnum getAigcSceneForPerfMonitor(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C418540GMn.LJIIL(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final AigcSourceMobEnum getAigcSourceForPerfMonitor(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C418540GMn.LJIILIIL(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final String getAigcType(int i) {
        return C418540GMn.LJJL(Integer.valueOf(i));
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final AigcTypeMobEnum getAigcTypeForPerfMonitor(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C418540GMn.LJIILJJIL(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final String getLocalPortraitModelId(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Keva keva = C0GIJ.LIZ;
        return C0GIJ.LIZ.getString(uid, null);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final String getLokiBizParam(Effect effect) {
        if (effect != null) {
            return C418540GMn.LJIJJ(effect);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final String getPreloadedPortraitImagePath(String str) {
        AICreationLoraPreDownloader.LIZ.getClass();
        return AICreationLoraPreDownloader.LJI(str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final boolean isAICreationProp(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C0RQX.LJIIIZ(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final boolean supportMultiMaterials(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C418540GMn.LJJJLZIJ(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final String aigcInfoSourceToAigcType(String str) {
        if (Intrinsics.areEqual(str, "real_camera_ai")) {
            return "real_camera_ai";
        }
        if (Intrinsics.areEqual(str, "real_camera_ai_gan")) {
            return "real_camera_ai_gan";
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final String getAigcType(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        return C418540GMn.LJIIJ(effect);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final boolean isAICreationAnchor(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        NewFaceStickerBean stickerEntranceInfo = aweme.getStickerEntranceInfo();
        if (stickerEntranceInfo != null) {
            return LIZ.isAICreationProp(stickerEntranceInfo);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void preloadProfilePortraitData(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        LIZJ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new C2433591(creationId, null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadPortraitHistoryList$1", f = "AICreationServiceImpl.kt", i = {}, l = {269}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadPortraitHistoryList$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433581 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2433581(Continuation<? super C2433581> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C2433581(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
                LoraRecordRepo loraRecordRepo = new LoraRecordRepo();
                this.label = 1;
                obj = loraRecordRepo.LJII(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AIProfilePortraitCache.LIZIZ().addAll((List) obj);
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final String getDefaultLoraGenerationType(String aigcType) {
        Intrinsics.checkNotNullParameter(aigcType, "aigcType");
        if (!Intrinsics.areEqual(aigcType, "lora_ai_ugc")) {
            return "";
        }
        String strLIZ = C0GND.LIZ();
        if (AICreationLoraSupportLivePhoto.LIZ() && StringExtKt.isNotNullOrEmpty(strLIZ)) {
            return AigcMediaEnum.LivePhoto.getValue();
        }
        return AigcMediaEnum.Image.getValue();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final boolean isAICreationProp(NewFaceStickerBean sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C699860RQn.LJIILJJIL(sticker.extra, "isAI") && AvOutsideServiceImpl.LIZ().abTestService().abAICreationEnable()) {
            return true;
        }
        return false;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1", f = "AICreationServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2433591 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ String $creationId;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2433591(String str, Continuation<? super C2433591> continuation) {
            super(2, continuation);
            this.$creationId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2433591 c2433591 = new C2433591(this.$creationId, continuation);
            c2433591.L$0 = obj;
            return c2433591;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1$1", f = "AICreationServiceImpl.kt", i = {}, l = {279, 282}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C03631 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public int label;

            public C03631(Continuation<? super C03631> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03631(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ResultKt.throwOnFailure(obj);
                            AIProfilePortraitCache.LIZJ().addAll((List) obj);
                            return Unit.INSTANCE;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    LoraRecordRepo loraRecordRepo = new LoraRecordRepo();
                    this.label = 1;
                    obj = loraRecordRepo.LJII(this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                AIProfilePortraitCache.LIZIZ().addAll((List) obj);
                String strLIZIZ = C0GJP.LIZIZ();
                if (strLIZIZ != null) {
                    LoraRecordRepo loraRecordRepo2 = new LoraRecordRepo();
                    List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLIZIZ);
                    this.label = 2;
                    obj = loraRecordRepo2.LIZLLL(listListOf, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    AIProfilePortraitCache.LIZJ().addAll((List) obj);
                }
                return Unit.INSTANCE;
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1$2", f = "AICreationServiceImpl.kt", i = {}, l = {288}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ String $creationId;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$creationId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass2(this.$creationId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int iLIZIZ;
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
                    InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
                    C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
                    if (c424380GdlLIZ != null) {
                        iLIZIZ = c424380GdlLIZ.LIZIZ();
                    } else {
                        iLIZIZ = 43334;
                    }
                    InspireCategory inspireCategory = new InspireCategory("", iLIZIZ);
                    String str = this.$creationId;
                    InspirationDetailScene inspirationDetailScene = InspirationDetailScene.InspirationDetailSceneLoraPhotoWall;
                    this.label = 1;
                    obj = companion.LJFF("", inspireCategory, str, 0, false, inspirationDetailScene, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                InspireListResponse inspireListResponse = (InspireListResponse) obj;
                if (inspireListResponse != null && inspireListResponse.getStatusCode() == 0) {
                    List list = (List) AIProfilePortraitCache.LIZJ.getValue();
                    List<MaterialDetail> material = inspireListResponse.getMaterial();
                    if (material == null) {
                        material = CollectionsKt__CollectionsKt.emptyList();
                    }
                    list.addAll(material);
                }
                return Unit.INSTANCE;
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1$3", f = "AICreationServiceImpl.kt", i = {}, l = {306}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl$preloadProfilePortraitData$1$3, reason: invalid class name */
        public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ String $creationId;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(String str, Continuation<? super AnonymousClass3> continuation) {
                super(2, continuation);
                this.$creationId = str;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass3(this.$creationId, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                int iLIZIZ;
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
                    InspireRequestApi.Companion companion = InspireRequestApi.LIZ;
                    C424380Gdl c424380GdlLIZ = RecordInspireApiConfigSettings.LIZ();
                    if (c424380GdlLIZ != null) {
                        iLIZIZ = c424380GdlLIZ.LIZIZ();
                    } else {
                        iLIZIZ = 43334;
                    }
                    InspireCategory inspireCategory = new InspireCategory("", iLIZIZ);
                    String str = this.$creationId;
                    this.label = 1;
                    obj = companion.LJFF("", inspireCategory, str, 0, true, null, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                InspireListResponse inspireListResponse = (InspireListResponse) obj;
                if (inspireListResponse != null && inspireListResponse.getStatusCode() == 0) {
                    List list = (List) AIProfilePortraitCache.LIZLLL.getValue();
                    List<MaterialDetail> material = inspireListResponse.getMaterial();
                    if (material == null) {
                        material = CollectionsKt__CollectionsKt.emptyList();
                    }
                    list.addAll(material);
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                AIProfilePortraitCache.LIZ();
                if (!((Boolean) ToolsAILoraHistoryRecordListDowngradeExp.LIZ.getValue()).booleanValue()) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new C03631(null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.$creationId, null), 3, null);
                }
                if (!((Boolean) ToolsAILoraHistoryCategoryDetailDowngradeExp.LIZ.getValue()).booleanValue()) {
                    BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new AnonymousClass3(this.$creationId, null), 3, null);
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0115 A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:29:0x0052, B:31:0x005a, B:34:0x0068, B:36:0x006e, B:38:0x007b, B:40:0x0081, B:41:0x0089, B:43:0x008f, B:48:0x00a0, B:51:0x00b1, B:53:0x00bb, B:55:0x00c5, B:57:0x00cd, B:58:0x00d3, B:60:0x00d9, B:61:0x00dc, B:62:0x00e5, B:64:0x00eb, B:66:0x00f4, B:70:0x00fd, B:72:0x0101, B:73:0x0105, B:76:0x0115, B:81:0x0120, B:83:0x0126, B:89:0x0132, B:49:0x00ab), top: B:94:0x0052 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0120 A[Catch: Exception -> 0x013b, TryCatch #0 {Exception -> 0x013b, blocks: (B:29:0x0052, B:31:0x005a, B:34:0x0068, B:36:0x006e, B:38:0x007b, B:40:0x0081, B:41:0x0089, B:43:0x008f, B:48:0x00a0, B:51:0x00b1, B:53:0x00bb, B:55:0x00c5, B:57:0x00cd, B:58:0x00d3, B:60:0x00d9, B:61:0x00dc, B:62:0x00e5, B:64:0x00eb, B:66:0x00f4, B:70:0x00fd, B:72:0x0101, B:73:0x0105, B:76:0x0115, B:81:0x0120, B:83:0x0126, B:89:0x0132, B:49:0x00ab), top: B:94:0x0052 }] */
    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getEffectProvider(com.ss.android.ugc.aweme.feed.model.Aweme r15) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl.getEffectProvider(com.ss.android.ugc.aweme.feed.model.Aweme):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void downloadEffect(String effectId, IFetchEffectListener iFetchEffectListener) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        AICreationEffectDownloader.LIZ.getClass();
        AICreationEffectDownloader.LIZ(effectId, iFetchEffectListener);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final Job loadLoraMultiPortraitDataList(String scene, C0GFA callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LoraPortraitFetcherKt.LIZ(scene, callback);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final Job loadLoraPortraitData(String scene, LoraPortraitCallback callback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LoraPortraitFetcherKt.LIZJ(scene, callback);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void updateLocalPortraitModelId(String uid, String str) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (str == null) {
            return;
        }
        C0GIJ.LIZ(uid, str);
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void goToAICreationLoraUploadResultActivity(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//tools/ai_creation/lora/upload_result");
        if (bundle != null) {
            smartRouteBuildRoute.withParam(bundle);
        }
        smartRouteBuildRoute.open();
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final Object preloadLoraEffectCover(String str, Continuation<? super Unit> continuation) {
        AICreationLoraPreDownloader aICreationLoraPreDownloader = AICreationLoraPreDownloader.LIZ;
        Object objLJII = aICreationLoraPreDownloader.LJII(str, true, false, "/effect", true, new AICreationLoraPreDownloader$loadImage$2(aICreationLoraPreDownloader), continuation);
        if (objLJII == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJII;
        }
        return Unit.INSTANCE;
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void downloadImageForDebug(String url, String creationId, final Function1<? super String, Unit> onSuccess, Function1<? super String, Unit> onError) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        final String strLIZIZ = C2268221DjV.LIZ().LJJIJL().LIZIZ(creationId, DraftResourceType.ROOT);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tos_image_");
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        final String strRelease = StringBuilderCache.release(sb);
        C0GFD c0gfd = new C0GFD(C0GFF.LIZIZ, 30000L, 30000L, "ai_creation_debug", null, "", null);
        C2268221DjV.LIZ().LJJJI().LIZIZ().LJIIIZ(c0gfd, url, strRelease, strLIZIZ, CollectionsKt__CollectionsKt.emptyList(), 3, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.servicimpl.aicreation.AICreationServiceImpl.downloadImageForDebug.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                Function1<String, Unit> function1 = onSuccess;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZIZ);
                sb2.append(strRelease);
                function1.invoke(StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
        }, new ALambdaS885S0100000_1(onError, (Function1<? super Boolean, Unit>) 268));
    }

    @Override // com.ss.android.ugc.aweme.aicreation.IAICreationService
    public final void openAICreationEditPageForDebug(Context context, Effect effect, String resourcePath, String creationId, String enterMethod, String shootWay) {
        Activity topActivity;
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(resourcePath, "resourcePath");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(context.getContentResolver(), resourcePath);
        InfiniComposer infiniComposer = new InfiniComposer();
        infiniComposer.setEnterFrom("aigc_sync_image");
        infiniComposer.pack(new ALambdaS91S1200000_9(resourcePath, imageInfo, effect, 12));
        List<String> music = effect.getMusic();
        if (music != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) music)) != null) {
            infiniComposer.audio(new ALambdaS60S1000000_9(str, 19));
        } else {
            infiniComposer.audio(AFLambdaS362S0000000_9.get$arr$(216));
        }
        CreationData creationData = new CreationData();
        creationData.setRestoreType(0);
        creationData.getEditorData().setEnterFrom("aigc_sync_image");
        creationData.getEditContextModel().setCreationId(creationId);
        creationData.getPublishModel().setCoverImagePath(resourcePath);
        creationData.getEditReportModel().setEnterMethod(enterMethod);
        creationData.getEditReportModel().setShootWay(shootWay);
        if (context instanceof Activity) {
            topActivity = (Activity) context;
        } else {
            topActivity = ActivityStack.getTopActivity();
        }
        InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
        Intrinsics.checkNotNull(topActivity);
        interfaceC753170TZoLJJIIJ.LIZIZ(topActivity, infiniComposer, creationData);
    }
}
