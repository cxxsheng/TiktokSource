package com.ss.android.ugc.aweme.flux.utils;

import X.C097I;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes45.dex */
public final class CoroutineTaskChannel {
    public final Channel<Function1<Continuation<? super Unit>, Object>> LIZ = ChannelKt.Channel$default(UserPublishActiveness.INVALID_VALUE, null, null, 6, null);

    public CoroutineTaskChannel() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().getImmediate().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C097I(CoroutineExceptionHandler.Key))), null, null, new AnonymousClass2(null), 3, null);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.flux.utils.CoroutineTaskChannel$2", f = "CoroutineTaskChannel.kt", i = {}, l = {18, 19}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.flux.utils.CoroutineTaskChannel$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public Object L$0;
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return CoroutineTaskChannel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x003d -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r5.label
                r3 = 2
                r2 = 1
                if (r0 == 0) goto L40
                if (r0 == r2) goto L20
                if (r0 != r3) goto L4c
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r6)
            L15:
                r5.L$0 = r1
                r5.label = r2
                java.lang.Object r6 = r1.hasNext(r5)
                if (r6 != r4) goto L27
                return r4
            L20:
                java.lang.Object r1 = r5.L$0
                kotlinx.coroutines.channels.ChannelIterator r1 = (kotlinx.coroutines.channels.ChannelIterator) r1
                kotlin.ResultKt.throwOnFailure(r6)
            L27:
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r0 = r6.booleanValue()
                if (r0 == 0) goto L54
                java.lang.Object r0 = r1.next()
                kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
                r5.L$0 = r1
                r5.label = r3
                java.lang.Object r0 = r0.invoke(r5)
                if (r0 != r4) goto L15
                return r4
            L40:
                kotlin.ResultKt.throwOnFailure(r6)
                com.ss.android.ugc.aweme.flux.utils.CoroutineTaskChannel r0 = com.ss.android.ugc.aweme.flux.utils.CoroutineTaskChannel.this
                kotlinx.coroutines.channels.Channel<kotlin.jvm.functions.Function1<kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object>> r0 = r0.LIZ
                kotlinx.coroutines.channels.ChannelIterator r1 = r0.iterator()
                goto L15
            L4c:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L54:
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flux.utils.CoroutineTaskChannel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }
}
