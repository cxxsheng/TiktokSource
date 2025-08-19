package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0GEE;
import X.C758960Tj9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CreationDataDraftExtKt;
import com.ss.android.ugc.aweme.shortvideo.ui.BlankDialog;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishTaskError;
import io.reactivex.SingleEmitter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onError$1", f = "PublishHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onError$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SingleEmitter $emitter$inlined;
    public final /* synthetic */ Throwable $it;
    public final /* synthetic */ CreationData $it$inlined;
    public final /* synthetic */ BlankDialog $waitingDialog$inlined;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onError$1(Throwable th, Continuation continuation, BlankDialog blankDialog, SingleEmitter singleEmitter, CreationData creationData) {
        super(2, continuation);
        this.$it = th;
        this.$waitingDialog$inlined = blankDialog;
        this.$emitter$inlined = singleEmitter;
        this.$it$inlined = creationData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onError$1(this.$it, continuation, this.$waitingDialog$inlined, this.$emitter$inlined, this.$it$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BlankDialog blankDialog = this.$waitingDialog$inlined;
            if (blankDialog != null) {
                Result.m1865boximpl(C758960Tj9.LIZ(blankDialog));
            }
            try {
                objCreateFailure = CreationDataDraftExtKt.LIZLLL(null, this.$it$inlined, "publish_default");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.PublishHelper$createSaveDraftSingle$1$1$1$invokeSuspend$$inlined$onError$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                Intrinsics.checkNotNull(this.$emitter$inlined);
                C0GEE.LIZIZ(this.$emitter$inlined, objCreateFailure);
            } else {
                Intrinsics.checkNotNull(this.$emitter$inlined);
                C0GEE.LIZ(this.$emitter$inlined, PublishTaskError.SaveDraftError.INSTANCE);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
