package com.ss.android.ugc.aweme.commercialize.feed.loki;

import X.AbstractC1673680tXv;
import X.C191Z;
import X.InterfaceC21510018zv;
import android.view.View;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.feed.loki.AsyncLokiComponent$suspendOnEnterClear$2", f = "AsyncLokiComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes28.dex */
public final class AsyncLokiComponent$suspendOnEnterClear$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $isEntered;
    public int label;
    public final /* synthetic */ AsyncLokiComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AsyncLokiComponent$suspendOnEnterClear$2(AsyncLokiComponent asyncLokiComponent, boolean z, Continuation<? super AsyncLokiComponent$suspendOnEnterClear$2> continuation) {
        super(2, continuation);
        this.this$0 = asyncLokiComponent;
        this.$isEntered = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AsyncLokiComponent$suspendOnEnterClear$2(this.this$0, this.$isEntered, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<InterfaceC21510018zv> components;
        View viewRealView;
        View viewRealView2;
        float f;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C191Z c191z = this.this$0.H;
            if (c191z != null && (components = c191z.getComponents()) != null) {
                AsyncLokiComponent asyncLokiComponent = this.this$0;
                boolean z = this.$isEntered;
                for (InterfaceC21510018zv interfaceC21510018zv : components) {
                    Iterator<AbstractC1673680tXv> it = asyncLokiComponent.M.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            AbstractC1673680tXv next = it.next();
                            if (!next.LJIIIIZZ(interfaceC21510018zv) || !next.LIZLLL(interfaceC21510018zv)) {
                            }
                        } else {
                            IComponentView iComponentViewLJIIJ = interfaceC21510018zv.LJIIJ();
                            if (iComponentViewLJIIJ != null && (viewRealView2 = iComponentViewLJIIJ.realView()) != null) {
                                if (z) {
                                    f = 0.0f;
                                } else {
                                    f = 1.0f;
                                }
                                viewRealView2.setAlpha(f);
                            }
                            IComponentView iComponentViewLJIIJ2 = interfaceC21510018zv.LJIIJ();
                            if (iComponentViewLJIIJ2 != null && (viewRealView = iComponentViewLJIIJ2.realView()) != null) {
                                viewRealView.setEnabled(!z);
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
