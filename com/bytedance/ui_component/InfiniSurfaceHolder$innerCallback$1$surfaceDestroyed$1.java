package com.bytedance.ui_component;

import android.view.SurfaceHolder;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ui_component.InfiniSurfaceHolder$innerCallback$1$surfaceDestroyed$1", f = "InfiniSurfaceHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes19.dex */
public final class InfiniSurfaceHolder$innerCallback$1$surfaceDestroyed$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ SurfaceHolder $holder;
    public int label;
    public final /* synthetic */ InfiniSurfaceHolder this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniSurfaceHolder$innerCallback$1$surfaceDestroyed$1(InfiniSurfaceHolder infiniSurfaceHolder, SurfaceHolder surfaceHolder, Continuation<? super InfiniSurfaceHolder$innerCallback$1$surfaceDestroyed$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniSurfaceHolder;
        this.$holder = surfaceHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniSurfaceHolder$innerCallback$1$surfaceDestroyed$1(this.this$0, this.$holder, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            InfiniSurfaceHolder infiniSurfaceHolder = this.this$0;
            InfiniSurfaceView infiniSurfaceView = infiniSurfaceHolder.LIZIZ;
            SurfaceHolder surfaceHolder = this.$holder;
            synchronized (infiniSurfaceView) {
                CukaieManifest.LJFF().i("StickySurfaceHolder surfaceDestroyed callback");
                Iterator it = ((CopyOnWriteArrayList) infiniSurfaceHolder.LJI).iterator();
                while (it.hasNext()) {
                    ((SurfaceHolder.Callback) it.next()).surfaceDestroyed(surfaceHolder);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
