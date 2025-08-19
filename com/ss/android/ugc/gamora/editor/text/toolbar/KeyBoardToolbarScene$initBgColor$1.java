package com.ss.android.ugc.gamora.editor.text.toolbar;

import X.C1023170cci;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1", f = "KeyBoardToolbarScene.kt", i = {}, l = {406, 407, 430}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class KeyBoardToolbarScene$initBgColor$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1023170cci $bgData;
    public final /* synthetic */ boolean $forceShowImageBg;
    public final /* synthetic */ Ref.ObjectRef<String> $showBgColor;
    public final /* synthetic */ Ref.ObjectRef<String> $showBgImageId;
    public Object L$0;
    public int label;
    public final /* synthetic */ KeyBoardToolbarScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyBoardToolbarScene$initBgColor$1(KeyBoardToolbarScene keyBoardToolbarScene, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<String> objectRef2, boolean z, C1023170cci c1023170cci, Continuation<? super KeyBoardToolbarScene$initBgColor$1> continuation) {
        super(2, continuation);
        this.this$0 = keyBoardToolbarScene;
        this.$showBgImageId = objectRef;
        this.$showBgColor = objectRef2;
        this.$forceShowImageBg = z;
        this.$bgData = c1023170cci;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KeyBoardToolbarScene$initBgColor$1(this.this$0, this.$showBgImageId, this.$showBgColor, this.$forceShowImageBg, this.$bgData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0075  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r12.label
            r5 = 3
            r1 = 2
            r3 = 1
            if (r0 == 0) goto L17
            if (r0 == r3) goto L34
            if (r0 == r1) goto L64
            if (r0 != r5) goto L8e
            kotlin.ResultKt.throwOnFailure(r13)
        L14:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L17:
            kotlin.ResultKt.throwOnFailure(r13)
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene r0 = r12.this$0
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarViewModel r2 = r0.LLJJL()
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r0 = r12.$showBgImageId
            T r0 = r0.element
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r0)
            r12.label = r3
            java.lang.Object r3 = r2.Yk1(r0, r12)
            if (r3 != r4) goto L3d
            return r4
        L34:
            kotlin.ResultKt.throwOnFailure(r13)
            kotlin.Result r13 = (kotlin.Result) r13
            java.lang.Object r3 = r13.m1875unboximpl()
        L3d:
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene r7 = r12.this$0
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r8 = r12.$showBgColor
            kotlin.jvm.internal.Ref$ObjectRef<java.lang.String> r9 = r12.$showBgImageId
            boolean r10 = r12.$forceShowImageBg
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r3)
            if (r0 == 0) goto L69
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r0 = r0.getImmediate()
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1$1$1 r6 = new com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1$1$1
            r11 = 0
            r6.<init>(r7, r8, r9, r10, r11)
            r12.L$0 = r3
            r12.label = r1
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r0, r6, r12)
            if (r0 != r4) goto L69
            return r4
        L64:
            java.lang.Object r3 = r12.L$0
            kotlin.ResultKt.throwOnFailure(r13)
        L69:
            boolean r8 = r12.$forceShowImageBg
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene r7 = r12.this$0
            X.0cci r6 = r12.$bgData
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r3)
            if (r0 == 0) goto L14
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.MainCoroutineDispatcher r2 = r0.getImmediate()
            com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1$2$1 r1 = new com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1$2$1
            r0 = 0
            r1.<init>(r8, r7, r6, r0)
            r12.L$0 = r3
            r12.label = r5
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r12)
            if (r0 != r4) goto L14
            return r4
        L8e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.gamora.editor.text.toolbar.KeyBoardToolbarScene$initBgColor$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
