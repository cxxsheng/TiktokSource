package com.ss.android.ugc.aweme.profile.panda;

import X.C1DCZ;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.panda.PandaHeaderValueArea$displayFriends$1", f = "PandaHeaderValueArea.kt", i = {}, l = {752}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class PandaHeaderValueArea$displayFriends$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ User $user;
    public int label;
    public final /* synthetic */ PandaHeaderValueArea this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PandaHeaderValueArea$displayFriends$1(PandaHeaderValueArea pandaHeaderValueArea, User user, Continuation<? super PandaHeaderValueArea$displayFriends$1> continuation) {
        super(2, continuation);
        this.this$0 = pandaHeaderValueArea;
        this.$user = user;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PandaHeaderValueArea$displayFriends$1(this.this$0, this.$user, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z3 = false;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            if (this.this$0.F.LIZ() == 2) {
                z = true;
            } else {
                z = false;
            }
            this.label = 1;
            if (z) {
                obj = C1DCZ.LIZIZ.LIZLLL().LIZJ("homepage").LIZIZ(this);
            } else {
                obj = Boxing.boxInt(C1DCZ.LIZIZ.LIZLLL().LIZ("homepage").value().intValue());
            }
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        int iIntValue = ((Number) obj).intValue();
        PandaHeaderValueArea pandaHeaderValueArea = this.this$0;
        if (pandaHeaderValueArea.F.LIZ() == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        pandaHeaderValueArea.LLIFFJFJJ(iIntValue, "displayWithUser serverSort", z2);
        PandaHeaderValueArea pandaHeaderValueArea2 = this.this$0;
        User user = this.$user;
        if (pandaHeaderValueArea2.F.LIZ() == 1) {
            z3 = true;
        }
        pandaHeaderValueArea2.LJZI(iIntValue, user, z3);
        return Unit.INSTANCE;
    }
}
