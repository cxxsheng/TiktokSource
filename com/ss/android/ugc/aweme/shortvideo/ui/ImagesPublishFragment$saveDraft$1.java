package com.ss.android.ugc.aweme.shortvideo.ui;

import O.O;
import X.C0GGK;
import X.C2268221DjV;
import android.app.Dialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.services.external.draft.model.SaveRequestKt;
import com.ss.android.ugc.aweme.services.external.draft.model.VisibleSaveRequest;
import com.ss.android.ugc.aweme.tools.draft.service2.DraftSaveService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishFragment$saveDraft$1", f = "ImagesPublishFragment.kt", i = {}, l = {2853}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class ImagesPublishFragment$saveDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ DraftSaveFrom $draftSaveFrom;
    public final /* synthetic */ Dialog $loadingDialog;
    public final /* synthetic */ boolean $showToast;
    public int label;
    public final /* synthetic */ ImagesPublishFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImagesPublishFragment$saveDraft$1(AwemeDraft awemeDraft, DraftSaveFrom draftSaveFrom, Dialog dialog, ImagesPublishFragment imagesPublishFragment, boolean z, Continuation<? super ImagesPublishFragment$saveDraft$1> continuation) {
        super(2, continuation);
        this.$draft = awemeDraft;
        this.$draftSaveFrom = draftSaveFrom;
        this.$loadingDialog = dialog;
        this.this$0 = imagesPublishFragment;
        this.$showToast = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ImagesPublishFragment$saveDraft$1(this.$draft, this.$draftSaveFrom, this.$loadingDialog, this.this$0, this.$showToast, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objMo961updateDraft0E7RQCE;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objMo961updateDraft0E7RQCE = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C2268221DjV.LIZ().LJJLIIIJL();
            DraftSaveService draftSaveService = C0GGK.LIZIZ;
            AwemeDraft awemeDraft = this.$draft;
            VisibleSaveRequest visibleSaveRequestVisibleSave = SaveRequestKt.visibleSave(this.$draftSaveFrom, AFLambdaS362S0000000_9.get$arr$(377));
            this.label = 1;
            objMo961updateDraft0E7RQCE = draftSaveService.mo961updateDraft0E7RQCE(awemeDraft, visibleSaveRequestVisibleSave, this);
            if (objMo961updateDraft0E7RQCE == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Dialog dialog = this.$loadingDialog;
        ImagesPublishFragment imagesPublishFragment = this.this$0;
        AwemeDraft awemeDraft2 = this.$draft;
        boolean z = this.$showToast;
        if (Result.m1873isSuccessimpl(objMo961updateDraft0E7RQCE)) {
            if (dialog != null) {
                try {
                    imagesPublishFragment.LLLJL();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.ImagesPublishFragment$saveDraft$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            DraftMonitorLog.LIZIZ(O.C("[saveDraftNew]: creation id = ", awemeDraft2.LJJIII(), " save to draft successfully"));
            imagesPublishFragment.HV(awemeDraft2, z);
        }
        Dialog dialog2 = this.$loadingDialog;
        ImagesPublishFragment imagesPublishFragment2 = this.this$0;
        boolean z2 = this.$showToast;
        DraftSaveFrom draftSaveFrom = this.$draftSaveFrom;
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objMo961updateDraft0E7RQCE);
        if (thM1869exceptionOrNullimpl != null) {
            if (dialog2 != null) {
                try {
                    imagesPublishFragment2.LLLJL();
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sho.ui.ImagesPublishFragment$saveDraft$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            imagesPublishFragment2.GV(draftSaveFrom, thM1869exceptionOrNullimpl.getMessage(), z2);
        }
        return Unit.INSTANCE;
    }
}
