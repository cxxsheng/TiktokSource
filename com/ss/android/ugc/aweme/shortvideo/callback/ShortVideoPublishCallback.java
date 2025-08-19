package com.ss.android.ugc.aweme.shortvideo.callback;

import X.C0GHI;
import X.C0LC6;
import X.C0T61;
import X.C0T8M;
import X.C0TLL;
import X.C1301720jrz;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C422520Gal;
import X.C502410JgK;
import X.C519560KJb;
import X.C520050KKy;
import X.C528620KhV;
import X.C545560LLb;
import X.C745450T5w;
import X.C748050TFw;
import X.C749650TMa;
import X.C756580TfJ;
import X.InterfaceC427000Ghz;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ixigua.utility.url.UrlUtils;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.PublishFailedRecord;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.autoretry.AutoRetryMob;
import com.ss.android.ugc.aweme.cache.LocalImageCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.performanceopti.asynccompile.AsyncCompileController;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVAweme;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.CreateAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.OriginFramesUploader;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$6;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditDuetModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.EndResult;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishedEditHelper;
import com.ss.android.ugc.aweme.shortvideo.publish.State;
import com.ss.android.ugc.aweme.sticker.CustomizedPropInfo;
import com.ss.android.ugc.aweme.tools.draft.security.CreationXBizServiceImpl;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.publish.CustomizedPublishMob;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import com.ss.ugc.aweme.creative.UploadSaveModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS292S0300000_18;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class ShortVideoPublishCallback implements PublishCallback {
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public String getTag() {
        return "ShortVideoPublishCallback";
    }

    public final void onCancel() {
        C545560LLb.LIZJ.LJIIJ("ShortVideoPublishCallback onCancel");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1", f = "ShortVideoPublishCallback.kt", i = {1, 2}, l = {183, 393, 399}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$1", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ InterfaceC427000Ghz $draftService;
        public final /* synthetic */ String $queryKey;
        public final /* synthetic */ Function1<AwemeDraft, Unit> $run;
        public Object L$0;
        public Object L$1;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(String str, Function1<? super AwemeDraft, Unit> function1, InterfaceC427000Ghz interfaceC427000Ghz, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$queryKey = str;
            this.$run = function1;
            this.$draftService = interfaceC427000Ghz;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$queryKey, this.$run, this.$draftService, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r11.label
                r6 = 3
                r8 = 2
                r10 = 1
                r4 = 0
                if (r0 == 0) goto L18
                if (r0 == r10) goto L45
                if (r0 == r8) goto L72
                if (r0 != r6) goto L95
                kotlin.ResultKt.throwOnFailure(r12)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r12)
                X.0Tsv r0 = X.C2268221DjV.LIZ()
                r0.LJJLIIIJL()
                java.lang.String r9 = r11.$queryKey
                kotlin.jvm.functions.Function1<com.ss.android.ugc.aweme.draft.model.AwemeDraft, kotlin.Unit> r3 = r11.$run
                X.0Ghz r7 = r11.$draftService
                com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r2 = X.C0GGK.LIZIZ
                com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH
                r0 = 337(0x151, float:4.72E-43)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
                com.ss.android.ugc.aweme.services.external.draft.model.InvisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.invisibleSave(r1, r0)
                r11.L$0 = r3
                r11.L$1 = r7
                r11.label = r10
                java.lang.Object r9 = r2.mo962updateDraft0E7RQCE(r9, r0, r11)
                if (r9 != r5) goto L56
                return r5
            L45:
                java.lang.Object r7 = r11.L$1
                X.0Ghz r7 = (X.InterfaceC427000Ghz) r7
                java.lang.Object r3 = r11.L$0
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                kotlin.ResultKt.throwOnFailure(r12)
                kotlin.Result r12 = (kotlin.Result) r12
                java.lang.Object r9 = r12.m1875unboximpl()
            L56:
                kotlinx.coroutines.android.HandlerDispatcher r1 = X.C0MDO.LIZ
                boolean r0 = kotlin.Result.m1872isFailureimpl(r9)
                if (r0 != 0) goto L7b
                if (r9 == 0) goto L7b
                com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onComplete$1
                r0.<init>(r9, r4, r3, r7)
                r11.L$0 = r3
                r11.L$1 = r9
                r11.label = r8
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r1, r0, r11)
                if (r0 != r5) goto L7b
                return r5
            L72:
                java.lang.Object r9 = r11.L$1
                java.lang.Object r3 = r11.L$0
                kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
                kotlin.ResultKt.throwOnFailure(r12)
            L7b:
                kotlinx.coroutines.android.HandlerDispatcher r2 = X.C0MDO.LIZ
                java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r9)
                if (r1 == 0) goto L15
                com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback$queryDraftAsync$1$invokeSuspend$lambda$2$$inlined$onError$1
                r0.<init>(r1, r4, r3)
                r11.L$0 = r9
                r11.L$1 = r4
                r11.label = r6
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r0, r11)
                if (r0 != r5) goto L15
                return r5
            L95:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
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

    public final void queryDraftAsync(VideoPublishEditModel videoPublishEditModel, final Function1<? super AwemeDraft, Unit> function1) {
        C2317371Fga.LJJIII.LJJIIZ();
        final DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
        final String draftPrimaryKey = videoPublishEditModel.getDraftPrimaryKey();
        if (draftPrimaryKey == null && (draftPrimaryKey = videoPublishEditModel.getEditContextModel().getCreationId()) == null) {
            draftPrimaryKey = "";
        }
        if (!C416000GCt.LIZ()) {
            C756580TfJ.LIZ.execute(new Runnable() { // from class: com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback.queryDraftAsync.2
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [T, com.ss.android.ugc.aweme.draft.model.AwemeDraft] */
                @Override // java.lang.Runnable
                public final void run() {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    if (!TextUtils.isEmpty(draftPrimaryKey)) {
                        ?? QueryDraft = draftServiceOld.queryDraft(draftPrimaryKey);
                        objectRef.element = QueryDraft;
                        if (QueryDraft != 0) {
                            QueryDraft.LLLLLLZ(41);
                            draftServiceOld.LJ(DraftSaveFrom.PUBLISH.getUniqueCode(), DraftVisibility.INVISIBLE, (AwemeDraft) objectRef.element);
                        }
                    }
                    C1301720jrz.LIZIZ(new ALambdaS529S0200000_4(function1, (Function1<? super AwemeDraft, Unit>) objectRef, (Ref.ObjectRef<AwemeDraft>) 97));
                    if (objectRef.element != 0) {
                        draftServiceOld.getDataWatcher().notifyDraftDelete(CollectionsKt__CollectionsJVMKt.listOf(objectRef.element), true);
                    }
                }
            });
        } else {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C756580TfJ.LIZIZ, null, new AnonymousClass1(draftPrimaryKey, function1, draftServiceOld, null), 2, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback
    public void onFinish(EndResult result, PublishModel model) {
        String strLJJIJIIJI;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(model, "model");
        PublishCallback.DefaultImpls.onFinish(this, result, model);
        if (result instanceof C502410JgK) {
            onSuccess(((C502410JgK) result).LIZ, model);
        } else if (result instanceof C520050KKy) {
            onError((C520050KKy) result, model);
        } else if (result instanceof C519560KJb) {
            onCancel();
            AwemeDraft draft = model.getDraft();
            if (draft != null && (strLJJIJIIJI = draft.LJJIJIIJI()) != null && !PublishScheduler.getPublishingDraftKey().contains(strLJJIJIIJI) && model.getPrePublishType() == 0) {
                PublishExtKt.LJI(strLJJIJIIJI);
            }
        } else {
            throw new NoWhenBranchMatchedException();
        }
        C528620KhV.LIZ(result, model);
    }

    public final void onError(C520050KKy result, PublishModel publishModel) {
        String customEventName;
        VideoPublishEditModel videoPublishEditModel;
        VideoPublishEditModel videoPublishEditModel2;
        EditDuetModel editDuetModel;
        Integer materialMediaType;
        VideoPublishEditModel videoPublishEditModel3;
        Creation creation;
        PublishComposer publish;
        Map<String, CustomizedPublishMob> customizedPublishMob;
        CustomizedPublishMob customizedPublishMob2;
        Map<String, String> additionalMobParams;
        VideoPublishEditModel videoPublishEditModel4;
        Creation creation2;
        PublishComposer publish2;
        Map<String, CustomizedPublishMob> customizedPublishMob3;
        CustomizedPublishMob customizedPublishMob4;
        int i;
        int i2;
        BizData bizData;
        Map<String, String> coreTrackParams;
        String str;
        int i3;
        String str2;
        Unit unit;
        Map<String, String> passthoughMobParams;
        Map<String, String> publishTrackJson;
        Map<String, String> passthoughMobParams2;
        String shootEnterFrom;
        String enterMethod;
        String sourcePath;
        List<CanvasSegment> sourceInfo;
        CanvasSegment canvasSegment;
        String strLJJIJIIJI;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        C748050TFw.LIZ.LJIJI(result.LIZ.LIZ);
        C545560LLb.LIZJ.LJIIJ("ShortVideoPublishCallback onError");
        C2268221DjV.LIZ().LJJLI().LJIIJJI(publishModel.getCreationId());
        AwemeDraft draft = publishModel.getDraft();
        if (draft != null && (strLJJIJIIJI = draft.LJJIJIIJI()) != null) {
            PublishExtKt.LJIIIIZZ(strLJJIJIIJI);
        }
        final EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        AutoRetryMob.LJ(result, eventMapBuilderNewBuilder);
        String str3 = "";
        TrackExtKt$asTrackingContext$6 trackExtKt$asTrackingContext$6LJI = null;
        if (publishModel.getEditModel() instanceof VideoPublishEditModel) {
            BaseShortVideoContext editModel = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            VideoPublishEditModel videoPublishEditModel5 = (VideoPublishEditModel) editModel;
            String creationId = videoPublishEditModel5.getEditContextModel().getCreationId();
            if (creationId != null) {
                str3 = creationId;
            }
            eventMapBuilderNewBuilder.appendParam("creation_id", str3);
            BaseShortVideoContext editModel2 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            eventMapBuilderNewBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL((VideoPublishEditModel) editModel2));
            BaseShortVideoContext editModel3 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            eventMapBuilderNewBuilder.appendParam("shoot_way", editModel3.getEditReportModel().getShootWay());
            BaseShortVideoContext editModel4 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            eventMapBuilderNewBuilder.appendParam("is_republish", ((VideoPublishEditModel) editModel4).isRetryPublish ? 1 : 0);
            BaseShortVideoContext editModel5 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            if (editModel5.getEditReportModel().getDraftId() > 0) {
                i = 1;
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_from_draft", i);
            BaseShortVideoContext editModel6 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel6, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ((VideoPublishEditModel) editModel6));
            BaseShortVideoContext editModel7 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel7, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            if (((VideoPublishEditModel) editModel7).multiEditVideoRecordData != null) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_multi_content", i2);
            eventMapBuilderNewBuilder.appendParam("app_background", ActivityStack.isAppBackGround() ? 1 : 0);
            C745450T5w.LIZIZ(publishModel.getEditModel());
            eventMapBuilderNewBuilder.appendParam("publish_preview", Boolean.FALSE);
            BaseShortVideoContext editModel8 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            eventMapBuilderNewBuilder.appendParam("prop_list", ((VideoPublishEditModel) editModel8).getStickers());
            try {
                boolean zAreEqual = Intrinsics.areEqual("share", videoPublishEditModel5.getEditReportModel().getContentType());
                if (zAreEqual) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                eventMapBuilderNewBuilder.appendParam("is_share_post", i3);
                if (zAreEqual) {
                    eventMapBuilderNewBuilder.appendParam("share_from_key", VideoPublishEditModelExtKt.LJJJJL(videoPublishEditModel5));
                    eventMapBuilderNewBuilder.appendParam("share_from_type", VideoPublishEditModelExtKt.LJJJJLI(videoPublishEditModel5));
                    EditReportModel editReportModel = videoPublishEditModel5.getEditReportModel();
                    if (editReportModel != null) {
                        shootEnterFrom = editReportModel.getShootEnterFrom();
                    } else {
                        shootEnterFrom = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("shoot_enter_from", shootEnterFrom);
                    EditReportModel editReportModel2 = videoPublishEditModel5.getEditReportModel();
                    if (editReportModel2 != null) {
                        enterMethod = editReportModel2.getEnterMethod();
                    } else {
                        enterMethod = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("share_enter_method", enterMethod);
                    CanvasVideoData canvasVideoData = videoPublishEditModel5.canvasVideoData;
                    if (canvasVideoData != null && (sourceInfo = canvasVideoData.getSourceInfo()) != null && (canvasSegment = (CanvasSegment) CollectionsKt___CollectionsKt.firstOrNull((List) sourceInfo)) != null) {
                        sourcePath = canvasSegment.getSourcePath();
                    } else {
                        sourcePath = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("is_edit_stream", Boolean.valueOf(UrlUtils.isHttpUrl(sourcePath)));
                }
                eventMapBuilderNewBuilder.appendParam("mv_id", MobUtilsKt.LJJJJZI(videoPublishEditModel5));
                String str4 = "0";
                if (!VideoPublishEditModelExtKt.LJLIIIL(videoPublishEditModel5)) {
                    str2 = "0";
                } else {
                    str2 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_share_use_lynx", str2);
                if (VideoPublishEditModelExtKt.LJJZ(videoPublishEditModel5)) {
                    str4 = ProfileManager.VERSION;
                }
                eventMapBuilderNewBuilder.appendParam("is_non_compile_share", str4);
                EditReportModel editReportModel3 = publishModel.getEditModel().getEditReportModel();
                if (editReportModel3 != null && (passthoughMobParams2 = editReportModel3.getPassthoughMobParams()) != null) {
                    for (Map.Entry<String, String> entry : passthoughMobParams2.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                    }
                }
                EditReportModel editReportModel4 = publishModel.getEditModel().getEditReportModel();
                if (editReportModel4 != null && (publishTrackJson = editReportModel4.getPublishTrackJson()) != null) {
                    for (Map.Entry<String, String> entry2 : publishTrackJson.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                    }
                }
                EditReportModel editReportModel5 = publishModel.getEditModel().getEditReportModel();
                if (editReportModel5 != null && (passthoughMobParams = editReportModel5.getPassthoughMobParams()) != null) {
                    for (Map.Entry<String, String> entry3 : passthoughMobParams.entrySet()) {
                        eventMapBuilderNewBuilder.appendParam(entry3.getKey(), entry3.getValue());
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.cal1.sho122", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            try {
                C2268221DjV.LIZ().LJIJ();
                CreationXBizServiceImpl creationXBizServiceImpl = CreationXBizServiceImpl.LIZ;
                if (str3.length() > 0) {
                    str = str3;
                } else {
                    str = null;
                }
                String str5 = "none";
                if (str == null) {
                    str = "none";
                }
                String shootWay = videoPublishEditModel5.getEditReportModel().getShootWay();
                if (shootWay != null) {
                    str5 = shootWay;
                }
                String json = GsonUtil.toJson(eventMapBuilderNewBuilder.builder());
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                creationXBizServiceImpl.LIZIZ(new C0T8M(str, str5, "publish_fail", json));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.cal1.sho122", "oer", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            Creation creation3 = videoPublishEditModel5.getCreation();
            if (creation3 != null && (bizData = creation3.getBizData()) != null && (coreTrackParams = bizData.getCoreTrackParams()) != null) {
                for (Map.Entry<String, String> entry4 : coreTrackParams.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry4.getKey(), entry4.getValue());
                }
            }
        }
        BaseShortVideoContext editModel9 = publishModel.getEditModel();
        if ((editModel9 instanceof VideoPublishEditModel) && (videoPublishEditModel4 = (VideoPublishEditModel) editModel9) != null && (creation2 = videoPublishEditModel4.getCreation()) != null && (publish2 = creation2.getPublish()) != null && (customizedPublishMob3 = publish2.getCustomizedPublishMob()) != null && (customizedPublishMob4 = customizedPublishMob3.get("publish_fail")) != null) {
            customEventName = customizedPublishMob4.getCustomEventName();
        } else {
            customEventName = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(customEventName) || customEventName == null) {
            customEventName = "publish_fail";
        }
        BaseShortVideoContext editModel10 = publishModel.getEditModel();
        if ((editModel10 instanceof VideoPublishEditModel) && (videoPublishEditModel3 = (VideoPublishEditModel) editModel10) != null && (creation = videoPublishEditModel3.getCreation()) != null && (publish = creation.getPublish()) != null && (customizedPublishMob = publish.getCustomizedPublishMob()) != null && (customizedPublishMob2 = customizedPublishMob.get("publish_fail")) != null && (additionalMobParams = customizedPublishMob2.getAdditionalMobParams()) != null) {
            for (Map.Entry<String, String> entry5 : additionalMobParams.entrySet()) {
                if (!eventMapBuilderNewBuilder.builder().containsKey(entry5.getKey())) {
                    eventMapBuilderNewBuilder.appendParam(entry5.getKey(), entry5.getValue());
                }
            }
        }
        BaseShortVideoContext editModel11 = publishModel.getEditModel();
        if ((editModel11 instanceof VideoPublishEditModel) && (videoPublishEditModel2 = (VideoPublishEditModel) editModel11) != null && (editDuetModel = videoPublishEditModel2.getEditDuetModel()) != null && (materialMediaType = editDuetModel.getMaterialMediaType()) != null && materialMediaType.intValue() != -1) {
            eventMapBuilderNewBuilder.appendParam("duet_from_type", materialMediaType.intValue());
        }
        BaseShortVideoContext editModel12 = publishModel.getEditModel();
        if ((editModel12 instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) editModel12) != null) {
            trackExtKt$asTrackingContext$6LJI = C0T61.LJI(videoPublishEditModel);
        }
        CreativeMonitorExperiment.LJFF(customEventName, trackExtKt$asTrackingContext$6LJI, new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback.onError.8
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
                return Unit.INSTANCE;
            }
        });
        C0LC6 c0lc6 = result.LIZ;
        C748050TFw.LJIJ(new PublishFailedRecord(str3, c0lc6.LIZIZ, c0lc6.LIZJ, c0lc6.LIZ, false));
    }

    public final void onSuccess(CreateBaseAwemeResponse response, PublishModel publishModel) {
        UploadSaveModel saveModel;
        String localFinalPath;
        VideoPublishEditModel videoPublishEditModel;
        String string;
        CreateAwemeResponse createAwemeResponse;
        Aweme aweme;
        VideoPublishEditModel videoPublishEditModel2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(publishModel, "publishModel");
        C545560LLb c545560LLb = C545560LLb.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShortVideoPublishCallback onSuccess hash=");
        sb.append(hashCode());
        sb.append("\n ");
        sb.append(Log.getStackTraceString(new Throwable()));
        c545560LLb.LJIIJ(StringBuilderCache.release(sb));
        C748050TFw.LIZ.LJIJI("0");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("args is ");
        sb2.append(publishModel.getEditModel());
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb2));
        CustomizedPropInfo customizedPropInfo = null;
        if (publishModel.getPublishType() == 0) {
            BaseShortVideoContext editModel = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            VideoPublishEditModel videoPublishEditModel3 = (VideoPublishEditModel) editModel;
            localFinalPath = videoPublishEditModel3.getLocalFinalPath();
            saveModel = videoPublishEditModel3.getPublishModel().getSaveModel();
        } else {
            saveModel = null;
            localFinalPath = null;
        }
        if (publishModel.getEditModel() instanceof VideoPublishEditModel) {
            BaseShortVideoContext editModel2 = publishModel.getEditModel();
            Intrinsics.checkNotNull(editModel2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
            if (Intrinsics.areEqual(((VideoPublishEditModel) editModel2).aiUploadEntrance, "mv_tab_ai_upload")) {
                Keva.getRepo("tools_combine_mv_keva_repo").storeBoolean("published_one_key_mv", true);
            }
        }
        if (TextUtils.isEmpty(localFinalPath)) {
            AsyncCompileController.LJII("localFinalPath null on checkSaveLocal");
        } else {
            response.setSaveModel(saveModel);
            AsyncCompileController.LJII("clear watermark dir old");
        }
        PublishedEditHelper.LIZ.getClass();
        PublishedEditHelper.LJ(response, publishModel);
        int publishType = publishModel.getPublishType();
        if (publishType != 0) {
            if (publishType != 10) {
                if (publishType != 11) {
                    ALog.e("ShortVideoPublishCallback", "unknown video type");
                } else {
                    BaseShortVideoContext editModel3 = publishModel.getEditModel();
                    if ((editModel3 instanceof VideoPublishEditModel) && (videoPublishEditModel2 = (VideoPublishEditModel) editModel3) != null) {
                        if (videoPublishEditModel2.isEditAwemeMode()) {
                            Task.callInBackground(new Callable() { // from class: X.02RF
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    try {
                                        File file = new File(C749750TMk.LJFF());
                                        File[] fileArrListFiles = file.listFiles();
                                        Intrinsics.checkNotNullExpressionValue(fileArrListFiles, "listFiles(...)");
                                        for (File file2 : fileArrListFiles) {
                                            if (file2.isFile()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                            }
                                        }
                                        return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.ui.upd.EditAwemeUtilsKt$cleanEditAwemeFiles$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        return Unit.INSTANCE;
                                    }
                                }
                            });
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ShortVideoPublishCallback [onSuccess]: editAweme creationId = ");
                        sb3.append(videoPublishEditModel2.getEditContextModel().getCreationId());
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                    } else {
                        return;
                    }
                }
            } else {
                ALambdaS292S0300000_18 aLambdaS292S0300000_18 = new ALambdaS292S0300000_18(publishModel, this, response, 2);
                List<Pair<String, String>> localImages = publishModel.getLocalImages();
                if (localImages != null && (!localImages.isEmpty())) {
                    if (!(response instanceof CreateAwemeResponse) || (createAwemeResponse = (CreateAwemeResponse) response) == null || (aweme = createAwemeResponse.aweme) == null || (string = aweme.getAid()) == null) {
                        string = UUID.randomUUID().toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    }
                    LocalImageCache.LJIIIIZZ.LJIJI(string, localImages, new ALambdaS849S0100000_18(aLambdaS292S0300000_18, (Function0<Unit>) 41));
                } else {
                    aLambdaS292S0300000_18.invoke();
                }
            }
        } else {
            BaseShortVideoContext editModel4 = publishModel.getEditModel();
            if ((editModel4 instanceof VideoPublishEditModel) && (videoPublishEditModel = (VideoPublishEditModel) editModel4) != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("ShortVideoPublishCallback [onSuccess]: video creationId = ");
                sb4.append(videoPublishEditModel.getEditContextModel().getCreationId());
                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                queryDraftAsync(videoPublishEditModel, new ALambdaS241S0300000_18(this, response, videoPublishEditModel, 21));
            } else {
                return;
            }
        }
        if (!(publishModel.getEditModel() instanceof VideoPublishEditModel)) {
            return;
        }
        BaseShortVideoContext editModel5 = publishModel.getEditModel();
        Intrinsics.checkNotNull(editModel5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel");
        VideoPublishEditModel videoPublishEditModel4 = (VideoPublishEditModel) editModel5;
        String draftPrimaryKey = videoPublishEditModel4.getDraftPrimaryKey();
        C749650TMa.LIZ.getClass();
        if (Intrinsics.areEqual(draftPrimaryKey, C749650TMa.LJFF())) {
            C749650TMa.LJIIJ("");
        }
        ArrayList<CustomizedPropInfo> arrayList = videoPublishEditModel4.mCustomizedPropInfo;
        if (arrayList != null) {
            Iterator<CustomizedPropInfo> it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                CustomizedPropInfo next = it.next();
                CustomizedPropInfo customizedPropInfo2 = next;
                if (customizedPropInfo2 != null && customizedPropInfo2.getCustomizedPropId() != null && customizedPropInfo2.getTemplatePropId() != null && customizedPropInfo2.getCustomizedPropPath() != null) {
                    customizedPropInfo = next;
                    break;
                }
            }
            CustomizedPropInfo customizedPropInfo3 = customizedPropInfo;
            if (customizedPropInfo3 != null) {
                String customizedPropId = customizedPropInfo3.getCustomizedPropId();
                Intrinsics.checkNotNull(customizedPropId);
                String templatePropId = customizedPropInfo3.getTemplatePropId();
                Intrinsics.checkNotNull(templatePropId);
                String customizedPropPath = customizedPropInfo3.getCustomizedPropPath();
                Intrinsics.checkNotNull(customizedPropPath);
                C422520Gal.LIZIZ(videoPublishEditModel4, customizedPropId, templatePropId, customizedPropPath, customizedPropInfo3.getCustomizedPropIconPath());
            }
        }
        C748050TFw c748050TFw = C748050TFw.LIZ;
        String creationId = publishModel.getCreationId();
        if (creationId != null) {
            C748050TFw.LIZIZ.erase(creationId);
        }
        C748050TFw.LJIIJJI(publishModel.getCreationId());
    }

    public final void handleAfterImagePublished(CreateBaseAwemeResponse createBaseAwemeResponse, VideoPublishEditModel videoPublishEditModel, AwemeDraft awemeDraft) {
        C2317371Fga.LJIJJ.getClass();
        AVAweme aVAwemeLambda$getAVConverter$4 = AVServiceProxyImpl.lambda$getAVConverter$4(createBaseAwemeResponse);
        if (aVAwemeLambda$getAVConverter$4 == null) {
            return;
        }
        new OriginFramesUploader().LIZ(C2317371Fga.LIZ, awemeDraft, videoPublishEditModel, aVAwemeLambda$getAVConverter$4.aid, "");
        C2268221DjV.LIZ().LJJLI().LJIIJJI(videoPublishEditModel.getEditContextModel().getCreationId());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handleAfterVideoPublished(com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse r14, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r15, com.ss.android.ugc.aweme.draft.model.AwemeDraft r16) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.callback.ShortVideoPublishCallback.handleAfterVideoPublished(com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, com.ss.android.ugc.aweme.draft.model.AwemeDraft):void");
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
