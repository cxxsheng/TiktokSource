package com.ss.android.ugc.aweme.usercenter.service;

import X.C377480EkJ;
import X.C378490Elw;
import X.InterfaceC377530EkO;
import X.InterfaceC378530Em0;
import X.InterfaceC378570Em4;
import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.service.UserRelationStatusLocalUpdateServiceV2$loopTables$1", f = "UserRelationStatusLocalUpdateServiceV2.kt", i = {}, l = {BuildConfig.VERSION_CODE, 124}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UserRelationStatusLocalUpdateServiceV2$loopTables$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Continuation<? super Unit>, Object> $afterLoopFinish;
    public final /* synthetic */ Function3<Class<? extends InterfaceC377530EkO>, InterfaceC378570Em4, Continuation<? super Unit>, Object> $block;
    public Object L$0;
    public Object L$1;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UserRelationStatusLocalUpdateServiceV2$loopTables$1(Function1<? super Continuation<? super Unit>, ? extends Object> function1, Function3<? super Class<? extends InterfaceC377530EkO>, ? super InterfaceC378570Em4, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super UserRelationStatusLocalUpdateServiceV2$loopTables$1> continuation) {
        super(2, continuation);
        this.$afterLoopFinish = function1;
        this.$block = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserRelationStatusLocalUpdateServiceV2$loopTables$1(this.$afterLoopFinish, this.$block, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function3<Class<? extends InterfaceC377530EkO>, InterfaceC378570Em4, Continuation<? super Unit>, Object> function3;
        Iterator it;
        InterfaceC378570Em4 interfaceC378570Em4LIZJ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.L$1;
            function3 = (Function3) this.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            List<ILocalizeTableDefineService> listLIZ = C378490Elw.LIZIZ.LIZ();
            function3 = this.$block;
            it = listLIZ.iterator();
        }
        while (it.hasNext()) {
            ILocalizeTableDefineService iLocalizeTableDefineService = (ILocalizeTableDefineService) it.next();
            InterfaceC378530Em0 interfaceC378530Em0LIZ = C377480EkJ.LIZ(iLocalizeTableDefineService);
            if (interfaceC378530Em0LIZ != null && (interfaceC378570Em4LIZJ = interfaceC378530Em0LIZ.LIZJ()) != null) {
                Class<? extends InterfaceC377530EkO> cls = iLocalizeTableDefineService.getConfig().LIZIZ;
                this.L$0 = function3;
                this.L$1 = it;
                this.label = 1;
                if (function3.invoke(cls, interfaceC378570Em4LIZJ, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        Function1<Continuation<? super Unit>, Object> function1 = this.$afterLoopFinish;
        if (function1 != null) {
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (function1.invoke(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
