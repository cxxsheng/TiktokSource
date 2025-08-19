package com.bytedance.android.xr.business.newlivecore;

import X.AbstractC1814050xCK;
import X.C1814060xCL;
import X.C1814070xCM;
import X.C1814080xCN;
import X.C1814100xCP;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$getDevices$1", f = "XrOutputOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$getDevices$1 extends SuspendLambda implements Function4<C1814070xCM, C1814080xCN, C1814100xCP, Continuation<? super List<? extends AbstractC1814050xCK>>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public /* synthetic */ Object L$2;
    public int label;

    public XrOutputOperator$getDevices$1(Continuation<? super XrOutputOperator$getDevices$1> continuation) {
        super(4, continuation);
    }

    @Override // kotlin.jvm.functions.Function4
    public final Object invoke(C1814070xCM c1814070xCM, C1814080xCN c1814080xCN, C1814100xCP c1814100xCP, Continuation<? super List<? extends AbstractC1814050xCK>> continuation) {
        XrOutputOperator$getDevices$1 xrOutputOperator$getDevices$1 = new XrOutputOperator$getDevices$1(continuation);
        xrOutputOperator$getDevices$1.L$0 = c1814070xCM;
        xrOutputOperator$getDevices$1.L$1 = c1814080xCN;
        xrOutputOperator$getDevices$1.L$2 = c1814100xCP;
        return xrOutputOperator$getDevices$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            Object obj3 = this.L$1;
            Object obj4 = this.L$2;
            AbstractC1814050xCK[] abstractC1814050xCKArr = new AbstractC1814050xCK[4];
            if (obj3 != null) {
                obj2 = null;
            }
            abstractC1814050xCKArr[0] = obj2;
            C1814060xCL c1814060xCL = AbstractC1814050xCK.LIZJ;
            abstractC1814050xCKArr[1] = AbstractC1814050xCK.LIZJ;
            abstractC1814050xCKArr[2] = obj3;
            abstractC1814050xCKArr[3] = obj4;
            return CollectionsKt__CollectionsKt.listOfNotNull((Object[]) abstractC1814050xCKArr);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
