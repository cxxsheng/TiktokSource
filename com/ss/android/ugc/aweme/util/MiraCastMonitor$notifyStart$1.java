package com.ss.android.ugc.aweme.util;

import X.C0GCA;
import android.view.Display;
import com.ss.android.ugc.aweme.util.MiraCastMonitor;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.util.MiraCastMonitor$notifyStart$1", f = "MiraCastMonitor.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class MiraCastMonitor$notifyStart$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Display $display;
    public final /* synthetic */ int $id;
    public final /* synthetic */ MiraCastMonitor.JudgmentType $type;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiraCastMonitor$notifyStart$1(int i, Display display, MiraCastMonitor.JudgmentType judgmentType, Continuation<? super MiraCastMonitor$notifyStart$1> continuation) {
        super(2, continuation);
        this.$id = i;
        this.$display = display;
        this.$type = judgmentType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MiraCastMonitor$notifyStart$1(this.$id, this.$display, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Iterator it = ((CopyOnWriteArraySet) MiraCastMonitor.LJI.getValue()).iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C0GCA c0gca = (C0GCA) it.next();
                Display display = this.$display;
                if (this.$type == MiraCastMonitor.JudgmentType.ACCURATE) {
                    z = true;
                } else {
                    z = false;
                }
                c0gca.LIZIZ(display, z);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
