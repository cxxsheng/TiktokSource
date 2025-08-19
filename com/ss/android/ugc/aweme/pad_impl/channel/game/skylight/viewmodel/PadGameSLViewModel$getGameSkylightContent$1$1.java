package com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.viewmodel;

import X.C0G9K;
import X.C0G9M;
import X.C109X;
import X.C407860FsD;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Extra;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.viewmodel.PadGameSLViewModel$getGameSkylightContent$1$1", f = "PadGameSLViewModel.kt", i = {}, l = {65}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PadGameSLViewModel$getGameSkylightContent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C0G9K this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadGameSLViewModel$getGameSkylightContent$1$1(C0G9K c0g9k, Continuation<? super PadGameSLViewModel$getGameSkylightContent$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c0g9k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PadGameSLViewModel$getGameSkylightContent$1$1 padGameSLViewModel$getGameSkylightContent$1$1 = new PadGameSLViewModel$getGameSkylightContent$1$1(this.this$0, continuation);
        padGameSLViewModel$getGameSkylightContent$1$1.L$0 = obj;
        return padGameSLViewModel$getGameSkylightContent$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        String strLIZIZ = null;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, null, null, new PadGameSLViewModel$getGameSkylightContent$1$1$response$1(this.this$0, null), 3, null);
            this.label = 1;
            obj = deferredAsync$default.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0G9M c0g9m = (C0G9M) obj;
        C0G9K c0g9k = this.this$0;
        Integer numBoxInt = Boxing.boxInt(c0g9m.LJFF());
        String strLJI = c0g9m.LJI();
        Extra extraLIZJ = c0g9m.LIZJ();
        if (extraLIZJ != null) {
            strLIZIZ = extraLIZJ.LIZIZ();
        }
        if (numBoxInt.intValue() == 0) {
            c0g9k.b.postValue(c0g9m);
        } else {
            c0g9k.c.postValue(new C407860FsD(numBoxInt, strLJI, null, null, strLIZIZ));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Get data failed: ");
            sb.append(numBoxInt);
            sb.append('-');
            sb.append(strLJI);
            C109X.LIZIZ("PadGameSkyLightViewModel", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
