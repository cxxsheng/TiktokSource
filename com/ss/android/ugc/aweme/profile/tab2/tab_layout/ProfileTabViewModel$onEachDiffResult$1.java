package com.ss.android.ugc.aweme.profile.tab2.tab_layout;

import X.C10SM;
import X.C373950Eec;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.tab_layout.ProfileTabViewModel$onEachDiffResult$1", f = "ProfileTabViewModel.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ProfileTabViewModel$onEachDiffResult$1 extends SuspendLambda implements Function2<C373950Eec, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<List<C10SM>, Continuation<? super Unit>, Object> $action;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ ProfileTabViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProfileTabViewModel$onEachDiffResult$1(ProfileTabViewModel profileTabViewModel, Function2<? super List<C10SM>, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super ProfileTabViewModel$onEachDiffResult$1> continuation) {
        super(2, continuation);
        this.this$0 = profileTabViewModel;
        this.$action = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProfileTabViewModel$onEachDiffResult$1 profileTabViewModel$onEachDiffResult$1 = new ProfileTabViewModel$onEachDiffResult$1(this.this$0, this.$action, continuation);
        profileTabViewModel$onEachDiffResult$1.L$0 = obj;
        return profileTabViewModel$onEachDiffResult$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C373950Eec c373950Eec, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c373950Eec, continuation)).invokeSuspend(Unit.INSTANCE);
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
            C373950Eec c373950Eec = (C373950Eec) this.L$0;
            List<C10SM> listBl1 = ProfileTabViewModel.bl1(this.this$0.b, c373950Eec);
            this.this$0.b = c373950Eec;
            Function2<List<C10SM>, Continuation<? super Unit>, Object> function2 = this.$action;
            this.label = 1;
            if (function2.invoke(listBl1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
