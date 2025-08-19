package com.ss.android.ugc.closefriends.camera.publish;

import X.C1770950w4o;
import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel$saveShootVideo$1", f = "MomentPublishViewModel.kt", i = {}, l = {732, 736}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes30.dex */
public final class MomentPublishViewModel$saveShootVideo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ C1770950w4o $fileHandler;
    public final /* synthetic */ Function1<Boolean, Unit> $onSave;
    public int label;
    public final /* synthetic */ MomentPublishViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public MomentPublishViewModel$saveShootVideo$1(MomentPublishViewModel momentPublishViewModel, C1770950w4o c1770950w4o, Function1<? super Boolean, Unit> function1, Context context, Continuation<? super MomentPublishViewModel$saveShootVideo$1> continuation) {
        super(2, continuation);
        this.this$0 = momentPublishViewModel;
        this.$fileHandler = c1770950w4o;
        this.$onSave = function1;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MomentPublishViewModel$saveShootVideo$1(this.this$0, this.$fileHandler, this.$onSave, this.$context, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0016  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r7 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r8.label
            r6 = 0
            r5 = 2
            r4 = 1
            if (r0 == 0) goto L24
            if (r0 == r4) goto L32
            if (r0 != r5) goto L70
            kotlin.ResultKt.throwOnFailure(r9)
        L12:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L66
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r1 = r8.$onSave
            if (r1 == 0) goto L21
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r6)
            r1.invoke(r0)
        L21:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L24:
            kotlin.ResultKt.throwOnFailure(r9)
            com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel r0 = r8.this$0
            r8.label = r4
            java.lang.Object r9 = r0.al1(r8)
            if (r9 != r7) goto L35
            return r7
        L32:
            kotlin.ResultKt.throwOnFailure(r9)
        L35:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L3c
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3c:
            X.0w4o r0 = r8.$fileHandler
            r0.LIZ(r6)
            com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel r0 = r8.this$0
            com.ss.android.ugc.aweme.services.camera.MomentShootInfo r0 = r0.d
            if (r0 == 0) goto L4a
            r0.setVideoPath(r9)
        L4a:
            X.0w4o r3 = r8.$fileHandler
            com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel r0 = r8.this$0
            com.ss.android.ugc.aweme.services.camera.MomentShootInfo r2 = r0.d
            com.ss.android.ugc.closefriends.editor.MomentEdit r1 = r0.p
            io.reactivex.disposables.CompositeDisposable r0 = r0.h
            r3.LIZJ(r2, r1, r0, r6)
            X.0w4o r0 = r8.$fileHandler
            kotlinx.coroutines.flow.Flow r0 = r0.LIZIZ()
            r8.label = r5
            java.lang.Object r9 = kotlinx.coroutines.flow.FlowKt.firstOrNull(r0, r8)
            if (r9 != r7) goto L12
            return r7
        L66:
            android.content.Context r1 = r8.$context
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = r8.$onSave
            com.ss.android.ugc.closefriends.camera.utils.CloseUtils.LJII(r1, r9, r4, r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L70:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel$saveShootVideo$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
