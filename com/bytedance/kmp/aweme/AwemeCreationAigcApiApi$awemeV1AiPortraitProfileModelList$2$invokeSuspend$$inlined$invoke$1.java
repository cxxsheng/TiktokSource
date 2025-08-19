package com.bytedance.kmp.aweme;

import X.C0GH9;
import X.C1G8U;
import X.C1H0U;
import X.C1H0V;
import X.C2400031Iqc;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.multi.rpc.core.proxy.ProxyInvoker$_transport$1", f = "ProxyInvoker.kt", i = {}, l = {119, 123, NitaOptAB.OPEN_ALL}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes48.dex */
public final class AwemeCreationAigcApiApi$awemeV1AiPortraitProfileModelList$2$invokeSuspend$$inlined$invoke$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GH9 $config;
    public final /* synthetic */ Ref.ObjectRef $iHttpResponse;
    public final /* synthetic */ C1H0V $req;
    public Object L$0;
    public int label;
    public final /* synthetic */ C2400031Iqc this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCreationAigcApiApi$awemeV1AiPortraitProfileModelList$2$invokeSuspend$$inlined$invoke$1(Ref.ObjectRef objectRef, C1H0V c1h0v, C2400031Iqc c2400031Iqc, C0GH9 c0gh9, Continuation continuation) {
        super(2, continuation);
        this.$iHttpResponse = objectRef;
        this.$req = c1h0v;
        this.this$0 = c2400031Iqc;
        this.$config = c0gh9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AwemeCreationAigcApiApi$awemeV1AiPortraitProfileModelList$2$invokeSuspend$$inlined$invoke$1(this.$iHttpResponse, this.$req, this.this$0, this.$config, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref.ObjectRef objectRef;
        T t2;
        Object obj2 = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1 || i == 2 || i == 3) {
                objectRef = (Ref.ObjectRef) this.L$0;
                ResultKt.throwOnFailure(obj2);
                t2 = obj2;
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj2);
            objectRef = this.$iHttpResponse;
            int i2 = C1G8U.LIZ[this.$req.LIZIZ.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            t2 = 0;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C1H0U c1h0u = this.this$0.LIZIZ.LIZ.LIZJ;
                        C1H0V c1h0v = this.$req;
                        String str = c1h0v.LIZ;
                        Map<String, ? extends Object> map = c1h0v.LIZJ;
                        Map<String, ? extends Object> map2 = c1h0v.LIZLLL;
                        Object obj3 = c1h0v.LJ;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        C0GH9 c0gh9 = this.$config;
                        this.L$0 = objectRef;
                        this.label = 3;
                        Object objLIZ = c1h0u.LIZ(str, map, map2, (Map) obj3, c0gh9, this);
                        t2 = objLIZ;
                        if (objLIZ == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    C1H0U c1h0u2 = this.this$0.LIZIZ.LIZ.LIZJ;
                    C1H0V c1h0v2 = this.$req;
                    String str2 = c1h0v2.LIZ;
                    Map<String, ? extends Object> map3 = c1h0v2.LIZJ;
                    Map<String, ? extends Object> map4 = c1h0v2.LIZLLL;
                    Object obj4 = c1h0v2.LJ;
                    C0GH9 c0gh92 = this.$config;
                    this.L$0 = objectRef;
                    this.label = 2;
                    Object objLIZJ = c1h0u2.LIZJ(str2, map3, map4, obj4, c0gh92, this);
                    t2 = objLIZJ;
                    if (objLIZJ == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                C1H0U c1h0u3 = this.this$0.LIZIZ.LIZ.LIZJ;
                C1H0V c1h0v3 = this.$req;
                String str3 = c1h0v3.LIZ;
                Map<String, ? extends Object> map5 = c1h0v3.LIZJ;
                Map<String, ? extends Object> map6 = c1h0v3.LIZLLL;
                C0GH9 c0gh93 = this.$config;
                this.L$0 = objectRef;
                this.label = 1;
                Object objLIZIZ = c1h0u3.LIZIZ(str3, map5, map6, c0gh93, this);
                t2 = objLIZIZ;
                if (objLIZIZ == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        objectRef.element = t2;
        return Unit.INSTANCE;
    }
}
