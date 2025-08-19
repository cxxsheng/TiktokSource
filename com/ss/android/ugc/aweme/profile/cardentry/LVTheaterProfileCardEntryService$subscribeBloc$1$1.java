package com.ss.android.ugc.aweme.profile.cardentry;

import X.C561340LtB;
import X.C815870Vsk;
import X.InterfaceC853900XUz;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.cardentry.LVTheaterProfileCardEntryService$subscribeBloc$1$1", f = "LVTheaterProfileCardEntryService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class LVTheaterProfileCardEntryService$subscribeBloc$1$1 extends SuspendLambda implements Function2<C815870Vsk, Continuation<? super Unit>, Object> {
    public final /* synthetic */ InterfaceC853900XUz $guideBloc;
    public final /* synthetic */ IProfileCardEntryView $view;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LVTheaterProfileCardEntryService$subscribeBloc$1$1(IProfileCardEntryView iProfileCardEntryView, InterfaceC853900XUz interfaceC853900XUz, Continuation<? super LVTheaterProfileCardEntryService$subscribeBloc$1$1> continuation) {
        super(2, continuation);
        this.$view = iProfileCardEntryView;
        this.$guideBloc = interfaceC853900XUz;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LVTheaterProfileCardEntryService$subscribeBloc$1$1 lVTheaterProfileCardEntryService$subscribeBloc$1$1 = new LVTheaterProfileCardEntryService$subscribeBloc$1$1(this.$view, this.$guideBloc, continuation);
        lVTheaterProfileCardEntryService$subscribeBloc$1$1.L$0 = obj;
        return lVTheaterProfileCardEntryService$subscribeBloc$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C815870Vsk c815870Vsk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c815870Vsk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C815870Vsk c815870Vsk = (C815870Vsk) this.L$0;
            IProfileCardEntryView iProfileCardEntryView = this.$view;
            if (iProfileCardEntryView != null) {
                if (c815870Vsk != null) {
                    z = true;
                } else {
                    z = false;
                }
                iProfileCardEntryView.LJIILLIIL(z);
            }
            if (c815870Vsk != null) {
                this.$guideBloc.LIZIZ(new C561340LtB(c815870Vsk.LIZJ(), "ProfileEntryCardScene"));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
