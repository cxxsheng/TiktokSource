package com.ss.android.ugc.aweme.shortvideo.publish.entrance;

import X.C0TH2;
import X.C2201991Azy;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C416000GCt;
import X.C426320Ggt;
import X.C749650TMa;
import X.InterfaceC744470T2c;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.core.DraftScope;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishExtKt;
import com.ss.android.ugc.aweme.shortvideo.publish.SavePhotoStickerManager;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import dmt.av.video.router.CreativeRouterBlockManager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes11.dex */
public abstract class BasePublishEntrance {
    public final FragmentActivity context;
    public AwemeDraft draft;
    public final List<AwemeDraft> draftList;
    public final VideoPublishEditModel model;
    public AwemeDraft transformDraft;
    public final List<AwemeDraft> transformDraftList;

    public abstract void realPublish();

    public abstract void toMainActivity();

    public final FragmentActivity getContext() {
        return this.context;
    }

    public final List<AwemeDraft> getDraftList() {
        return this.draftList;
    }

    public final VideoPublishEditModel getModel() {
        return this.model;
    }

    public final AwemeDraft getTransformDraft() {
        return this.transformDraft;
    }

    public final List<AwemeDraft> getTransformDraftList() {
        return this.transformDraftList;
    }

    public final AwemeDraft getDraft() {
        AwemeDraft awemeDraft = this.draft;
        if (awemeDraft != null) {
            return awemeDraft;
        }
        Intrinsics.throwUninitializedPropertyAccessException("draft");
        return null;
    }

    public final AwemeDraft getPublishDraft() {
        AwemeDraft awemeDraft = this.transformDraft;
        if (awemeDraft == null) {
            return getDraft();
        }
        Intrinsics.checkNotNull(awemeDraft);
        return awemeDraft;
    }

    public final List<AwemeDraft> getPublishDraftList() {
        List<AwemeDraft> list = this.transformDraftList;
        if (list != null && !list.isEmpty()) {
            return this.transformDraftList;
        }
        return this.draftList;
    }

    private final void processModelBeforePublish() {
        if (this.model.canvasVideoData != null && C2268221DjV.LIZ().LJIIZILJ().LJJJJ(this.model, false)) {
            C2268221DjV.LIZ().LJIIZILJ().LJJJJI(this.context, this.model);
        }
    }

    public final void transformDraftIfNeed() {
        if (C2268221DjV.LIZ().LJIIZILJ().LJJJJ(this.model, false)) {
            VideoPublishEditModel videoPublishEditModelMakeCopy = VideoPublishEditModel.makeCopy(this.model);
            InterfaceC744470T2c interfaceC744470T2cLJIIZILJ = C2268221DjV.LIZ().LJIIZILJ();
            FragmentActivity fragmentActivity = this.context;
            Intrinsics.checkNotNull(videoPublishEditModelMakeCopy);
            interfaceC744470T2cLJIIZILJ.LJJJJI(fragmentActivity, videoPublishEditModelMakeCopy);
            AwemeDraft awemeDraftLIZIZ = PublishExtKt.LIZIZ(videoPublishEditModelMakeCopy, "to_publish");
            this.transformDraft = awemeDraftLIZIZ;
            List<AwemeDraft> list = this.transformDraftList;
            Intrinsics.checkNotNull(awemeDraftLIZIZ);
            list.add(awemeDraftLIZIZ);
        }
    }

    public final void gotoPublish() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass());
        sb.append(".gotoPublish");
        if (!CreativeRouterBlockManager.LIZ(StringBuilderCache.release(sb), this.model.getEditReportModel().getShootWay())) {
            return;
        }
        processModelBeforePublish();
        C2317371Fga.LJIIL.getClass();
        int iLIZ = C2201991Azy.LIZ().LIZ("key_video_record_from_source", 0);
        if (this.model.reactionParams == null) {
            C2317371Fga.LJIIL.getClass();
            C2201991Azy.LIZ().LJI("key_video_record_from_source", iLIZ + 1);
        } else if (iLIZ < 3) {
            C2317371Fga.LJIIL.getClass();
            C2201991Azy.LIZ().LJI("key_video_record_from_source", 0);
        }
        C0TH2.LIZIZ(this.model);
        toMainActivity();
    }

    public final void setTransformDraft(AwemeDraft awemeDraft) {
        this.transformDraft = awemeDraft;
    }

    public final void setDraft(AwemeDraft awemeDraft) {
        Intrinsics.checkNotNullParameter(awemeDraft, "<set-?>");
        this.draft = awemeDraft;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2", f = "BasePublishEntrance.kt", i = {1, 2}, l = {56, 151, 157}, m = "invokeSuspend", n = {"$this$onComplete$iv", "$this$onError$iv"}, s = {"L$0", "L$0"})
    /* renamed from: com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Runnable $onFinish;
        public Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Runnable runnable, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onFinish = runnable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return BasePublishEntrance.this.new AnonymousClass2(this.$onFinish, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0078  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                r11 = this;
                java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r11.label
                r7 = 3
                r8 = 2
                r10 = 1
                r5 = 0
                if (r0 == 0) goto L18
                if (r0 == r10) goto L42
                if (r0 == r8) goto L69
                if (r0 != r7) goto L88
                kotlin.ResultKt.throwOnFailure(r12)
            L15:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L18:
                kotlin.ResultKt.throwOnFailure(r12)
                X.0Tsv r0 = X.C2268221DjV.LIZ()
                r0.LJJLIIIJL()
                com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService r9 = X.C0GGK.LIZIZ
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance r0 = com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance.this
                com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r4 = r0.getModel()
                com.ss.android.ugc.aweme.draft.model.DraftSaveFrom r3 = com.ss.android.ugc.aweme.draft.model.DraftSaveFrom.PUBLISH
                kotlin.jvm.internal.ALambdaS893S0100000_9 r2 = new kotlin.jvm.internal.ALambdaS893S0100000_9
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance r1 = com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance.this
                r0 = 558(0x22e, float:7.82E-43)
                r2.<init>(r1, r0)
                com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest r0 = com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt.visibleSave(r3, r2)
                r11.label = r10
                java.lang.Object r4 = r9.mo960saveDraft0E7RQCE(r4, r0, r11)
                if (r4 != r6) goto L4b
                return r6
            L42:
                kotlin.ResultKt.throwOnFailure(r12)
                kotlin.Result r12 = (kotlin.Result) r12
                java.lang.Object r4 = r12.m1875unboximpl()
            L4b:
                kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDU.LIZ
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance r2 = com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance.this
                java.lang.Runnable r1 = r11.$onFinish
                boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
                if (r0 != 0) goto L6e
                if (r4 == 0) goto L6e
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onComplete$1 r0 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onComplete$1
                r0.<init>(r4, r5, r2, r1)
                r11.L$0 = r4
                r11.label = r8
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r11)
                if (r0 != r6) goto L6e
                return r6
            L69:
                java.lang.Object r4 = r11.L$0
                kotlin.ResultKt.throwOnFailure(r12)
            L6e:
                kotlinx.coroutines.android.HandlerDispatcher r3 = X.C0MDU.LIZ
                java.lang.Runnable r2 = r11.$onFinish
                java.lang.Throwable r1 = kotlin.Result.m1869exceptionOrNullimpl(r4)
                if (r1 == 0) goto L15
                com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onError$1 r0 = new com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance$saveDraftBeforePublish$2$invokeSuspend$$inlined$onError$1
                r0.<init>(r1, r5, r2)
                r11.L$0 = r4
                r11.label = r7
                java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r3, r0, r11)
                if (r0 != r6) goto L15
                return r6
            L88:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.publish.entrance.BasePublishEntrance.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BasePublishEntrance(FragmentActivity context, VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.context = context;
        this.model = model;
        this.draftList = new ArrayList();
        this.transformDraftList = new ArrayList();
    }

    public void saveDraftBeforePublish(final Runnable onFinish, Runnable runnable, String str) {
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasePublishEntrance [saveDraftBeforePublish]: creation id = ");
        sb.append(this.model.getEditContextModel().getCreationId());
        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
        if (str != null) {
            this.model.getEditReportModel().setEnterFrom(str);
        }
        this.model.getEditReportModel().setShootPreviousTab(C2317371Fga.LJJIII.getShootMobService().getShootPreviousTab());
        if (!C416000GCt.LIZ()) {
            setDraft(PublishExtKt.LIZIZ(this.model, "to_publish"));
            this.draftList.add(getDraft());
            transformDraftIfNeed();
            C749650TMa c749650TMa = C749650TMa.LIZ;
            String strLJJIJIIJI = getDraft().LJJIJIIJI();
            c749650TMa.getClass();
            C749650TMa.LJIIJ(strLJJIJIIJI);
            C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.PUBLISH, getDraft(), this.model, DraftVisibility.VISIBLE);
            C2268221DjV.LIZ().LJJIIZ();
            DraftServiceOld.LIZ.LJIJJLI(false, c426320Ggt, new IDraftSaveCallback() { // from class: X.0GUZ
                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveSuccess() {
                    C2317371Fga.LJJIII.LJLJL().LIZJ().LJ(this.LIZ.getDraft());
                    C2317371Fga.LJJIII.LJLJL().LIZJ().LIZ(this.LIZ.getContext(), this.LIZ.getDraft());
                    new SavePhotoStickerManager(this.LIZ.getContext(), new C0GUX(this.LIZ.getContext(), this.LIZ.getModel())).LIZ(this.LIZ.getDraft());
                    onFinish.run();
                }

                @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                public final void onDraftSaveFailed(String str2) {
                    onFinish.run();
                }
            });
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(DraftScope.INSTANCE, null, null, new AnonymousClass2(onFinish, null), 3, null);
    }

    public static /* synthetic */ void saveDraftBeforePublish$default(BasePublishEntrance basePublishEntrance, Runnable runnable, Runnable runnable2, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                runnable2 = null;
            }
            if ((i & 4) != 0) {
                str = null;
            }
            basePublishEntrance.saveDraftBeforePublish(runnable, runnable2, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: saveDraftBeforePublish");
    }
}
