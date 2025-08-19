package com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.DraftTransManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel$connectServerSocket$1", f = "DraftTransViewModel.kt", i = {}, l = {507}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftTransViewModel$connectServerSocket$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $block;
    public final /* synthetic */ boolean $isRetry;
    public final /* synthetic */ DraftTransStage $stage;
    public int label;
    public final /* synthetic */ DraftTransViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransViewModel$connectServerSocket$1(DraftTransViewModel draftTransViewModel, boolean z, DraftTransStage draftTransStage, Function0<Unit> function0, Continuation<? super DraftTransViewModel$connectServerSocket$1> continuation) {
        super(2, continuation);
        this.this$0 = draftTransViewModel;
        this.$isRetry = z;
        this.$stage = draftTransStage;
        this.$block = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransViewModel$connectServerSocket$1(this.this$0, this.$isRetry, this.$stage, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String strLIZJ;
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
            this.this$0.sl1();
            DraftTransQrCodeContent draftTransQrCodeContent = this.this$0.E;
            if (draftTransQrCodeContent != null && (strLIZJ = draftTransQrCodeContent.LIZJ()) != null && strLIZJ.length() != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ping -c 1 ");
                sb.append(strLIZJ);
                String strRelease = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(strRelease, "<this>");
                Process processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(Runtime.getRuntime(), strRelease);
                Intrinsics.checkNotNullExpressionValue(processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec, "exec(...)");
                if (processCom_ss_android_ugc_aweme_lancet_ExecLancet_exec.waitFor() == 0) {
                    DraftTransViewModel draftTransViewModel = this.this$0;
                    DraftTransQrCodeContent draftTransQrCodeContent2 = draftTransViewModel.E;
                    Intrinsics.checkNotNull(draftTransQrCodeContent2);
                    DraftTransStage draftTransStage = this.$stage;
                    boolean z = this.$isRetry;
                    Function0<Unit> function0 = this.$block;
                    this.label = 1;
                    if (draftTransViewModel.Bl1(draftTransQrCodeContent2, draftTransStage, z, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            if (this.$isRetry) {
                this.this$0.dl1(this.$stage, null);
            } else {
                DraftTransManager.LIZIZ().LIZIZ(this.this$0.il1(), "ip", null);
                DraftTransViewModel draftTransViewModel2 = this.this$0;
                draftTransViewModel2.getClass();
                draftTransViewModel2.setState(AFLambdaS387S0000000_29.get$arr$(228));
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
