package com.ss.android.ugc.aweme.socialnotice.view.transmit.general;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1", f = "InteractiveGeneralTransmit.kt", i = {}, l = {665, 669, 670}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class InteractiveCFDiggTransmit$doPreCheck$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<Boolean, Unit> $callback;
    public final /* synthetic */ BaseNotice $notice;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public InteractiveCFDiggTransmit$doPreCheck$1(BaseNotice baseNotice, Function1<? super Boolean, Unit> function1, Continuation<? super InteractiveCFDiggTransmit$doPreCheck$1> continuation) {
        super(2, continuation);
        this.$notice = baseNotice;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InteractiveCFDiggTransmit$doPreCheck$1(this.$notice, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$1", f = "InteractiveGeneralTransmit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Boolean, Unit> $callback;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(Function1<? super Boolean, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$callback, continuation);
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
                this.$callback.invoke(Boxing.boxBoolean(true));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$2", f = "InteractiveGeneralTransmit.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Function1<Boolean, Unit> $callback;
        public final /* synthetic */ boolean $isDoubleFollowed;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass2(Function1<? super Boolean, Unit> function1, boolean z, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$callback = function1;
            this.$isDoubleFollowed = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$callback, this.$isDoubleFollowed, continuation);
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
                this.$callback.invoke(Boxing.boxBoolean(this.$isDoubleFollowed));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0056 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r6 = 3
            r1 = 2
            r5 = 0
            r3 = 1
            if (r0 == 0) goto L1a
            if (r0 == r3) goto L6b
            if (r0 == r1) goto L38
            if (r0 == r6) goto L6b
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L1a:
            kotlin.ResultKt.throwOnFailure(r8)
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r0 = r7.$notice
            X.1Cin r0 = r0.interactiveGeneralNoticeStruct
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getAuthorUid()
            if (r0 == 0) goto L57
            r7.label = r1
            java.lang.Object r8 = X.C23437090e.LIZ(r0, r7)
            if (r8 != r4) goto L3b
            return r4
        L38:
            kotlin.ResultKt.throwOnFailure(r8)
        L3b:
            com.ss.android.ugc.aweme.profile.model.User r8 = (com.ss.android.ugc.aweme.profile.model.User) r8
            if (r8 == 0) goto L43
            boolean r3 = X.C19315810an.LIZJ(r8)
        L43:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$2 r1 = new com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$2
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = r7.$callback
            r1.<init>(r0, r3, r5)
            r7.label = r6
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r7)
            if (r0 != r4) goto L6e
            return r4
        L57:
            kotlinx.coroutines.MainCoroutineDispatcher r2 = kotlinx.coroutines.Dispatchers.getMain()
            com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$1 r1 = new com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1$1
            kotlin.jvm.functions.Function1<java.lang.Boolean, kotlin.Unit> r0 = r7.$callback
            r1.<init>(r0, r5)
            r7.label = r3
            java.lang.Object r0 = kotlinx.coroutines.BuildersKt.withContext(r2, r1, r7)
            if (r0 != r4) goto L6e
            return r4
        L6b:
            kotlin.ResultKt.throwOnFailure(r8)
        L6e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.socialnotice.view.transmit.general.InteractiveCFDiggTransmit$doPreCheck$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
