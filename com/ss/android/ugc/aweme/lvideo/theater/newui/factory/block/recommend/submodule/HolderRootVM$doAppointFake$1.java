package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule;

import X.C2383509Fm;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$doAppointFake$1", f = "HolderRootVM.kt", i = {0}, l = {159, 170}, m = "invokeSuspend", n = {"ret"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class HolderRootVM$doAppointFake$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $afterAdd;
    public final /* synthetic */ C2383509Fm $data;
    public final /* synthetic */ String $enterFrom;
    public final /* synthetic */ String $previousPage;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ HolderRootVM this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HolderRootVM$doAppointFake$1(C2383509Fm c2383509Fm, String str, String str2, HolderRootVM holderRootVM, Function0<Unit> function0, Continuation<? super HolderRootVM$doAppointFake$1> continuation) {
        super(2, continuation);
        this.$data = c2383509Fm;
        this.$enterFrom = str;
        this.$previousPage = str2;
        this.this$0 = holderRootVM;
        this.$afterAdd = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HolderRootVM$doAppointFake$1 holderRootVM$doAppointFake$1 = new HolderRootVM$doAppointFake$1(this.$data, this.$enterFrom, this.$previousPage, this.this$0, this.$afterAdd, continuation);
        holderRootVM$doAppointFake$1.L$0 = obj;
        return holderRootVM$doAppointFake$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0020  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.submodule.HolderRootVM$doAppointFake$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
