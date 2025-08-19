package com.ss.android.ugc.aweme.feed.cocreate.panel;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.cocreator.ICoCreatorService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.cocreate.panel.CoCreatorPanel$Companion$tryRequestCoCreatorSettings$1$1", f = "CoCreatorPanel.kt", i = {}, l = {432}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class CoCreatorPanel$Companion$tryRequestCoCreatorSettings$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $aweme;
    public final /* synthetic */ ICoCreatorService $this_loadServiceByUser;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorPanel$Companion$tryRequestCoCreatorSettings$1$1(ICoCreatorService iCoCreatorService, Aweme aweme, Continuation<? super CoCreatorPanel$Companion$tryRequestCoCreatorSettings$1$1> continuation) {
        super(2, continuation);
        this.$this_loadServiceByUser = iCoCreatorService;
        this.$aweme = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoCreatorPanel$Companion$tryRequestCoCreatorSettings$1$1(this.$this_loadServiceByUser, this.$aweme, continuation);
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
            ICoCreatorService iCoCreatorService = this.$this_loadServiceByUser;
            int awemeType = this.$aweme.getAwemeType();
            this.label = 1;
            if (iCoCreatorService.fetchCoSettings(awemeType, "feed_co_creator_panel", this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
