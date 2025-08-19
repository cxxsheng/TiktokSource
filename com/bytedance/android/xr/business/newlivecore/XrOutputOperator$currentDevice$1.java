package com.bytedance.android.xr.business.newlivecore;

import X.AbstractC1814050xCK;
import X.C1814060xCL;
import X.C1814070xCM;
import X.C1814080xCN;
import X.C1814100xCP;
import X.C1824320xSt;
import com.ss.bytertc.engine.data.AudioRoute;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

@DebugMetadata(c = "com.bytedance.android.xr.business.newlivecore.XrOutputOperator$currentDevice$1", f = "XrOutputOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes31.dex */
public final class XrOutputOperator$currentDevice$1 extends SuspendLambda implements Function3<AudioRoute, List<? extends AbstractC1814050xCK>, Continuation<? super AbstractC1814050xCK>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ Object L$1;
    public int label;

    public XrOutputOperator$currentDevice$1(Continuation<? super XrOutputOperator$currentDevice$1> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(AudioRoute audioRoute, List<? extends AbstractC1814050xCK> list, Continuation<? super AbstractC1814050xCK> continuation) {
        XrOutputOperator$currentDevice$1 xrOutputOperator$currentDevice$1 = new XrOutputOperator$currentDevice$1(continuation);
        xrOutputOperator$currentDevice$1.L$0 = audioRoute;
        xrOutputOperator$currentDevice$1.L$1 = list;
        return xrOutputOperator$currentDevice$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AudioRoute audioRoute = (AudioRoute) this.L$0;
            List list = (List) this.L$1;
            switch (C1824320xSt.LIZ[audioRoute.ordinal()]) {
                case 1:
                    return CollectionsKt___CollectionsKt.lastOrNull(list);
                case 2:
                    for (Object obj2 : list) {
                        if (obj2 instanceof C1814060xCL) {
                            return obj2;
                        }
                    }
                    return null;
                case 3:
                    for (Object obj3 : list) {
                        if (obj3 instanceof C1814070xCM) {
                            return obj3;
                        }
                    }
                    return null;
                case 4:
                    for (Object obj4 : list) {
                        AbstractC1814050xCK abstractC1814050xCK = (AbstractC1814050xCK) obj4;
                        if ((abstractC1814050xCK instanceof C1814080xCN) && ((C1814080xCN) abstractC1814050xCK).LIZLLL) {
                            return obj4;
                        }
                    }
                    return null;
                case 5:
                    for (Object obj5 : list) {
                        AbstractC1814050xCK abstractC1814050xCK2 = (AbstractC1814050xCK) obj5;
                        if ((abstractC1814050xCK2 instanceof C1814080xCN) && !((C1814080xCN) abstractC1814050xCK2).LIZLLL) {
                            return obj5;
                        }
                    }
                    return null;
                case 6:
                    for (Object obj6 : list) {
                        if (obj6 instanceof C1814100xCP) {
                            return obj6;
                        }
                    }
                    return null;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
