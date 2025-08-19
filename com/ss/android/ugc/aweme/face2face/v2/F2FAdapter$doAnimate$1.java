package com.ss.android.ugc.aweme.face2face.v2;

import X.C988403mx;
import androidx.recyclerview.widget.DiffUtil;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.face2face.v2.F2FAdapter$doAnimate$1", f = "F2FAdapter.kt", i = {}, l = {66, 70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class F2FAdapter$doAnimate$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function0<Unit> $callback;
    public final /* synthetic */ List<Face2FaceUser> $new;
    public final /* synthetic */ List<Face2FaceUser> $old;
    public int label;
    public final /* synthetic */ C988403mx this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public F2FAdapter$doAnimate$1(C988403mx c988403mx, List<? extends Face2FaceUser> list, List<? extends Face2FaceUser> list2, Function0<Unit> function0, Continuation<? super F2FAdapter$doAnimate$1> continuation) {
        super(2, continuation);
        this.this$0 = c988403mx;
        this.$old = list;
        this.$new = list2;
        this.$callback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new F2FAdapter$doAnimate$1(this.this$0, this.$old, this.$new, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    this.$callback.invoke();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            F2FAdapter$doAnimate$1$diff$1 f2FAdapter$doAnimate$1$diff$1 = new F2FAdapter$doAnimate$1$diff$1(this.$old, this.$new, null);
            this.label = 1;
            obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, f2FAdapter$doAnimate$1$diff$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        Intrinsics.checkNotNullExpressionValue(obj, "withContext(...)");
        ((DiffUtil.DiffResult) obj).dispatchUpdatesTo(this.this$0);
        if (!this.$old.isEmpty() || !(!this.$new.isEmpty())) {
            this.label = 2;
            if (DelayKt.delay(250L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        this.$callback.invoke();
        return Unit.INSTANCE;
    }
}
