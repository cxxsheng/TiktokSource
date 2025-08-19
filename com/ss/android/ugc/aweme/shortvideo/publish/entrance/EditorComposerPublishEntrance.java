package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0GHI;
import X.C0GUX;
import X.C0TEP;
import X.C1G59;
import X.C20786516Fo;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C426320Ggt;
import X.C701690RXo;
import X.C749650TMa;
import X.C756580TfJ;
import X.InterfaceC746200T8t;
import android.app.Activity;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.main.MainActivity;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.scheduler.PublishScheduler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.ICallbackService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditGameModel;
import com.ss.android.ugc.aweme.shortvideo.mob.PublishMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.RealStartPublishServiceFrom;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.creation.BizData;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS29S0102000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes11.dex */
public final class EditorComposerPublishEntrance extends BasePublishEntrance {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public final Function1<String, Unit> LJI;

    public final void LIZ() {
        C2317371Fga.LJJIII.LJLJL().LIZJ().LJ(getDraft());
        C2317371Fga.LJJIII.LJLJL().LIZJ().LIZ(getContext(), getDraft());
        new SavePhotoStickerManager(getContext(), new C0GUX(getContext(), getModel())).LIZ(getDraft());
        if (this.LIZ) {
            for (AwemeDraft awemeDraft : getDraftList()) {
                if (!TextUtils.equals(getDraft().LJJIII(), awemeDraft.LJJIII())) {
                    if (C416000GCt.LIZ()) {
                        GlobalScope globalScope = GlobalScope.INSTANCE;
                        C2268221DjV.LIZ().LJJIIZ();
                        DraftServiceOld draftServiceOld = DraftServiceOld.LIZ;
                        BuildersKt__Builders_commonKt.launch$default(globalScope, C756580TfJ.LIZIZ, null, new EditorComposerPublishEntrance$onSaveDraftSuccess$1(awemeDraft, null), 2, null);
                    } else {
                        C2317371Fga.LJJIII.LJJIIZ();
                        DraftServiceOld.LIZ.LIZ(DraftSaveFrom.PUBLISH, awemeDraft, false, null);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public final void toMainActivity() {
        boolean z;
        BizData bizData;
        Callback callback;
        PublishCallback publishCallback;
        PublishCallback publishCallback2;
        BizDataCompat bizDataCompat;
        FragmentActivity fragmentActivity;
        FragmentActivity context = getContext();
        String callbackBusinessId = null;
        if (context.isFinishing()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                context = fragmentActivity;
            } else {
                C1G59.LJIILIIL(C0GHI.LIZIZ, "curActivity is not FragmentActivity");
            }
        }
        ((C20786516Fo) C2317371Fga.LIZJ).LJIIIZ(context, getModel().getStickers());
        RuntimeBehaviorManager.LIZIZ();
        if (!getModel().isQuickShareToStoryPublish()) {
            C701690RXo.LJ().LJI(null, false);
        }
        PublishMob.LJIJJ(getModel());
        PublishMob.LJJ(getModel());
        String strLJJIIZI = this.LJ;
        if (strLJJIIZI == null || strLJJIIZI.length() == 0) {
            strLJJIIZI = VideoPublishEditModelExtKt.LJJIIZI(getModel());
        }
        PublishMob.LJJIJ(getContext(), new C0TEP(getModel(), null).LIZ(), strLJJIIZI, false, new ALambdaS902S0100000_18(this, 174));
        C749650TMa c749650TMa = C749650TMa.LIZ;
        RealStartPublishServiceFrom realStartPublishServiceFrom = RealStartPublishServiceFrom.OUTER;
        InterfaceC746200T8t interfaceC746200T8tLIZ = PublishExtKt.LIZ(getModel());
        interfaceC746200T8tLIZ.LIZJ(false, 0, false, !this.LIZLLL, getModel().isImageEditMode());
        MicroAppModel microAppModel = getModel().microAppModel;
        int taskId = context.getTaskId();
        AVMusic aVMusic = getModel().miniAppShareBgm;
        int i = getModel().miniAppShareBgmStatusCode;
        EditGameModel editGameModel = getModel().getEditGameModel();
        Intrinsics.checkNotNullExpressionValue(editGameModel, "getEditGameModel(...)");
        interfaceC746200T8tLIZ.LIZLLL(microAppModel, taskId, aVMusic, i, editGameModel);
        Bundle bundleBuild = interfaceC746200T8tLIZ.build();
        List<AwemeDraft> publishDraftList = getPublishDraftList();
        c749650TMa.getClass();
        C1G59.LJIILIIL(C0GHI.LIZIZ, "PublishServiceImpl startPublish publish");
        String strLJIIIIZZ = C749650TMa.LJIIIIZZ(realStartPublishServiceFrom, context, bundleBuild, null, publishDraftList);
        if (strLJIIIIZZ != null) {
            z = true;
        } else {
            z = false;
        }
        C749650TMa.LJIIIZ(bundleBuild, strLJIIIIZZ, z);
        ICallbackService iCallbackServiceCallbackService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService().callbackService();
        Creation creation = getModel().getCreation();
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null) {
            callbackBusinessId = bizDataCompat.getCallbackBusinessId();
        }
        Callback callback2 = iCallbackServiceCallbackService.getCallback(callbackBusinessId);
        if (callback2 != null && (publishCallback2 = callback2.getPublishCallback()) != null) {
            Intrinsics.checkNotNull(strLJIIIIZZ);
            PublishScheduler.addCallback(publishCallback2, strLJIIIIZZ);
        }
        Creation creation2 = getModel().getCreation();
        if (creation2 != null && (callback = creation2.getCallback()) != null && (publishCallback = callback.getPublishCallback()) != null) {
            Intrinsics.checkNotNull(strLJIIIIZZ);
            PublishScheduler.addCallback(publishCallback, strLJIIIIZZ);
        }
        Function1<String, Unit> function1 = this.LJI;
        if (function1 != null) {
            function1.invoke(strLJIIIIZZ);
        }
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(getModel().getEditContextModel().getCreationId(), getModel().getEditReportModel().getEnterFrom(), getModel().getEditReportModel().getShootWay(), getModel().getCommerceModel(), getModel().microAppModel, getModel().getPOIModel(), getModel().getEditReportModel().getNonCommerceAnchor(), "publish_story");
        if (getModel().isSaveLocal()) {
            Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(getModel());
            CreativeMonitorExperiment.LJII("download", new ALambdaS29S0102000_17(this, pairLJJLIIIJ.getFirst().intValue(), pairLJJLIIIJ.getSecond().intValue(), 0));
        }
        AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService().getClass();
        MainActivity.class.isInstance(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x02e7  */
    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void realPublish() throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance.realPublish():void");
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance$saveDraftBeforePublish$1", f = "EditorComposerPublishEntrance.kt", i = {1, 2}, l = {111, 343, 349}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance$saveDraftBeforePublish$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Runnable $onFinish;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Runnable runnable, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onFinish = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return EditorComposerPublishEntrance.this.new AnonymousClass1(this.$onFinish, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0077  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r7 = 3
                r8 = 2
                r4 = 1
                r5 = 0
                if (r0 == 0) goto L18
                if (r0 == r4) goto L41
                if (r0 == r8) goto L68
                if (r0 != r7) goto L87
                kotlin.ResultKt.throwOnFailure(r10)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r10)
                X.0Tsv r0 = X.C2268221DjV.LIZ()
                r0.LJJLIIIJL()
                com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r3 = X.C0GGK.LIZIZ
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance r0 = com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance.this
                com.ss.android.ugc.aweme.draft.model.AwemeDraft r2 = r0.getDraft()
                com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r1 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH
                r0 = 371(0x173, float:5.2E-43)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = kotlin.jvm.internal.AFLambdaS362S0000000_9.get$arr$(r0)
                kotlin.jvm.internal.AFLambdaS362S0000000_9 r0 = (kotlin.jvm.internal.AFLambdaS362S0000000_9) r0
                com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r1, r0)
                r9.label = r4
                java.lang.Object r4 = r3.mo961updateDraft0E7RQCE(r2, r0, r9)
                if (r4 != r6) goto L4a
                return r6
            L41:
                kotlin.ResultKt.throwOnFailure(r10)
                kotlin.Result r10 = (kotlin.Result) r10
                java.lang.Object r4 = r10.m1875unboximpl()
            L4a:
                kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance r2 = com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance.this
                java.lang.Runnable r1 = r9.$onFinish
                boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
                if (r0 != 0) goto L6d
                if (r4 == 0) goto L6d
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onComplete$1
                r0.<init>(r4, r5, r2, r1)
                r9.L$0 = r4
                r9.label = r8
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r9)
                if (r0 != r6) goto L6d
                return r6
            L68:
                java.lang.Object r4 = r9.L$0
                kotlin.ResultKt.throwOnFailure(r10)
            L6d:
                kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDO.LIZ
                java.lang.Runnable r2 = r9.$onFinish
                java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r4)
                if (r1 == 0) goto L15
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance$saveDraftBeforePublish$1$invokeSuspend$$inlined$onError$1
                r0.<init>(r1, r5, r2)
                r9.L$0 = r4
                r9.label = r7
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r9)
                if (r0 != r6) goto L15
                return r6
            L87:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.entrance.EditorComposerPublishEntrance.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance
    public final void saveDraftBeforePublish(final Runnable onFinish, Runnable runnable, String str) {
        String strLJJIIZI;
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasePublishEntrance [saveDraftBeforePublish]: creation id = ");
        sb.append(getModel().getEditContextModel().getCreationId());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (TextUtils.isEmpty(this.LJ)) {
            strLJJIIZI = VideoPublishEditModelExtKt.LJJIIZI(getModel());
        } else {
            strLJJIIZI = this.LJ;
            if (strLJJIIZI == null) {
                strLJJIIZI = "";
            }
        }
        getModel().getEditReportModel().setEnterFrom(strLJJIIZI);
        getModel().getEditReportModel().setShootPreviousTab(C2317371Fga.LJJIII.getShootMobService().getShootPreviousTab());
        setDraft(PublishExtKt.LIZIZ(getModel(), "to_publish"));
        getDraftList().add(getDraft());
        transformDraftIfNeed();
        C749650TMa c749650TMa = C749650TMa.LIZ;
        String strLJJIJIIJI = getDraft().LJJIJIIJI();
        c749650TMa.getClass();
        C749650TMa.LJIIJ(strLJJIJIIJI);
        if (!this.LIZ) {
            LIZ();
            onFinish.run();
        } else {
            if (!C416000GCt.LIZ()) {
                C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.PUBLISH, getDraft(), getModel(), DraftVisibility.VISIBLE);
                C2268221DjV.LIZ().LJJIIZ();
                DraftServiceOld.LIZ.LJIJJLI(false, c426320Ggt, new IDraftSaveCallback() { // from class: X.09BS
                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveSuccess() {
                        this.LIZ.LIZ();
                        onFinish.run();
                    }

                    @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                    public final void onDraftSaveFailed(String str2) {
                        onFinish.run();
                    }
                });
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AnonymousClass1(onFinish, null), 2, null);
        }
    }

    public /* synthetic */ EditorComposerPublishEntrance(FragmentActivity fragmentActivity, VideoPublishEditModel videoPublishEditModel, boolean z, boolean z2, boolean z3, boolean z4, String str, Function1 function1) {
        this(fragmentActivity, videoPublishEditModel, z, z2, z3, z4, str, null, function1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public EditorComposerPublishEntrance(FragmentActivity context, VideoPublishEditModel model, boolean z, boolean z2, boolean z3, boolean z4, String str, Boolean bool, Function1<? super String, Unit> function1) {
        super(context, model);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = z4;
        this.LJ = str;
        this.LJFF = bool;
        this.LJI = function1;
    }
}
