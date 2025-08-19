package com.ss.android.ugc.aweme.checkpoint;

import X.C427880GjP;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.services.effect.IEffectService;
import com.ss.android.ugc.aweme.services.external.IAVDraftService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.checkpoint.LoadCoverDetailHelper$loadCoverDetailFromDraft$1", f = "LoadCoverDetailHelper.kt", i = {}, l = {158}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class LoadCoverDetailHelper$loadCoverDetailFromDraft$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AwemeDraft $draft;
    public final /* synthetic */ Function1<C427880GjP, Unit> $onLoad;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LoadCoverDetailHelper$loadCoverDetailFromDraft$1(Function1<? super C427880GjP, Unit> function1, AwemeDraft awemeDraft, Continuation<? super LoadCoverDetailHelper$loadCoverDetailFromDraft$1> continuation) {
        super(2, continuation);
        this.$onLoad = function1;
        this.$draft = awemeDraft;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadCoverDetailHelper$loadCoverDetailFromDraft$1(this.$onLoad, this.$draft, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final Function1<C427880GjP, Unit> function1;
        AwemeDraft awemeDraft;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    awemeDraft = (AwemeDraft) this.L$1;
                    function1 = (Function1) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                function1 = this.$onLoad;
                awemeDraft = this.$draft;
                IAVDraftService iAVDraftServiceDraftService = AVExternalServiceImpl.LIZ().draftService();
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                LoadCoverDetailHelper$loadCoverDetailFromDraft$1$1$cover$1 loadCoverDetailHelper$loadCoverDetailFromDraft$1$1$cover$1 = new LoadCoverDetailHelper$loadCoverDetailFromDraft$1$1$cover$1(iAVDraftServiceDraftService, awemeDraft, null);
                this.L$0 = function1;
                this.L$1 = awemeDraft;
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, loadCoverDetailHelper$loadCoverDetailFromDraft$1$1$cover$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            String str = (String) obj;
            if (str != null) {
                function1.invoke(new C427880GjP(null, str));
            } else {
                AVExternalServiceImpl.LIZ().draftService().loadAwemeDraftThumbCover(awemeDraft, new IEffectService.OnVideoCoverCallback() { // from class: X.0GEU
                    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
                    public final void onGetVideoCoverFailed(int i2) {
                        function1.invoke(null);
                    }

                    @Override // com.ss.android.ugc.aweme.services.effect.IEffectService.OnVideoCoverCallback
                    public final void onGetVideoCoverSuccess(Bitmap bitmap) {
                        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                        if (!bitmap.isRecycled()) {
                            function1.invoke(new C427880GjP(bitmap, null));
                        }
                    }
                });
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.che2.LoadCoverDetailHelper$loadCoverDetailFromDraft$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
