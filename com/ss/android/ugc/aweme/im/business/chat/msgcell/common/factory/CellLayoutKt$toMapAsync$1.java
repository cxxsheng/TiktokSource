package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory;

import X.C1710770uVk;
import X.C1710830uVq;
import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.im.abtest.ImNewContextSettings;
import java.util.concurrent.LinkedBlockingQueue;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayoutKt$toMapAsync$1", f = "CellLayout.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes29.dex */
public final class CellLayoutKt$toMapAsync$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Ref.IntRef $base;
    public final /* synthetic */ C1710770uVk $cellHolderData;
    public final /* synthetic */ LinkedBlockingQueue<Context> $contextList;
    public final /* synthetic */ ViewGroup $parent;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CellLayoutKt$toMapAsync$1(ViewGroup viewGroup, LinkedBlockingQueue<Context> linkedBlockingQueue, Ref.IntRef intRef, C1710770uVk c1710770uVk, Continuation<? super CellLayoutKt$toMapAsync$1> continuation) {
        super(2, continuation);
        this.$parent = viewGroup;
        this.$contextList = linkedBlockingQueue;
        this.$base = intRef;
        this.$cellHolderData = c1710770uVk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CellLayoutKt$toMapAsync$1(this.$parent, this.$contextList, this.$base, this.$cellHolderData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Context contextLIZIZ;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (((Boolean) ImNewContextSettings.LIZ.getValue()).booleanValue()) {
                C1710830uVq c1710830uVq = C1710830uVq.LIZ;
                Context context = this.$parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                contextLIZIZ = c1710830uVq.LIZJ(context);
            } else {
                ViewGroup viewGroup = this.$parent;
                LinkedBlockingQueue<Context> linkedBlockingQueue = this.$contextList;
                Ref.IntRef intRef = this.$base;
                int i = intRef.element;
                intRef.element = i + 1;
                contextLIZIZ = CellLayoutKt.LIZIZ(i, viewGroup, linkedBlockingQueue);
            }
            C1710770uVk c1710770uVk = this.$cellHolderData;
            CellLayoutKt.LIZJ(contextLIZIZ, c1710770uVk.LIZLLL, c1710770uVk.LJ);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
