package com.bytedance.ies.argus.api;

import X.C1522310pbm;
import X.C1523870peI;
import com.bytedance.ies.argus.bean.ArgusFeId;
import com.bytedance.ies.argus.util.CommonUtils;
import com.bytedance.sdk.xbridge.cn.auth.PermissionConfigV2Parser;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.argus.api.ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$1", f = "ArgusWebDelegate.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes26.dex */
public final class ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1523870peI $params;
    public int label;
    public final /* synthetic */ ArgusWebDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$1(ArgusWebDelegate argusWebDelegate, C1523870peI c1523870peI, Continuation<? super ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = argusWebDelegate;
        this.$params = c1523870peI;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ArgusWebDelegate$innerVerifyLoadUrl$finalResult$1$1$1(this.this$0, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        long longValue;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ArgusWebDelegate argusWebDelegate = this.this$0;
            C1523870peI params = this.$params;
            Intrinsics.checkNotNullParameter(argusWebDelegate, "<this>");
            Intrinsics.checkNotNullParameter(params, "params");
            String strLJII = params.LJII();
            if (strLJII != null) {
                Iterator it = PermissionConfigV2Parser.LIZIZ(strLJII, "").iterator();
                while (true) {
                    if (it.hasNext()) {
                        C1522310pbm c1522310pbm = (C1522310pbm) it.next();
                        Long l = c1522310pbm.LJ;
                        if (l != null && l.longValue() > 0) {
                            CommonUtils commonUtils = CommonUtils.LIZ;
                            String strLIZIZ = params.LIZIZ();
                            String str = c1522310pbm.LIZ;
                            commonUtils.getClass();
                            if (CommonUtils.LJ(strLIZIZ, str)) {
                                longValue = l.longValue();
                                break;
                            }
                        }
                    } else {
                        longValue = ArgusFeId.NOT_MATCH.getLongValue();
                        break;
                    }
                }
                params.LJIIJ = longValue;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
