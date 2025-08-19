package com.ss.android.ugc.aweme.wavepublish.infini.callbacks;

import X.C0GGK;
import X.C0GHI;
import X.C0LC6;
import X.C0MDO;
import X.C0T61;
import X.C0T7R;
import X.C0TGL;
import X.C0TLL;
import X.C1301720jrz;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C422550Gao;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C528620KhV;
import X.C545560LLb;
import X.C748050TFw;
import X.C749650TMa;
import X.C756580TfJ;
import X.InterfaceC744470T2c;
import X.InterfaceC744940T3x;
import android.app.Application;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.PublishFailedRecord;
import com.ss.android.ugc.aweme.cache.LocalImageCache;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.publish.ImageSupportDynamicFrameCheckSwitch;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.settings.SlidesPublishFeedCacheExperiments;
import com.ss.android.ugc.aweme.shortvideo.AVAweme;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.OriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.MvThemeCreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniOriginSoundUploader;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import com.ss.android.ugc.aweme.shortvideo.mob.dataadapter.provider.InfiniCreationDataProvider;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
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
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS96S0400000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class InfiniPublishEndingTaskCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "InfiniPublishEndingTaskCallback";
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback$updateDraftState$1", f = "InfiniPublishEndingTaskCallback.kt", i = {0}, l = {390}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    /* renamed from: com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback$updateDraftState$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<AwemeDraft, Unit> $afterAction;
        public final /* synthetic */ String $draftPrimaryKey;
        public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $targetDraft;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, Ref.ObjectRef<AwemeDraft> objectRef, Function1<? super AwemeDraft, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$draftPrimaryKey = str;
            this.$targetDraft = objectRef;
            this.$afterAction = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$draftPrimaryKey, this.$targetDraft, this.$afterAction, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback$updateDraftState$1$4", f = "InfiniPublishEndingTaskCallback.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback$updateDraftState$1$4, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            public final /* synthetic */ Function1<AwemeDraft, Unit> $afterAction;
            public final /* synthetic */ Ref.ObjectRef<AwemeDraft> $targetDraft;
            public int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AnonymousClass4(Function1<? super AwemeDraft, Unit> function1, Ref.ObjectRef<AwemeDraft> objectRef, Continuation<? super AnonymousClass4> continuation) {
                super(2, continuation);
                this.$afterAction = function1;
                this.$targetDraft = objectRef;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass4(this.$afterAction, this.$targetDraft, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    this.$afterAction.invoke(this.$targetDraft.element);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope;
            T tM1875unboximpl;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    coroutineScope = (CoroutineScope) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    tM1875unboximpl = ((Result) obj).m1875unboximpl();
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                C2268221DjV.LIZ().LJJLIIIJL();
                DraftSaveService draftSaveService = C0GGK.LIZIZ;
                String str = this.$draftPrimaryKey;
                InvisibleSaveRequest invisibleSaveRequestInvisibleSave = SaveRequestKt.invisibleSave(DraftSaveFrom.PUBLISH, AFLambdaS362S0000000_9.get$arr$(573));
                this.L$0 = coroutineScope;
                this.label = 1;
                Object objMo962updateDraft0E7RQCE = draftSaveService.mo962updateDraft0E7RQCE(str, invisibleSaveRequestInvisibleSave, this);
                tM1875unboximpl = objMo962updateDraft0E7RQCE;
                if (objMo962updateDraft0E7RQCE == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            Ref.ObjectRef<AwemeDraft> objectRef = this.$targetDraft;
            if (Result.m1873isSuccessimpl(tM1875unboximpl)) {
                objectRef.element = tM1875unboximpl;
            }
            AwemeDraft awemeDraft = this.$targetDraft.element;
            if (awemeDraft != null) {
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld.LIZ.getDataWatcher().notifyDraftDelete(CollectionsKt__CollectionsJVMKt.listOf(awemeDraft), true);
            }
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, C0MDO.LIZ, null, new AnonymousClass4(this.$afterAction, this.$targetDraft, null), 2, null);
            return Unit.INSTANCE;
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onNoClickProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onNoClickProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onProgress(int i, PublishModel publishModel) {
        PublishCallback.DefaultImpls.onProgress(this, i, publishModel);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdateV2(String str, float f) {
        PublishCallback.DefaultImpls.onStageUpdateV2(this, str, f);
    }

    public final void saveVideosCacheForFeed(CreateBaseAwemeResponse createBaseAwemeResponse, CreationData creationData) {
        Lazy lazy = SlidesPublishFeedCacheExperiments.LIZ;
        if (!((Boolean) SlidesPublishFeedCacheExperiments.LIZ.getValue()).booleanValue()) {
            return;
        }
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS543S0200000_18(createBaseAwemeResponse, creationData, 107));
    }

    public final void updateDraftState(CreationData creationData, final Function1<? super AwemeDraft, Unit> function1) {
        final String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!C416000GCt.LIZ()) {
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
            C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback.updateDraftState.2
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r0v9, types: [T, com.ss.android.ugc.aweme.draft.model.AwemeDraft] */
                @Override // java.lang.Runnable
                public final void run() {
                    if (creationId.length() > 0) {
                        Ref.ObjectRef<AwemeDraft> objectRef2 = objectRef;
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld draftServiceOld2 = DraftServiceOld.LIZ;
                        objectRef2.element = draftServiceOld2.queryDraft(creationId);
                        AwemeDraft awemeDraft = objectRef.element;
                        if (awemeDraft != null) {
                            awemeDraft.LLLLLLZ(41);
                            C2268221DjV.LIZ().LJJIIZ();
                            draftServiceOld2.LJ(DraftSaveFrom.PUBLISH.getUniqueCode(), DraftVisibility.INVISIBLE, awemeDraft);
                        }
                    }
                    AwemeDraft awemeDraft2 = objectRef.element;
                    if (awemeDraft2 != null) {
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld.LIZ.getDataWatcher().notifyDraftDelete(CollectionsKt__CollectionsJVMKt.listOf(awemeDraft2), true);
                    }
                    C1301720jrz.LIZIZ(new ALambdaS529S0200000_4((Function1) function1, (Function1<? super AwemeDraft, Unit>) objectRef, (Ref.ObjectRef<AwemeDraft>) 105));
                }
            });
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(creationId, objectRef, function1, null), 2, null);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        CreationData creationData;
        String strLJJIJIIJI;
        String strLJJIJIIJI2;
        String localFinalPath;
        UploadSaveModel saveModel;
        String aiUploadEntrance;
        Object next;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        BaseShortVideoContext editModel = model.getEditModel();
        if ((editModel instanceof CreationData) && (creationData = (CreationData) editModel) != null) {
            if (result instanceof C502410JgK) {
                CreateBaseAwemeResponse createBaseAwemeResponse = ((C502410JgK) result).LIZ;
                C748050TFw.LIZ.LJIJI("0");
                C0GHI c0ghi = C0GHI.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("args is ");
                sb.append(model.getEditModel());
                C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
                if (CreationReviewerExtKt.g(creationData)) {
                    UploadSaveModel saveModel2 = creationData.getPublishModel().getSaveModel();
                    if (saveModel2 != null) {
                        localFinalPath = saveModel2.getLocalFinalPath();
                    } else {
                        localFinalPath = null;
                    }
                    saveModel = creationData.getPublishModel().getSaveModel();
                } else {
                    localFinalPath = null;
                    saveModel = null;
                }
                MvThemeCreationData mvThemeCreationData = creationData.getMvThemeCreationData();
                if (mvThemeCreationData != null) {
                    aiUploadEntrance = mvThemeCreationData.getAiUploadEntrance();
                } else {
                    aiUploadEntrance = null;
                }
                if (Intrinsics.areEqual(aiUploadEntrance, "mv_tab_ai_upload")) {
                    Keva.getRepo("tools_combine_mv_keva_repo").storeBoolean("published_one_key_mv", true);
                }
                if (TextUtils.isEmpty(localFinalPath)) {
                    AsyncCompileController.LJII("localFinalPath null on checkSaveLocal");
                } else {
                    createBaseAwemeResponse.setSaveModel(saveModel);
                    AsyncCompileController.LJII("clear watermark dir old");
                }
                PublishedEditHelper.LIZ.getClass();
                PublishedEditHelper.LJ(createBaseAwemeResponse, model);
                if (CreationReviewerExtKt.j(creationData)) {
                    if (AVExternalServiceImpl.LIZ().abTestService().clipLocalVideoKeyOpt()) {
                        LIZIZ(createBaseAwemeResponse, creationData, new ALambdaS292S0300000_18(this, createBaseAwemeResponse, creationData, 72));
                    } else {
                        saveVideosCacheForFeed(createBaseAwemeResponse, creationData);
                        updateDraftState(creationData, new ALambdaS241S0300000_18(this, createBaseAwemeResponse, creationData, 132));
                    }
                } else if (CreationReviewerExtKt.g(creationData) && !CreationReviewerExtKt.LLZZZZ(creationData) && !CreationReviewerExtKt.k0(creationData)) {
                    updateDraftState(creationData, new ALambdaS241S0300000_18(this, createBaseAwemeResponse, creationData, 133));
                } else {
                    LIZIZ(createBaseAwemeResponse, creationData, new ALambdaS292S0300000_18(this, createBaseAwemeResponse, creationData, 73));
                }
                String draftPrimaryKey = creationData.getDraftPrimaryKey();
                if (draftPrimaryKey == null) {
                    draftPrimaryKey = creationData.getEditContextModel().getCreationId();
                }
                C749650TMa.LIZ.getClass();
                if (Intrinsics.areEqual(draftPrimaryKey, C749650TMa.LJFF())) {
                    C749650TMa.LJIIJ("");
                }
                List<CustomizedPropInfo> customPropInfo = creationData.getRecordPropModel().getCustomPropInfo();
                if (customPropInfo != null) {
                    Iterator<T> it = customPropInfo.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            CustomizedPropInfo customizedPropInfo = (CustomizedPropInfo) next;
                            if (customizedPropInfo != null && customizedPropInfo.getCustomizedPropId() != null && customizedPropInfo.getTemplatePropId() != null && customizedPropInfo.getCustomizedPropPath() != null) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    CustomizedPropInfo customizedPropInfo2 = (CustomizedPropInfo) next;
                    if (customizedPropInfo2 != null) {
                        InfiniCreationDataProvider infiniCreationDataProvider = new InfiniCreationDataProvider(creationData);
                        String customizedPropId = customizedPropInfo2.getCustomizedPropId();
                        Intrinsics.checkNotNull(customizedPropId);
                        String templatePropId = customizedPropInfo2.getTemplatePropId();
                        Intrinsics.checkNotNull(templatePropId);
                        String customizedPropPath = customizedPropInfo2.getCustomizedPropPath();
                        Intrinsics.checkNotNull(customizedPropPath);
                        C422550Gao.LIZIZ(customizedPropId, templatePropId, customizedPropPath, infiniCreationDataProvider, customizedPropInfo2.getCustomizedPropIconPath());
                    }
                }
                C748050TFw c748050TFw = C748050TFw.LIZ;
                String creationId = model.getCreationId();
                if (creationId != null) {
                    C748050TFw.LIZIZ.erase(creationId);
                }
                C748050TFw.LJIIJJI(model.getCreationId());
                if (CreationReviewerExtKt.LLLILZJ(creationData)) {
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).generalPostService().deleteCacheExplicitly();
                }
            } else if (result instanceof C520050KKy) {
                C520050KKy c520050KKy = (C520050KKy) result;
                InterfaceC744940T3x interfaceC744940T3xLIZIZ = C2268221DjV.LIZ().LJIIJJI().LIZIZ(null, creationData);
                C748050TFw.LIZ.LJIJI(c520050KKy.LIZ.LIZ);
                C2268221DjV.LIZ().LJJLI().LJIIJJI(creationData.getEditContextModel().getCreationId());
                AwemeDraft draft = model.getDraft();
                if (draft != null && (strLJJIJIIJI2 = draft.LJJIJIIJI()) != null) {
                    PublishExtKt.LJIIIIZZ(strLJJIJIIJI2);
                }
                AwemeDraft draft2 = model.getDraft();
                if (draft2 != null && draft2.LJJIJIL() == 1060) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new InfiniPublishEndingTaskCallback$onError$2(model, null), 2, null);
                }
                CreativeMonitorExperiment.LJFF("publish_fail", C0T61.LIZJ(creationData), new ALambdaS96S0400000_18(c520050KKy, creationData, model, interfaceC744940T3xLIZIZ, 29));
                String creationId2 = model.getEditModel().getEditContextModel().getCreationId();
                Intrinsics.checkNotNull(creationId2);
                C0LC6 c0lc6 = c520050KKy.LIZ;
                C748050TFw.LJIJ(new PublishFailedRecord(creationId2, c0lc6.LIZIZ, c0lc6.LIZJ, c0lc6.LIZ, false));
            } else if (result instanceof C519560KJb) {
                AwemeDraft draft3 = model.getDraft();
                if (draft3 != null && (strLJJIJIIJI = draft3.LJJIJIIJI()) != null && !PublishScheduler.getPublishingDraftKey().contains(strLJJIJIIJI) && model.getPrePublishType() == 0) {
                    PublishExtKt.LJI(strLJJIJIIJI);
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
            C528620KhV.LIZ(result, model);
        }
    }

    public static final void LIZ(AwemeDraft awemeDraft, CreationData creationData, String str) {
        if (ImageSupportDynamicFrameCheckSwitch.LIZ(creationData)) {
            InfiniOriginSoundUploader infiniOriginSoundUploader = new InfiniOriginSoundUploader();
            Application application = C2317371Fga.LIZ;
            Intrinsics.checkNotNullExpressionValue(application, "application");
            infiniOriginSoundUploader.LIZIZ(creationData, str, application);
            InfiniOriginFramesUploader infiniOriginFramesUploader = new InfiniOriginFramesUploader();
            Application application2 = C2317371Fga.LIZ;
            Intrinsics.checkNotNullExpressionValue(application2, "application");
            infiniOriginFramesUploader.LIZ(application2, creationData, awemeDraft, str, 68);
            return;
        }
        new OriginFramesUploader().LIZ(C2317371Fga.LIZ, awemeDraft, creationData, str, "");
    }

    public final void afterImagesPublished(CreateBaseAwemeResponse createBaseAwemeResponse, CreationData creationData, AwemeDraft awemeDraft) {
        String creationId;
        EditContextModel editContextModel;
        C545560LLb.LIZJ.LIZ("ShortVideoPublishCallback afterImagesPublished");
        if (!CreationReviewerExtKt.Z(creationData)) {
            C2317371Fga.LJIJJ.getClass();
            AVAweme aVAwemeLambda$getAVConverter$4 = AVServiceProxyImpl.lambda$getAVConverter$4(createBaseAwemeResponse);
            if (aVAwemeLambda$getAVConverter$4 == null) {
                return;
            }
            String aid = aVAwemeLambda$getAVConverter$4.aid;
            Intrinsics.checkNotNullExpressionValue(aid, "aid");
            LIZ(awemeDraft, creationData, aid);
            C2268221DjV.LIZ().LJJLI().LJIIJJI(creationData.getEditContextModel().getCreationId());
            return;
        }
        PublishedEditHelper publishedEditHelper = PublishedEditHelper.LIZ;
        if (creationData != null && (editContextModel = creationData.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        String strLIZ = publishedEditHelper.LIZ(creationId);
        if (strLIZ == null) {
            strLIZ = "";
        }
        LIZ(awemeDraft, creationData, strLIZ);
        C2268221DjV.LIZ().LJJLI().LJIIJJI(creationData.getEditContextModel().getCreationId());
    }

    public final void afterSlidesPublished(CreateBaseAwemeResponse createBaseAwemeResponse, CreationData creationData, AwemeDraft awemeDraft) {
        int i;
        C545560LLb.LIZJ.LIZ("ShortVideoPublishCallback afterSlidesPublished");
        C2317371Fga.LJIJJ.getClass();
        AVAweme aVAwemeLambda$getAVConverter$4 = AVServiceProxyImpl.lambda$getAVConverter$4(createBaseAwemeResponse);
        if (aVAwemeLambda$getAVConverter$4 == null) {
            return;
        }
        InfiniOriginSoundUploader infiniOriginSoundUploader = new InfiniOriginSoundUploader();
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        String aid = aVAwemeLambda$getAVConverter$4.aid;
        Intrinsics.checkNotNullExpressionValue(aid, "aid");
        infiniOriginSoundUploader.LIZIZ(creationData, aid, application);
        InfiniOriginFramesUploader infiniOriginFramesUploader = new InfiniOriginFramesUploader();
        Application application2 = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application2, "application");
        String str = aVAwemeLambda$getAVConverter$4.aid;
        if (CreationReviewerExtKt.k0(creationData)) {
            i = 68;
        } else {
            i = 151;
        }
        infiniOriginFramesUploader.LIZ(application2, creationData, awemeDraft, str, i);
        InterfaceC744470T2c interfaceC744470T2cLJIIZILJ = C2268221DjV.LIZ().LJIIZILJ();
        String str2 = createBaseAwemeResponse.materialId;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String str4 = aVAwemeLambda$getAVConverter$4.aid;
        if (str4 != null) {
            str3 = str4;
        }
        interfaceC744470T2cLJIIZILJ.LJJJLL(str2, str3);
    }

    public static void LIZIZ(CreateBaseAwemeResponse createBaseAwemeResponse, CreationData creationData, Function0 function0) {
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        String aid;
        CreateAwemeResponse createAwemeResponse2;
        Aweme aweme2;
        List<ImageUrlStruct> list;
        ArrayList arrayList = new ArrayList();
        if (AVExternalServiceImpl.LIZ().abTestService().clipLocalVideoKeyOpt()) {
            if (!(createBaseAwemeResponse instanceof CreateAwemeResponse) || (createAwemeResponse2 = (CreateAwemeResponse) createBaseAwemeResponse) == null || (aweme2 = createAwemeResponse2.aweme) == null || (list = aweme2.images) == null) {
                return;
            }
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.getOrNull(creationData.getEditorData().getPackData(), i);
                if (((ImageUrlStruct) obj).video != null && infiniPackData != null && !TextUtils.isEmpty(C0TGL.LIZ(infiniPackData).getUploadTosKey()) && !TextUtils.isEmpty(C0TGL.LIZ(infiniPackData).getOutputPath())) {
                    arrayList.add(TuplesKt.to(C0TGL.LIZ(infiniPackData).getUploadTosKey(), C0TGL.LIZ(infiniPackData).getOutputPath()));
                }
                i = i2;
            }
        } else {
            for (InfiniPackData infiniPackData2 : creationData.getEditorData().getPackData()) {
                if (C0T7R.LIZ[infiniPackData2.getMode().ordinal()] == 1) {
                    UploadData.Image imageUploadData = infiniPackData2.getSyntheticData().getImageUploadData();
                    if (!TextUtils.isEmpty(imageUploadData.getUploadTosKey()) && !TextUtils.isEmpty(imageUploadData.getOutputPath())) {
                        arrayList.add(TuplesKt.to(imageUploadData.getUploadTosKey(), imageUploadData.getOutputPath()));
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            function0.invoke();
            return;
        }
        if ((createBaseAwemeResponse instanceof CreateAwemeResponse) && (createAwemeResponse = (CreateAwemeResponse) createBaseAwemeResponse) != null && (aweme = createAwemeResponse.aweme) != null && (aid = aweme.getAid()) != null) {
            LocalImageCache.LJIIIIZZ.LJIJI(aid, arrayList, function0);
        } else {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void afterVideoPublished(com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r20, com.ss.android.ugc.aweme.shortvideo.infini.CreationData r21, com.ss.android.ugc.aweme.draft.model.AwemeDraft r22) {
        /*
            Method dump skipped, instructions count: 547
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.wavepublish.infini.callbacks.InfiniPublishEndingTaskCallback.afterVideoPublished(com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse, com.ss.android.ugc.aweme.shortvideo.infini.CreationData, com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onStageUpdate(String stage, State state, PublishModel model, Object obj) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(model, "model");
        if (Intrinsics.areEqual(state, C0TLL.LIZ) && model.getPublishType() == 10) {
            LocalImageCache.LJIIIIZZ.LJFF();
        }
    }
}
