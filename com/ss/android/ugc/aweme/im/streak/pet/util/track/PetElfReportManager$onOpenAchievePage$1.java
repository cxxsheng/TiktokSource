package com.ss.android.ugc.aweme.im.streak.pet.util.track;

import X.C1748600vUl;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMPetSLOReportSettings;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager$onOpenAchievePage$1", f = "PetElfReportManager.kt", i = {}, l = {104}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class PetElfReportManager$onOpenAchievePage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $conversationId;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PetElfReportManager$onOpenAchievePage$1(String str, Continuation<? super PetElfReportManager$onOpenAchievePage$1> continuation) {
        super(2, continuation);
        this.$conversationId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PetElfReportManager$onOpenAchievePage$1(this.$conversationId, continuation);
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
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C1748600vUl.LJFF(C1748600vUl.LIZ, "PetElfReport onOpenAchievePage", this.$conversationId, 4);
            long jLIZIZ = IMPetSLOReportSettings.LIZ().LIZIZ() * 1000;
            this.label = 1;
            if (DelayKt.delay(jLIZIZ, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        PetElfReportManager.LJFF(this.$conversationId, false, true);
        return Unit.INSTANCE;
    }
}
